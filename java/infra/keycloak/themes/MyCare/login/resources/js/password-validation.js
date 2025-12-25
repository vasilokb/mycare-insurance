document.addEventListener('DOMContentLoaded', function() {
  const newPassword = document.getElementById('password-new');
  const confirmPassword = document.getElementById('password-confirm');
  const strengthMeter = document.getElementById('password-strength');
  const strengthBar = strengthMeter.querySelector('.strength-bar');
  const requirements = {
    length: document.querySelector('.req-length'),
    uppercase: document.querySelector('.req-uppercase'),
    digit: document.querySelector('.req-digit'),
    symbol: document.querySelector('.req-symbol')
  };

  newPassword.addEventListener('input', function() {
    const password = this.value;

    // Валидация сложности
    const hasLength = password.length >= 8;
    const hasUppercase = /[A-Z]/.test(password);
    const hasDigit = /\d/.test(password);
    const hasSymbol = /[#?!@$%^&*\-_]/.test(password);

    // Визуальная обратная связь
    requirements.length.classList.toggle('valid', hasLength);
    requirements.uppercase.classList.toggle('valid', hasUppercase);
    requirements.digit.classList.toggle('valid', hasDigit);
    requirements.symbol.classList.toggle('valid', hasSymbol);

    // Индикатор сложности
    const strength = (hasLength ? 1 : 0) + (hasUppercase ? 1 : 0) + (hasDigit ? 1 : 0) + (hasSymbol ? 1 : 0);
    strengthBar.style.width = (strength * 25) + '%';
    strengthBar.className = 'strength-bar strength-' + strength;
  });

  confirmPassword.addEventListener('input', function() {
    const matchStatus = document.getElementById('password-match');
    const inputPass = document.getElementById("password-confirm");
    const labelPass = document.getElementById("password-confirm-label");

    if (this.value && this.value !== newPassword.value) {
      matchStatus.hidden = false;
      matchStatus.className = 'password-match-status error';
      inputPass.className = "form-input error";
      labelPass.className = "input-label error";
    } else {
      matchStatus.hidden = true;
      matchStatus.className = 'password-match-status success';
      inputPass.className = "form-input";
      labelPass.className = "input-label";
    }
  });
});