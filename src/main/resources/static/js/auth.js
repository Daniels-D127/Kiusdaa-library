// Client-side validation for login and registration.
// The server endpoints (/api/v1/auth/*) are built in Phase 4, so a valid form is NOT submitted anywhere yet.
document.addEventListener('DOMContentLoaded', function () {
  var status = document.getElementById('form-status');
  var EMAIL = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

  function setError(id, message) {
    document.getElementById(id + '-err').textContent = message || '';
    var field = document.getElementById(id);
    if (message) field.setAttribute('aria-invalid', 'true'); else field.removeAttribute('aria-invalid');
    return !message;
  }
  function notice(kind, text) {
    status.innerHTML = '<div class="kl-notice ' + (kind === 'ok' ? 'kl-ok' : '') + ' mb-3"></div>';
    status.firstChild.textContent = text;
  }
  function validEmail(id) { return setError(id, !document.getElementById(id).value.trim() ? 'Enter your email address.' :
    !EMAIL.test(document.getElementById(id).value.trim()) ? 'Enter an email address like name@example.com.' : ''); }

  document.querySelectorAll('[data-toggle-password]').forEach(function (btn) {
    btn.addEventListener('click', function () {
      var input = document.getElementById(btn.getAttribute('data-toggle-password'));
      var show = input.type === 'password';
      input.type = show ? 'text' : 'password';
      btn.textContent = show ? 'Hide' : 'Show';
      btn.setAttribute('aria-pressed', String(show));
    });
  });

  var login = document.getElementById('login-form');
  if (login) {
    login.addEventListener('submit', function (e) {
      e.preventDefault();
      var a = validEmail('email');
      var b = setError('password', document.getElementById('password').value ? '' : 'Enter your password.');
      if (!(a && b)) { notice('err', 'Fix the highlighted fields and try again.'); return; }
      notice('info', 'Your details look valid, but logging in connects to the server in Phase 4. Nothing was sent.');
    });
    document.getElementById('forgot').addEventListener('click', function (e) {
      e.preventDefault(); KL.toast('Password recovery is built in Phase 4. It is not available yet.');
    });
  }

  var reg = document.getElementById('register-form');
  if (reg) {
    reg.addEventListener('submit', function (e) {
      e.preventDefault();
      var pw = document.getElementById('password').value;
      var results = [
        setError('fullName', document.getElementById('fullName').value.trim().length < 2 ? 'Enter your full name.' : ''),
        validEmail('email'),
        setError('password', pw.length < 10 ? 'Use at least 10 characters.' :
          !(/[A-Za-z]/.test(pw) && /\d/.test(pw)) ? 'Include at least one letter and one number.' : ''),
        setError('confirm', document.getElementById('confirm').value !== pw ? 'The passwords do not match.' : '')
      ];
      if (results.indexOf(false) !== -1) { notice('err', 'Fix the highlighted fields and try again.'); return; }
      notice('info', 'Your details look valid, but creating the account connects to the server in Phase 4. Nothing was saved or sent.');
    });
  }
});