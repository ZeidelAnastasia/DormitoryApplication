document.addEventListener('DOMContentLoaded', () => {
  const user = JSON.parse(localStorage.getItem('user'));
  const role = localStorage.getItem('role');

  console.log('Admin User:', user); // Для отладки
  console.log('Admin Role:', role); // Для отладки

  if (!user || role !== 'ADMIN') {
    console.log('Not authorized as admin, redirecting to login');
    window.location.href = "/html/login.html";
    return;
  }

  // Загружаем данные администратора если проверка прошла
  loadAdmin();

  // Назначаем обработчик для кнопки выхода
  document.getElementById('logoutBtn').addEventListener('click', () => {
    localStorage.clear();
    window.location.href = "/html/login.html";
  });
});

async function loadAdmin() {
  try {
    const user = JSON.parse(localStorage.getItem('user'));

    // Проверяем наличие данных пользователя
    if (!user) {
      throw new Error('User data not found');
    }

    console.log('Loading admin data:', user); // Для отладки

    document.getElementById('firstName').value = user.firstName || user.first_name || '';
    document.getElementById('lastName').value = user.lastName || user.last_name || '';
    document.getElementById('email').value = user.email || '';
    document.getElementById('phone').value = user.phoneNumber || user.phone || '';

  } catch (error) {
    console.error('Error loading admin data:', error);
    const errorElement = document.getElementById('errorMessage');
    if (errorElement) {
      errorElement.textContent = 'Ошибка загрузки данных: ' + error.message;
    }
  }
}