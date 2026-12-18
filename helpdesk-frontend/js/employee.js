document.addEventListener("DOMContentLoaded", async function () {
  // Check login token
  if (!getToken()) {
    window.location.href = "../login.html";
    return;
  }

  // Display employee name
  const user = getUser();

  if (user) {
    document.getElementById("welcomeUser").textContent =
      "Welcome, " + user.name;
  }

  try {
    // Get employee's tickets from backend
    const tickets = await apiRequest("/tickets/my-tickets");

    // Calculate ticket statistics
    const total = tickets.length;

    const open = tickets.filter((ticket) => ticket.status === "OPEN").length;

    const inProgress = tickets.filter(
      (ticket) => ticket.status === "IN_PROGRESS",
    ).length;

    const resolved = tickets.filter(
      (ticket) => ticket.status === "RESOLVED",
    ).length;

    // Display statistics
    document.getElementById("totalTickets").textContent = total;
    document.getElementById("openTickets").textContent = open;
    document.getElementById("inProgressTickets").textContent = inProgress;
    document.getElementById("resolvedTickets").textContent = resolved;
  } catch (error) {
    alert(error.message);
  }
});
