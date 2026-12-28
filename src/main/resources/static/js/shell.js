// Shared page chrome: header, navigation, theme toggle, toast. Every page loads this.
(function () {
  var ICONS = {
    book: '<path d="M4 5a2 2 0 0 1 2-2h13v16H6a2 2 0 0 0-2 2z"/><path d="M4 21V5"/>',
    home: '<path d="M3 11l9-8 9 8"/><path d="M5 10v10h14V10"/>',
    library: '<path d="M4 4h4v16H4zM10 4h4v16h-4z"/><path d="M16 6l4 1-3 13-4-1z"/>',
    lessons: '<path d="M3 5h8a3 3 0 0 1 3 3v13a2 2 0 0 0-2-2H3z"/><path d="M21 5h-5a3 3 0 0 0-3 3"/><path d="M21 5v14h-5"/>',
    community: '<circle cx="9" cy="8" r="3"/><path d="M3 20a6 6 0 0 1 12 0"/><path d="M16 5a3 3 0 0 1 0 6M18 14a6 6 0 0 1 3 6"/>',
    more: '<circle cx="5" cy="12" r="1.5"/><circle cx="12" cy="12" r="1.5"/><circle cx="19" cy="12" r="1.5"/>',
    sun: '<circle cx="12" cy="12" r="4"/><path d="M12 2v2M12 20v2M4.9 4.9l1.4 1.4M17.7 17.7l1.4 1.4M2 12h2M20 12h2M4.9 19.1l1.4-1.4M17.7 6.3l1.4-1.4"/>',
    moon: '<path d="M21 13A9 9 0 1 1 11 3a7 7 0 0 0 10 10z"/>',
    search: '<circle cx="11" cy="11" r="7"/><path d="M21 21l-4.3-4.3"/>',
    music: '<path d="M9 18V5l11-2v13"/><circle cx="6" cy="18" r="3"/><circle cx="17" cy="16" r="3"/>',
    list: '<path d="M8 6h13M8 12h13M8 18h13"/><circle cx="4" cy="6" r="1"/><circle cx="4" cy="12" r="1"/><circle cx="4" cy="18" r="1"/>',
    quiz: '<circle cx="12" cy="12" r="9"/><path d="M9.5 9.5a2.5 2.5 0 1 1 3.5 2.3c-.7.4-1 1-1 1.7M12 17h.01"/>',
    plan: '<rect x="3" y="4" width="18" height="17" rx="2"/><path d="M3 9h18M8 2v4M16 2v4"/>',
    pray: '<path d="M12 21s-7-4.5-7-10a4 4 0 0 1 7-2.6A4 4 0 0 1 19 11c0 5.5-7 10-7 10z"/>',
    bell: '<path d="M6 8a6 6 0 0 1 12 0c0 7 3 8 3 8H3s3-1 3-8"/><path d="M10 21h4"/>'
  };
  function icon(name, size) {
    size = size || 22;
    return '<svg width="' + size + '" height="' + size + '" viewBox="0 0 24 24" fill="none" stroke="currentColor" ' +
      'stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">' + ICONS[name] + '</svg>';
  }

  // phase = the development phase in which the destination page is built (see the Phase 1 plan).
  var NAV = [
    { id: 'home', label: 'Home', icon: 'home', href: 'index.html' },
    { id: 'library', label: 'Library', icon: 'library', phase: 5 },
    { id: 'lessons', label: 'Lessons', icon: 'lessons', phase: 6 },
    { id: 'community', label: 'Community', icon: 'community', phase: 7 },
    { id: 'more', label: 'More', icon: 'more', phase: 4 }
  ];

  var toastTimer;
  function toast(message) {
    var host = document.getElementById('kl-toast-host');
    host.innerHTML = '';
    var t = document.createElement('div');
    t.className = 'kl-toast';
    t.textContent = message;
    host.appendChild(t);
    clearTimeout(toastTimer);
    toastTimer = setTimeout(function () { host.innerHTML = ''; }, 3500);
  }

  function comingSoon(label, phase) { toast(label + ' is built in Phase ' + phase + '. It is not available yet.'); }

  function navItem(item, current, cls) {
    if (item.href) {
      return '<a class="' + cls + '" href="' + item.href + '"' + (item.id === current ? ' aria-current="page"' : '') + '>' +
        (cls === 'kl-tab' ? icon(item.icon) : '') + '<span>' + item.label + '</span></a>';
    }
    return '<button type="button" class="' + cls + '" aria-disabled="true" data-soon="' + item.label + '" data-phase="' + item.phase + '">' +
      (cls === 'kl-tab' ? icon(item.icon) : '') + '<span>' + item.label + '</span></button>';
  }

  function isDark() { return document.documentElement.getAttribute('data-bs-theme') === 'dark'; }

  function render() {
    var current = document.body.getAttribute('data-page');
    var skip = '<a class="visually-hidden-focusable" href="#main">Skip to content</a>';
    var header =
      '<header class="kl-header"><div class="container kl-header-inner" style="max-width:1040px">' +
      '<a class="kl-brand" href="index.html">' + icon('book', 26) + '<span>KIUSDAA Library</span></a>' +
      '<nav class="kl-desktop-nav" aria-label="Main">' +
      NAV.map(function (n) { return navItem(n, current, 'kl-link-btn'); }).join('') + '</nav>' +
      '<span class="kl-spacer"></span>' +
      '<button type="button" class="kl-icon-btn" id="kl-theme-btn"></button>' +
      '<a class="kl-link-btn" href="login.html"' + (current === 'login' ? ' aria-current="page"' : '') + '>Log in</a>' +
      '</div></header>';
    var bottom = '<nav class="kl-bottom-nav" aria-label="Main">' +
      NAV.map(function (n) { return navItem(n, current, 'kl-tab'); }).join('') + '</nav>';
    document.body.insertAdjacentHTML('afterbegin', skip + header);
    document.body.insertAdjacentHTML('beforeend', bottom + '<div class="kl-toast-host" id="kl-toast-host" role="status" aria-live="polite"></div>');

    var btn = document.getElementById('kl-theme-btn');
    function paintToggle() {
      btn.innerHTML = icon(isDark() ? 'sun' : 'moon');
      btn.setAttribute('aria-label', isDark() ? 'Switch to light mode' : 'Switch to dark mode');
    }
    paintToggle();
    btn.addEventListener('click', function () {
      var next = isDark() ? 'light' : 'dark';
      document.documentElement.setAttribute('data-bs-theme', next);
      try { localStorage.setItem('kl-theme', next); } catch (e) { /* not persisted; still applied for this visit */ }
      paintToggle();
    });

    document.querySelectorAll('[data-soon]').forEach(function (el) {
      el.addEventListener('click', function () { comingSoon(el.getAttribute('data-soon'), el.getAttribute('data-phase')); });
    });
  }

  window.KL = { icon: icon, toast: toast, comingSoon: comingSoon };
  document.addEventListener('DOMContentLoaded', render);
})();