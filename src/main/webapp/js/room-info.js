/* =========================================================
   room-info.js — 会議室詳細情報 popup (centered)
   Link:  <button data-room-info="roomId">   (= id of the <select>)
   Rows:  <tr data-room-id="${room.roomId}">  (= <option value>)
   ========================================================= */
(function () {
  "use strict";
  var link = document.querySelector("[data-room-info]");
  var pop = document.getElementById("roomInfo");
  if (!link || !pop) return;

  var sel = document.getElementById(link.getAttribute("data-room-info"));
  var rows = Array.prototype.slice.call(pop.querySelectorAll("tbody tr[data-room-id]"));
  var reduce = window.matchMedia && window.matchMedia("(prefers-reduced-motion: reduce)").matches;
  var isOpen = false, geo = null, anim = null;

  rows.forEach(function (tr, i) { tr.tabIndex = 0; tr.style.setProperty("--i", i); });

  /* ✓ on the row whose room_id = current <select> value */
  function markSelected() {
    var v = sel ? sel.value : "";
    rows.forEach(function (tr) {
      var on = v !== "" && tr.getAttribute("data-room-id") === v;
      tr.classList.toggle("is-selected", on);
      tr.setAttribute("aria-selected", on ? "true" : "false");
    });
  }

  /* centre of the screen; returns the link's position inside the popup */
  function clamp(v, a, b) { return Math.min(Math.max(v, a), b); }
  function position() {
    pop.hidden = false;
    pop.style.visibility = "hidden";
    var W = pop.offsetWidth, H = pop.offsetHeight;
    var left = Math.max(12, (innerWidth - W) / 2);
    var top = Math.max(12, (innerHeight - H) / 2);
    pop.style.left = left + "px";
    pop.style.top = top + "px";
    pop.style.visibility = "";
    var r = link.getBoundingClientRect();
    return { x: r.left - left, y: r.top - top, w: r.width, h: r.height, W: W, H: H };
  }

  /* starts at the point nearest the link → spreads upwards/sideways → then downwards */
  function inset(t, r, b, l) { return "inset(" + t + "px " + r + "px " + b + "px " + l + "px round 14px)"; }
  function frames(g) {
    var t = clamp(g.y, 0, g.H - 2), b = clamp(g.H - g.y - g.h, 0, g.H - t - 2);
    var l = clamp(g.x, 0, g.W - 2), r = clamp(g.W - g.x - g.w, 0, g.W - l - 2);
    return [
      { clipPath: inset(t, r, b, l), opacity: 0.35 },
      { clipPath: inset(0, 0, b, 0), opacity: 1, offset: 0.5 },
      { clipPath: inset(0, 0, 0, 0), opacity: 1 }
    ];
  }

  function open() {
    if (isOpen) return;
    isOpen = true;
    if (anim) { anim.cancel(); anim = null; }
    markSelected();
    geo = position();
    pop.classList.add("is-open");
    link.setAttribute("aria-expanded", "true");
    if (!reduce && pop.animate) {
      anim = pop.animate(frames(geo), { duration: 560, easing: "cubic-bezier(.22,.8,.24,1)" });
    }
    (pop.querySelector("tr.is-selected") || pop).focus({ preventScroll: true });
  }

  function close(returnFocus) {
    if (!isOpen) return;
    isOpen = false;
    pop.classList.remove("is-open");
    link.setAttribute("aria-expanded", "false");
    if (anim) { anim.cancel(); anim = null; }
    function done() { pop.hidden = true; if (anim) { anim.cancel(); anim = null; } }
    if (reduce || !pop.animate || !geo) {
      done();
    } else {
      anim = pop.animate(frames(geo).reverse(),
        { duration: 340, easing: "cubic-bezier(.4,0,.6,1)", fill: "forwards" });
      anim.onfinish = done;
    }
    if (returnFocus) link.focus({ preventScroll: true });
  }

  /* row → set the real <select> by room_id (this is what the form submits) */
  function choose(tr) {
    if (!sel) return;
    var id = tr.getAttribute("data-room-id");
    sel.value = id;
    if (sel.value !== id) return;                               // safety: id not in the list
    sel.dispatchEvent(new Event("change", { bubbles: true })); // glass dropdown updates its label
    markSelected();
    setTimeout(function () { close(true); }, 160);
  }

  /* ---------- events ---------- */
  link.addEventListener("click", function () { isOpen ? close(false) : open(); });
  pop.querySelector(".room-pop-close").addEventListener("click", function () { close(true); });
  pop.addEventListener("click", function (e) {
    var tr = e.target.closest("tbody tr[data-room-id]");
    if (tr) choose(tr);
  });
  pop.addEventListener("keydown", function (e) {
    if (e.key === "Escape") { e.preventDefault(); close(true); return; }
    var tr = e.target.closest && e.target.closest("tbody tr[data-room-id]");
    if (tr && (e.key === "Enter" || e.key === " ")) { e.preventDefault(); choose(tr); }
  });
  document.addEventListener("mousedown", function (e) {
    if (isOpen && !pop.contains(e.target) && !link.contains(e.target)) close(false);
  });
  window.addEventListener("resize", function () { if (isOpen) geo = position(); });  // stay centred
})();