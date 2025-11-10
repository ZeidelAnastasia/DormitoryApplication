async function login() {
  const email = document.getElementById('email').value.trim();
  const password = document.getElementById('password').value.trim();
  const errorDiv = document.getElementById('error');

  errorDiv.textContent = "";

  if (!email || !password) {
    errorDiv.textContent = "Введите email и пароль!";
    return;
  }

  try {
    const response = await fetch('/api/auth/login', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ email, password })
    });

    if (!response.ok) {
      const msg = await response.text();
      throw new Error(msg || "Ошибка входа");
    }

    const role = await response.text();
    if (role === "STUDENT") {
      window.location.href = "/html/homeStudent.html";
    } else if (role === "ADMIN") {
      window.location.href = "/html/homeAdmin.html";
    } else {
      errorDiv.textContent = "Неверный логин или пароль!";
    }
  } catch (error) {
    console.error("Ошибка:", error);
    errorDiv.textContent = "Ошибка входа: " + error.message;
  }
}