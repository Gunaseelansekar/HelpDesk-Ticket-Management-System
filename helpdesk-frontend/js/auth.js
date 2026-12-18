// Login user
async function loginUser(email, password) {
  try {
    const response = await apiRequest("/users/login", "POST", {
      email: email,
      password: password,
    });

    // Store JWT token
    localStorage.setItem("token", response.token);

    // Get logged-in user details
    const user = await apiRequest(`/users/email/${encodeURIComponent(email)}`);

    // Store user details
    localStorage.setItem("user", JSON.stringify(user));

    // Redirect based on role
    if (user.role === "ADMIN") {
      window.location.href = "admin/dashboard.html";
    } else if (user.role === "SUPPORT") {
      window.location.href = "support/dashboard.html";
    } else {
      window.location.href = "employee/dashboard.html";
    }
  } catch (error) {
    alert(error.message);
  }
}

// Connect login form
document.addEventListener("DOMContentLoaded", function () {
  const loginForm = document.getElementById("loginForm");

  if (loginForm) {
    loginForm.addEventListener("submit", function (event) {
      event.preventDefault();

      const email = document.getElementById("email").value.trim();
      const password = document.getElementById("password").value;

      loginUser(email, password);
    });
  }
});

// Register new employee
async function registerUser(name, email, password) {
  try {
    await apiRequest("/users/register", "POST", {
      name: name,
      email: email,
      password: password,
    });

    alert("Registration successful! Please login.");

    window.location.href = "login.html";
  } catch (error) {
    alert(error.message);
  }
}

// Connect registration form
document.addEventListener("DOMContentLoaded", function () {
  const registerForm = document.getElementById("registerForm");

  if (registerForm) {
    registerForm.addEventListener("submit", function (event) {
      event.preventDefault();

      const name = document.getElementById("name").value.trim();
      const email = document.getElementById("email").value.trim();
      const password = document.getElementById("password").value;
      const confirmPassword = document.getElementById("confirmPassword").value;

      // Name validation
      if (name.length < 3) {
        alert("Name must contain at least 3 characters.");
        return;
      }

      // Password validation
      if (password.length < 8) {
        alert("Password must contain at least 8 characters.");
        return;
      }

      // Confirm password validation
      if (password !== confirmPassword) {
        alert("Passwords do not match!");
        return;
      }

      registerUser(name, email, password);
    });
  }
});
