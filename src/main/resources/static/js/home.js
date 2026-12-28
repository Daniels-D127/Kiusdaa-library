// Home dashboard behaviour. Content that depends on the backend shows honest empty states until its phase.
document.addEventListener('DOMContentLoaded', function () {
  // Public-domain KJV verses, rotated by day of year. Phase 7 replaces this with administrator-managed daily verses.
  var VERSES = [
    ['Psalm 119:105', 'Thy word is a lamp unto my feet, and a light unto my path.'],
    ['John 3:16', 'For God so loved the world, that he gave his only begotten Son, that whosoever believeth in him should not perish, but have everlasting life.'],
    ['Psalm 46:1', 'God is our refuge and strength, a very present help in trouble.'],
    ['Proverbs 3:5', 'Trust in the LORD with all thine heart; and lean not unto thine own understanding.'],
    ['Isaiah 41:10', 'Fear thou not; for I am with thee: be not dismayed; for I am thy God: I will strengthen thee; yea, I will help thee; yea, I will uphold thee with the right hand of my righteousness.'],
    ['Matthew 11:28', 'Come unto me, all ye that labour and are heavy laden, and I will give you rest.'],
    ['Philippians 4:13', 'I can do all things through Christ which strengtheneth me.']
  ];
  var now = new Date();
  var dayOfYear = Math.floor((now - new Date(now.getFullYear(), 0, 0)) / 86400000);
  var v = VERSES[dayOfYear % VERSES.length];
  document.getElementById('verse-text').textContent = v[1];
  document.getElementById('verse-ref').textContent = v[0] + ' (KJV)';

  document.getElementById('verse-copy').addEventListener('click', function () {
    var text = '"' + v[1] + '" ' + v[0] + ' (KJV)';
    function done() { KL.toast('Verse copied.'); }
    if (navigator.clipboard && navigator.clipboard.writeText) {
      navigator.clipboard.writeText(text).then(done, function () { KL.toast('Copy was blocked by the browser.'); });
    } else {
      var ta = document.createElement('textarea');
      ta.value = text; document.body.appendChild(ta); ta.select();
      try { document.execCommand('copy'); done(); } catch (e) { KL.toast('Copy is not supported here.'); }
      document.body.removeChild(ta);
    }
  });

  // Quick access modules. "phase" says when each becomes usable.
  var MODULES = [
    { name: 'SDA Hymnal', note: 'Hymns by number and title', icon: 'music', phase: 5 },
    { name: 'Bridge Hymnal', note: 'Second hymn collection', icon: 'music', phase: 5 },
    { name: 'Holy Bible', note: 'Read, search and highlight', icon: 'book', phase: 5 },
    { name: '28 Beliefs', note: 'Study with Scripture', icon: 'list', phase: 5 },
    { name: 'Great Controversy', note: 'Chapter reader', icon: 'library', phase: 5 },
    { name: 'Sabbath School', note: 'Quarterly lessons', icon: 'lessons', phase: 6 },
    { name: 'Quizzes', note: 'Test what you know', icon: 'quiz', phase: 7 },
    { name: 'Reading plans', note: 'Follow a schedule', icon: 'plan', phase: 7 },
    { name: 'Prayer', note: 'Requests and testimonies', icon: 'pray', phase: 7 },
    { name: 'Announcements', note: 'News and events', icon: 'bell', phase: 8 }
  ];
  var list = document.getElementById('modules');
  list.innerHTML = MODULES.map(function (m, i) {
    return '<li data-i="' + i + '"><button type="button" class="kl-module" data-name="' + m.name + '" data-phase="' + m.phase + '">' +
      KL.icon(m.icon, 24) + '<strong>' + m.name + '</strong><small>' + m.note + '</small></button></li>';
  }).join('');
  list.querySelectorAll('.kl-module').forEach(function (b) {
    b.addEventListener('click', function () { KL.comingSoon(b.getAttribute('data-name'), b.getAttribute('data-phase')); });
  });

  // Search filters the module tiles. Searching inside hymns, the Bible and lessons arrives with those modules.
  var input = document.getElementById('search');
  var empty = document.getElementById('search-empty');
  var form = document.getElementById('search-form');
  form.addEventListener('submit', function (e) { e.preventDefault(); });
  input.addEventListener('input', function () {
    var q = input.value.trim().toLowerCase(), shown = 0;
    list.querySelectorAll('li').forEach(function (li) {
      var m = MODULES[li.getAttribute('data-i')];
      var hit = !q || (m.name + ' ' + m.note).toLowerCase().indexOf(q) !== -1;
      li.hidden = !hit; if (hit) shown++;
    });
    empty.hidden = shown !== 0;
    document.getElementById('search-term').textContent = input.value.trim();
  });

  // Continue reading: reads progress saved by reading modules (key written from Phase 5). Empty until then.
  var holder = document.getElementById('continue-body');
  var progress = null;
  try { progress = JSON.parse(localStorage.getItem('kl-progress') || 'null'); } catch (e) { progress = null; }
  if (progress && progress.title && progress.href) {
    holder.innerHTML = '<a class="kl-progress-item" href="' + encodeURI(progress.href) + '"><strong></strong><div class="kl-empty"></div></a>';
    holder.querySelector('strong').textContent = progress.title;
    holder.querySelector('.kl-empty').textContent = progress.detail || 'Pick up where you stopped.';
  }

  // Search field icon
  var slot = document.getElementById('search-icon');
  if (slot) slot.outerHTML = KL.icon('search', 20);
});