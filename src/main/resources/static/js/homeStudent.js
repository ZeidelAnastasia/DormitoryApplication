document.addEventListener('DOMContentLoaded', () => {
  // Проверяем авторизацию
  const user = JSON.parse(localStorage.getItem('user'));
  const role = localStorage.getItem('role');

  console.log('User:', user); // Для отладки
  console.log('Role:', role); // Для отладки

  if (!user || !role || role !== 'STUDENT') {
    console.log('Not authorized, redirecting to login');
    window.location.href = "/html/login.html";
    return;
  }

  // Загружаем данные студента если проверка прошла
  loadStudent();

  // Назначаем обработчик для кнопки выхода
  document.getElementById('logoutBtn').addEventListener('click', () => {
    localStorage.clear();
    window.location.href = "/html/login.html";
  });
});

async function loadStudent() {
  try {
    const user = JSON.parse(localStorage.getItem('user'));

    if (!user || !user.studentId) {
      throw new Error('User data not found');
    }

    // Заполняем форму данными студента
    document.getElementById('firstName').value = user.firstName  || '';
    document.getElementById('lastName').value = user.lastName || '';
    document.getElementById('patronymic').value = user.patronymic || '';
    document.getElementById('faculty').value = user.faculty || '';
    document.getElementById('group').value = user.group || '';
    document.getElementById('course').value = user.course || '';
    const birthDate = user.birthDate ? user.birthDate.split('T')[0] : '';
        document.getElementById('birthDate').value = birthDate;
    document.getElementById('email').value = user.email || '';
    document.getElementById('phone').value = user.phoneNumber  || '';

  } catch (error) {
    console.error('Error loading student data:', error);
    // Можно показать сообщение об ошибке, но не перенаправлять сразу
    const errorElement = document.getElementById('errorMessage');
    if (errorElement) {
      errorElement.textContent = 'Ошибка загрузки данных: ' + error.message;
    }
  }
}