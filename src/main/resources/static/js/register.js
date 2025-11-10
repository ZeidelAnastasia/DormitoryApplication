async function register() {
  const firstName = document.getElementById('firstName').value.trim();
  const lastName = document.getElementById('lastName').value.trim();
  const phone = document.getElementById('phone').value.trim();
  const email = document.getElementById('email').value.trim();
  const password = document.getElementById('password').value.trim();
  const errorDiv = document.getElementById('error');

  errorDiv.textContent = "";

  if (!firstName || !lastName || !phone || !email || !password) {
    errorDiv.textContent = "Заполните все поля!";
    return;
  }

  try {
    const response = await fetch('/api/auth/register', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ firstName, lastName, phoneNumber: phone, email, password })
    });

    const text = await response.text();
    if (text === "OK") {
      alert("Регистрация успешна!");
      window.location.href = "/html/login.html";
    } else {
      errorDiv.textContent = "Ошибка регистрации!";
    }
  } catch (error) {
    console.error("Ошибка:", error);
    errorDiv.textContent = "Ошибка регистрации: " + error.message;
  }
}