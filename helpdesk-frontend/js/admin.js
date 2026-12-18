document.addEventListener("DOMContentLoaded", async function () {
  // Check authentication
  if (!getToken()) {
    window.location.href = "../login.html";
    return;
  }

  // Display admin name
  const user = getUser();

  if (user) {
    document.getElementById("welcomeUser").textContent =
      `Welcome, ${user.name}`;
  }

  // Load dashboard statistics
  try {
    const dashboard = await apiRequest("/admin/dashboard");

    document.getElementById("totalTickets").textContent =
      dashboard.totalTickets;

    document.getElementById("openTickets").textContent = dashboard.openTickets;

    document.getElementById("inProgressTickets").textContent =
      dashboard.inProgressTickets;

    document.getElementById("resolvedTickets").textContent =
      dashboard.resolvedTickets;
  } catch (error) {
    alert("Unable to load dashboard: " + error.message);
  }
});
