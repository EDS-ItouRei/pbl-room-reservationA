/* =========================================================
   glass-select.js — frosted-glass dropdown for <select class="form-select">
   ---------------------------------------------------------
   * The real <select> stays in the form (hidden), so name / value /
     selected / reset work exactly as before. The Servlet sees no change.
   * The list is attached to <body>, so it is never cut off by a card
     and its blur shows the real sky + page behind it.
   * Keyboard: ↑ ↓ Home End Enter Space Esc Tab + type a letter to jump.
   * Skip a specific select:  <select data-native ...>
   ========================================================= */
(function () {
  "use strict";
  var MAX_STAGGER = 12, uid = 0, all = [], current = null;

  function GlassSelect(sel) {
    var self = this, id = "gsel" + (++uid);
    this.sel = sel; this.active = -1;

    // wrapper + hidden native select
    var wrap = this.wrap = document.createElement("div");
    wrap.className = "gsel";
    sel.parentNode.insertBefore(wrap, sel);
    wrap.appendChild(sel);
    sel.classList.add("gsel-native");
    sel.tabIndex = -1;
    sel.setAttribute("aria-hidden", "true");

    // visible button
    var btn = this.btn = document.createElement("button");
    btn.type = "button";
    btn.className = "form-select gsel-btn";
    btn.setAttribute("aria-haspopup", "listbox");
    btn.setAttribute("aria-expanded", "false");
    btn.setAttribute("aria-controls", id + "-menu");
    btn.innerHTML = '<span class="gsel-label" id="' + id + '-val"></span>' +
                    '<i class="bi bi-chevron-down gsel-chev" aria-hidden="true"></i>';
    wrap.appendChild(btn);
    this.label = btn.firstChild;

    // the glass list
    var menu = this.menu = document.createElement("ul");
    menu.className = "gsel-menu"; menu.id = id + "-menu";
    menu.setAttribute("role", "listbox");
    document.body.appendChild(menu);

    // <label for="..."> click → focus the new button
    var names = [];
    Array.prototype.forEach.call(sel.labels || [], function (lb, n) {
      if (!lb.id) lb.id = id + "-lbl" + n;
      names.push(lb.id);
      lb.addEventListener("click", function (e) { e.preventDefault(); btn.focus(); });
    });
    names.push(id + "-val");
    btn.setAttribute("aria-labelledby", names.join(" "));
    menu.setAttribute("aria-labelledby", names[0]);

    // events
    btn.addEventListener("click", function () { self.isOpen() ? self.close() : self.open(); });
    btn.addEventListener("keydown", function (e) { self.onKey(e); });
    menu.addEventListener("mousedown", function (e) { e.preventDefault(); }); // keep focus on button
    menu.addEventListener("click", function (e) {
      var li = e.target.closest(".gsel-opt");
      if (li) self.choose(+li.getAttribute("data-index"));
    });
    menu.addEventListener("mousemove", function (e) {
      var li = e.target.closest(".gsel-opt");
      if (li && li.getAttribute("aria-disabled") !== "true") self.setActive(+li.getAttribute("data-index"), false);
    });
    sel.addEventListener("change", function () { self.sync(); });
    if (sel.form) sel.form.addEventListener("reset", function () { setTimeout(function () { self.sync(); }, 0); });

    this.sync();
  }

  var P = GlassSelect.prototype;
  P.isOpen = function () { return this.wrap.classList.contains("is-open"); };

  // show the selected option's text on the button
  P.sync = function () {
    var o = this.sel.options[this.sel.selectedIndex];
    this.label.textContent = o ? o.textContent.trim() : "";
    this.btn.disabled = this.sel.disabled;
  };

  // copy the <option>s into the glass list
  P.build = function () {
    var self = this;
    this.menu.innerHTML = "";
    Array.prototype.forEach.call(this.sel.options, function (o, i) {
      var li = document.createElement("li");
      li.className = "gsel-opt";
      li.id = self.menu.id + "-o" + i;
      li.setAttribute("role", "option");
      li.setAttribute("data-index", i);
      li.setAttribute("aria-selected", i === self.sel.selectedIndex ? "true" : "false");
      if (o.disabled) li.setAttribute("aria-disabled", "true");
      li.style.setProperty("--i", Math.min(i, MAX_STAGGER));  // stagger delay
      li.innerHTML = '<span class="gsel-text"></span><i class="bi bi-check2 gsel-check" aria-hidden="true"></i>';
      li.firstChild.textContent = o.textContent.trim();
      self.menu.appendChild(li);
    });
  };

  // place the list under the button (or above it if there is no room below)
  P.position = function () {
    var r = this.btn.getBoundingClientRect(), m = this.menu, gap = 6, edge = 8;
    m.style.width = r.width + "px";
    m.style.left = (r.left + window.pageXOffset) + "px";
    var h = m.offsetHeight;
    var below = window.innerHeight - r.bottom - gap - edge;
    var above = r.top - gap - edge;
    var up = h > below && above > below;
    m.classList.toggle("is-up", up);
    m.style.top = ((up ? r.top - gap - h : r.bottom + gap) + window.pageYOffset) + "px";
  };

  P.open = function () {
    if (this.sel.disabled) return;
    if (current && current !== this) current.close();
    var m = this.menu;
    this.build();
    m.style.transition = "none";      // set start position without animating
    this.position();
    void m.offsetWidth;
    m.style.transition = "";
    m.classList.add("is-open");       // → CSS opening animation
    this.wrap.classList.add("is-open");
    this.btn.setAttribute("aria-expanded", "true");
    var i = this.sel.selectedIndex;
    if (i < 0 || this.sel.options[i].disabled) i = this.step(-1, 1);
    this.setActive(i, true);
    current = this;
  };

  P.close = function () {
    this.menu.classList.remove("is-open");
    this.wrap.classList.remove("is-open");
    this.btn.setAttribute("aria-expanded", "false");
    this.btn.removeAttribute("aria-activedescendant");
    if (current === this) current = null;
  };

  // next enabled option in a direction
  P.step = function (from, dir) {
    var opts = this.sel.options, i = from;
    for (;;) {
      i += dir;
      if (i < 0 || i >= opts.length) return from;
      if (!opts[i].disabled) return i;
    }
  };

  P.setActive = function (i, scroll) {
    var prev = this.menu.querySelector(".is-active");
    if (prev) prev.classList.remove("is-active");
    this.active = i;
    var li = this.menu.children[i];
    if (!li) return;
    li.classList.add("is-active");
    this.btn.setAttribute("aria-activedescendant", li.id);
    if (scroll) {
      var m = this.menu;
      if (li.offsetTop < m.scrollTop) m.scrollTop = li.offsetTop - 6;
      else if (li.offsetTop + li.offsetHeight > m.scrollTop + m.clientHeight)
        m.scrollTop = li.offsetTop + li.offsetHeight - m.clientHeight + 6;
    }
  };

  // pick an option → update the REAL select (this is what gets submitted)
  P.choose = function (i) {
    var o = this.sel.options[i];
    if (!o || o.disabled) return;
    if (this.sel.selectedIndex !== i) {
      this.sel.selectedIndex = i;
      this.sel.dispatchEvent(new Event("change", { bubbles: true }));
    }
    this.sync(); this.close(); this.btn.focus();
  };

  P.typeahead = function (ch) {
    var opts = this.sel.options, n = opts.length;
    for (var s = 1; s <= n; s++) {
      var i = (this.active + s + n) % n;
      if (!opts[i].disabled && opts[i].textContent.trim().toLowerCase().indexOf(ch) === 0) {
        this.setActive(i, true); return;
      }
    }
  };

  P.onKey = function (e) {
    var k = e.key;
    if (!this.isOpen()) {
      if (k === "ArrowDown" || k === "ArrowUp" || k === "Enter" || k === " ") { e.preventDefault(); this.open(); }
      return;
    }
    switch (k) {
      case "ArrowDown": e.preventDefault(); this.setActive(this.step(this.active, 1), true); break;
      case "ArrowUp":   e.preventDefault(); this.setActive(this.step(this.active, -1), true); break;
      case "Home":      e.preventDefault(); this.setActive(this.step(-1, 1), true); break;
      case "End":       e.preventDefault(); this.setActive(this.step(this.sel.options.length, -1), true); break;
      case "Enter": case " ": e.preventDefault(); this.choose(this.active); break;
      case "Escape":    e.preventDefault(); this.close(); break;
      case "Tab":       this.close(); break;
      default: if (k.length === 1) this.typeahead(k.toLowerCase());
    }
  };

  /* ---------- global: outside click, scroll, resize, back button ---------- */
  document.addEventListener("mousedown", function (e) {
    if (current && !current.wrap.contains(e.target) && !current.menu.contains(e.target)) current.close();
  });
  window.addEventListener("resize", function () { if (current) current.position(); });
  window.addEventListener("scroll", function (e) {
    if (current && e.target !== current.menu) current.position();
  }, true);
  window.addEventListener("pageshow", function () { all.forEach(function (g) { g.sync(); }); });

  /* ---------- start ---------- */
  function init(root) {
    (root || document).querySelectorAll("select.form-select").forEach(function (sel) {
      if (sel.hasAttribute("data-gsel") || sel.hasAttribute("data-native") || sel.multiple || sel.size > 1) return;
      sel.setAttribute("data-gsel", "");
      all.push(new GlassSelect(sel));
    });
  }
  if (document.readyState === "loading") document.addEventListener("DOMContentLoaded", function () { init(); });
  else init();
  window.GlassSelect = { init: init };
})();