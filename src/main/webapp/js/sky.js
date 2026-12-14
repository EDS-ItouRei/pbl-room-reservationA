/* =========================================================
   sky.js — "Sky + Glass" background for 会議室予約システム
   ---------------------------------------------------------
   Load in <head> WITHOUT defer (see head.jsp) so the colours
   are set before the first paint (no light→dark flash at night).

   What it does:
   1. Sets sky colours + invisible-sun light as CSS variables on <html>
      and switches <html data-sky / data-glass> (light | dark).
   2. Injects <div id="sky"> as the first child of <body> on load.
      → No JSP needs to contain the sky markup.
   3. Optional hooks (only run if the element exists on the page):
      - [data-greeting]  → おはようございます / こんにちは / お疲れさまです、{data-name}さん
      - #weather         → Tokyo weather from Open-Meteo (hidden on failure)

   Testing in the browser console:
      Sky.set("18:30")   // preview a time
      Sky.now()          // back to real time
   ========================================================= */
(function () {
  "use strict";

  var root = document.documentElement;
  var SUNRISE = 6, SUNSET = 18;
  var override = null;          // minutes, set by Sky.set()
  var curHour = 12;

  /* ---------- Intro animation (login page: <html data-sky-intro>) ---------- */
  var INTRO_MS   = 4000;          // animation length (ms)
  var INTRO_SPAN = 12 * 60;       // how far back to start (minutes) = 12 hours
  var animating  = false;
  var intro = root.hasAttribute("data-sky-intro") &&
              !(window.matchMedia && window.matchMedia("(prefers-reduced-motion: reduce)").matches);
  if (intro) override = realMinutes() - INTRO_SPAN;   // first paint = 12 hours ago
  
  /* ---------- Sky colour stops: hour 0–23 → [top, middle, bottom] ---------- */
  var STOPS = [
    ["#0b1026", "#141a3a", "#232a55"], // 0  night
    ["#0b1026", "#141a3a", "#232a55"], // 1
    ["#0b1026", "#151b3d", "#252c58"], // 2
    ["#0d1230", "#1a1f45", "#2a2f5e"], // 3
    ["#151a40", "#2b2a5e", "#4a3d72"], // 4
    ["#2a2c66", "#6a4e8a", "#d98c8a"], // 5  dawn purple / peach
    ["#4a5a9a", "#b88aa6", "#f2b48e"], // 6
    ["#5f8fd0", "#a9c0e2", "#f4d2b0"], // 7
    ["#4f8fdc", "#8fbbea", "#d6e6f5"], // 8  day blue
    ["#3f86e0", "#7fb2ec", "#cfe4f8"], // 9
    ["#3a80dc", "#78aeea", "#d2e7fa"], // 10
    ["#3a80dc", "#78aeea", "#d2e7fa"], // 11
    ["#3a80dc", "#7ab0eb", "#d6e9fa"], // 12
    ["#3d82db", "#7cb0e9", "#d8e8f8"], // 13
    ["#4385d8", "#84b3e6", "#dde7f3"], // 14
    ["#4a86d6", "#8db6e6", "#e6e4e6"], // 15
    ["#6a86c0", "#e2b88a", "#f6cf8e"], // 16 golden hour
    ["#3e3f7e", "#a8678e", "#f09a78"], // 17 sunset pink / orange
    ["#2c2e6a", "#6a4a82", "#e39a80"], // 18
    ["#1a1e48", "#33306a", "#6a4a78"], // 19
    ["#10153a", "#1c2250", "#33345e"], // 20 night
    ["#0c1230", "#151b40", "#262c58"], // 21
    ["#0b1129", "#141a3c", "#242a55"], // 22
    ["#0b1026", "#141a3a", "#232a55"]  // 23
  ].map(function (row) { return row.map(hex2rgb); });

  /* ---------- helpers ---------- */
  function hex2rgb(h) { var n = parseInt(h.slice(1), 16); return [n >> 16 & 255, n >> 8 & 255, n & 255]; }
  function mix(a, b, t) { return a.map(function (v, i) { return Math.round(v + (b[i] - v) * t); }); }
  function rgb(c) { return "rgb(" + c.join(",") + ")"; }
  function lum(c) {
    var l = c.map(function (v) { v /= 255; return v <= .03928 ? v / 12.92 : Math.pow((v + .055) / 1.055, 2.4); });
    return .2126 * l[0] + .7152 * l[1] + .0722 * l[2];
  }
  function realMinutes() {
    var d = new Date();
    return d.getHours() * 60 + d.getMinutes() + d.getSeconds() / 60;
  }
  function setVar(k, v) { root.style.setProperty(k, v); }

  /* ---------- 1. Render sky + light ---------- */
  function render() {
    var min = override !== null ? override : realMinutes();
    var h = ((min / 60) % 24 + 24) % 24;
    var i = Math.floor(h), f = h - i;
    var t = f * f * (3 - 2 * f);                       // smooth blend between hourly stops
    var a = STOPS[i], b = STOPS[(i + 1) % 24];
    var top = mix(a[0], b[0], t), mid = mix(a[1], b[1], t), bot = mix(a[2], b[2], t);

    setVar("--sky-top", rgb(top));
    setVar("--sky-mid", rgb(mid));
    setVar("--sky-bot", rgb(bot));

    // Brightness of the upper sky → text colour + glass mode
    var L = (lum(top) + lum(mid)) / 2;
    var mode = L > .22 ? "light" : "dark";
    root.setAttribute("data-sky", mode);
    root.setAttribute("data-glass", mode);
    setVar("--star-a", Math.max(0, Math.min(1, (.12 - L) / .08)).toFixed(3));

    // Invisible sun / moon on a wide arc that stays off-screen
    var isSun = h >= SUNRISE && h < SUNSET;
    var p = isSun ? (h - SUNRISE) / (SUNSET - SUNRISE)
                  : (((h - SUNSET) + 24) % 24) / (24 - (SUNSET - SUNRISE));
    var x = 50 - 78 * Math.cos(Math.PI * p);           // vw: -28 → 128
    var y = 62 - 92 * Math.sin(Math.PI * p);           // vh:  62 → -30 → 62
    var el = Math.sin(Math.PI * p);                    // elevation 0..1
    var glow, ga;
    if (isSun) {
      glow = mix([255, 150, 90], [255, 242, 220], Math.min(1, el * 1.4)); // warm, orange when low
      ga = .18 + .42 * Math.pow(el, .6);
    } else {
      glow = [185, 205, 255];                                             // cool moonlight
      ga = .05 + .13 * Math.pow(el, .6);
    }
    setVar("--sun-x", x.toFixed(2) + "vw");
    setVar("--sun-y", y.toFixed(2) + "vh");
    setVar("--glow", glow.join(","));
    setVar("--glow-a", ga.toFixed(3));

    curHour = h;
    updateGreeting();
    updateWeatherIcon();
  }

  /* ---------- 2. Inject #sky into <body> ---------- */
  function mountSky() {
    if (document.getElementById("sky")) return;
    var sky = document.createElement("div");
    sky.id = "sky";
    sky.setAttribute("aria-hidden", "true");

    var stars = document.createElement("div");
    stars.className = "sky-stars";
    var rand = seeded(20261211);                       // same stars on every page
    for (var i = 0; i < 110; i++) {
      var s = document.createElement("i");
      var z = rand();
      var size = (z > .9 ? 2.4 : z > .5 ? 1.6 : 1.1) + "px";
      s.style.left = (rand() * 100) + "%";
      s.style.top = (rand() * 75) + "%";
      s.style.width = size;
      s.style.height = size;
      s.style.opacity = (.35 + rand() * .6).toFixed(2);
      stars.appendChild(s);
    }

    var light = document.createElement("div");
    light.className = "sky-light";

    sky.appendChild(stars);
    sky.appendChild(light);
    document.body.insertBefore(sky, document.body.firstChild);
  }
  function seeded(a) {                                 // tiny deterministic RNG
    return function () {
      a |= 0; a = a + 0x6D2B79F5 | 0;
      var t = Math.imul(a ^ a >>> 15, 1 | a);
      t = t + Math.imul(t ^ t >>> 7, 61 | t) ^ t;
      return ((t ^ t >>> 14) >>> 0) / 4294967296;
    };
  }

  /* ---------- 3a. Greeting hook (typing animation) ----------
     <h1 data-greeting data-name="山田">  →  types "こんにちは、山田さん_"     */
  var TYPE_MS = 200;                 // time per character (ms)
  var typingTimer = null;

  function updateGreeting() {
    var el = document.querySelector("[data-greeting]");
    if (!el) return;
    var h = curHour;
    var word = (h >= 5 && h < 11) ? "おはようございます"
             : (h >= 11 && h < 18) ? "こんにちは"
             : "お疲れさまです";
    var name = el.getAttribute("data-name") || "";
    var text = name ? word + "、" + name + "さん" : word;

    // render() runs every minute: only type again when the text actually changes
    if (el.getAttribute("data-greet-text") === text) return;
    el.setAttribute("data-greet-text", text);
    el.setAttribute("aria-label", text);   // screen readers read it once, not letter by letter
    typeGreeting(el, text);
  }

  function typeGreeting(el, text) {
    clearTimeout(typingTimer);
    el.innerHTML = '<span class="greet-text" aria-hidden="true"></span>' +
                   '<span class="greet-cursor" aria-hidden="true">_</span>';
    var out = el.firstChild;
    var cursor = el.lastChild;

    var reduce = window.matchMedia &&
                 window.matchMedia("(prefers-reduced-motion: reduce)").matches;
    if (reduce) {                        // no animation: show the text at once
      out.textContent = text;
      cursor.parentNode.removeChild(cursor);
      return;
    }

    var chars = Array.from(text);
    var i = 0;
    (function next() {
      if (i < chars.length) {
        out.textContent += chars[i++];
        typingTimer = setTimeout(next, TYPE_MS);
      } else {
        cursor.classList.add("is-done"); // blink 3 times, then disappear
      }
    })();
  }

  /* ---------- 3b. Weather hook: #weather (+ #wIcon, #wTemp, #wHL) ---------- */
  var W_URL = "https://api.open-meteo.com/v1/forecast?latitude=35.68&longitude=139.76" +
              "&current=temperature_2m,weather_code,is_day" +
              "&daily=temperature_2m_max,temperature_2m_min&timezone=Asia%2FTokyo";
  var wCode = null;

  function iconFor(code, night) {
    if (code === 0) return night ? ["bi-moon-stars", "w-moon"] : ["bi-sun", "w-sun"];
    if (code <= 2) return night ? ["bi-cloud-moon", "w-cloudmoon"] : ["bi-cloud-sun", "w-cloudsun"];
    if (code === 3) return ["bi-clouds", "w-clouds"];
    if (code >= 45 && code <= 48) return ["bi-cloud-fog2", "w-fog"];
    if (code >= 51 && code <= 57) return ["bi-cloud-drizzle", "w-rain"];
    if ((code >= 61 && code <= 67) || (code >= 80 && code <= 82)) return ["bi-cloud-rain-heavy", "w-rain"];
    if ((code >= 71 && code <= 77) || (code >= 85 && code <= 86)) return ["bi-cloud-snow", "w-snow"];
    if (code >= 95) return ["bi-cloud-lightning-rain", "w-storm"];
    return ["bi-clouds", "w-clouds"];
  }
  function updateWeatherIcon() {
    var icon = document.getElementById("wIcon");
    if (!icon || wCode === null) return;
    var night = !(curHour >= SUNRISE && curHour < SUNSET);
    var r = iconFor(wCode, night);
    icon.className = "bi w-icon " + r[0] + " " + r[1];
  }
  function initWeather() {
    var box = document.getElementById("weather");
    if (!box || !window.fetch) return;
    box.classList.add("d-none");                       // hidden until data arrives
    fetch(W_URL)
      .then(function (r) { if (!r.ok) throw new Error(r.status); return r.json(); })
      .then(function (d) {
        wCode = d.current.weather_code;
        var temp = document.getElementById("wTemp");
        var hl = document.getElementById("wHL");
        if (temp) temp.textContent = Math.round(d.current.temperature_2m) + "°C";
        if (hl) hl.textContent = "↑" + Math.round(d.daily.temperature_2m_max[0]) +
                                 "° ↓" + Math.round(d.daily.temperature_2m_min[0]) + "°";
        updateWeatherIcon();
        box.classList.remove("d-none");
      })
      .catch(function () { box.classList.add("d-none"); });
  }

  /* ---------- Intro: run time forward from -12h to now ---------- */
  function playIntro() {
    var end = realMinutes();
    var start = end - INTRO_SPAN;
    var t0 = null;
    animating = true;

    function step(ts) {
      if (t0 === null) t0 = ts;
      var p = Math.min(1, (ts - t0) / INTRO_MS);                       // 0 → 1
      var e = p < .5 ? 4 * p * p * p : 1 - Math.pow(-2 * p + 2, 3) / 2; // ease in-out
      override = start + INTRO_SPAN * e;
      render();
      if (p < 1) {
        requestAnimationFrame(step);
      } else {
        animating = false;
        override = null;                                               // back to live time
        render();
      }
    }
    requestAnimationFrame(step);
  }
  
  
  /* ---------- 4. Start ---------- */
  render();                                            // runs in <head>: no colour flash

  function onReady() {
    mountSky();
    render();
    initWeather();
	if (intro) playIntro();
  }
  if (document.readyState === "loading") {
    document.addEventListener("DOMContentLoaded", onReady);
  } else {
    onReady();
  }

  setInterval(function () {
    if (!animating) render();                          // follow the real clock
  }, 60 * 1000);
  document.addEventListener("visibilitychange", function () {
    if (!document.hidden && !animating) render();
  });

  /* ---------- 5. Console helpers for testing ---------- */
  window.Sky = {
    set: function (hhmm) {                             // Sky.set("18:30")
      var p = String(hhmm).split(":");
      override = (parseInt(p[0], 10) || 0) * 60 + (parseInt(p[1], 10) || 0);
      render();
    },
    now: function () { override = null; render(); }
  };
})();
