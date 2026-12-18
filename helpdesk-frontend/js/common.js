// Get JWT token from browser storage
function getToken() {
  return localStorage.getItem("token");
}

// Get logged-in user details
function getUser() {
  const user = localStorage.getItem("user");
  return user ? JSON.parse(user) : null;
}

// Make API requests
async function apiRequest(url, method = "GET", data = null) {
  const headers = {
    "Content-Type": "application/json",
  };

  const token = getToken();

  if (token) {
    headers["Authorization"] = `Bearer ${token}`;
  }

  const options = {
    method: method,
    headers: headers,
  };

  if (data !== null) {
    options.body = JSON.stringify(data);
  }

    const response = await fetch(API_BASE_URL + url, options);
    if (response.status === 401) {
      logout();
      throw new Error("Session expired. Please login again.");
    }
    if (response.status === 204) {
    return null;
  }

  // Read response as text first
  const result = await response.text();

  // Handle errors
  if (!response.ok) {
    let errorMessage = result;

    try {
      const errorData = JSON.parse(result);
      errorMessage = errorData.message || result;
    } catch {
      // Response is plain text
    }

    throw new Error(errorMessage || "Something went wrong");
  }

  // Handle both JSON and plain text
  try {
    return JSON.parse(result);
  } catch {
    return result;
  }
}

// Logout user
function logout() {
  localStorage.removeItem("token");
  localStorage.removeItem("user");

  window.location.href = "/helpdesk-frontend/login.html";
}

function checkRole(allowedRoles) {
  const token = getToken();
  const user = getUser();

  // Check login
  if (!token || !user) {
    window.location.href = "/helpdesk-frontend/login.html";
    return false;
  }

  // Check user role
  if (!allowedRoles.includes(user.role)) {
    alert("Access denied! You are not authorized to access this page.");

    // Redirect based on actual role
    if (user.role === "ADMIN") {
      window.location.href = "/helpdesk-frontend/admin/dashboard.html";
    } else if (user.role === "SUPPORT") {
      window.location.href = "/helpdesk-frontend/support/dashboard.html";
    } else {
      window.location.href = "/helpdesk-frontend/employee/dashboard.html";
    }

    return false;
  }

  return true;
}
