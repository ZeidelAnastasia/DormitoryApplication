async function loadAdmin() {
  try {
    const response = await fetch('/api/dormitory_staff/me');
    if (!response.ok) {
      window.location.href = "/html/login.html";
      return;
    }
    const a = await response.json();
    document.getElementById('firstName').value = a.first_name;
    document.getElementById('lastName').value = a.last_name;
    document.getElementById('email').value = a.email;
    document.getElementById('phone').value = a.phone;
  } catch (e) {
    console.error(e);
  }
}

document.getElementById('logoutBtn').onclick = async () => {
  await fetch('/api/auth/logout', { method: 'POST' });
  window.location.href = "/html/login.html";
};

loadAdmin();