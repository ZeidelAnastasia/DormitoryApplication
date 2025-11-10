async function loadStudent() {
  try {
    const response = await fetch('/api/student/me');
    if (!response.ok) {
      window.location.href = "/html/login.html";
      return;
    }
    const s = await response.json();
    document.getElementById('firstName').value = s.first_name;
    document.getElementById('lastName').value = s.last_name;
    document.getElementById('patronymic').value = s.patronymic;
    document.getElementById('faculty').value = s.faculty;
    document.getElementById('group').value = s.group_name;
    document.getElementById('course').value = s.course;
    document.getElementById('birthDate').value = s.birth_date;
    document.getElementById('email').value = s.email;
    document.getElementById('phone').value = s.phone;
  } catch (e) {
    console.error(e);
  }
}

document.getElementById('logoutBtn').onclick = async () => {
  await fetch('/api/auth/logout', { method: 'POST' });
  window.location.href = "/html/login.html";
};

loadStudent();