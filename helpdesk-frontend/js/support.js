document.addEventListener("DOMContentLoaded", async function () {
  // Check login
  if (!getToken()) {
    window.location.href = "../login.html";
    return;
  }

  // Display support employee name
  const user = getUser();

  if (user) {
    document.getElementById("welcomeUser").textContent =
      `Welcome, ${user.name}`;
  }

  // Load assigned tickets
  try {
    const assignments = await apiRequest("/support/assignments");

    // Calculate ticket statistics
    const total = assignments.length;

    const open = assignments.filter(
      (ticket) => ticket.status === "OPEN",
    ).length;

    const inProgress = assignments.filter(
      (ticket) => ticket.status === "IN_PROGRESS",
    ).length;

    const resolved = assignments.filter(
      (ticket) => ticket.status === "RESOLVED",
    ).length;

    // Display statistics
    document.getElementById("totalTickets").textContent = total;
    document.getElementById("openTickets").textContent = open;
    document.getElementById("inProgressTickets").textContent = inProgress;
    document.getElementById("resolvedTickets").textContent = resolved;
  } catch (error) {
    alert("Unable to load assigned tickets: " + error.message);
  }
});
