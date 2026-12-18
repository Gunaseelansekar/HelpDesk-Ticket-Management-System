document.addEventListener("DOMContentLoaded", async function () {
  // Check admin login
  if (!getToken()) {
    window.location.href = "../login.html";
    return;
  }

  const ticketSelect = document.getElementById("ticketId");
  const employeeSelect = document.getElementById("employeeId");
  const form = document.getElementById("assignTicketForm");
  const message = document.getElementById("message");

  // Load tickets and support employees
  async function loadData() {
    try {
      const tickets = await apiRequest("/admin/tickets");
      const users = await apiRequest("/admin/users");

      // Populate ticket dropdown
      ticketSelect.innerHTML = '<option value="">Select a Ticket</option>';

      tickets.forEach((ticket) => {
        const option = document.createElement("option");
        option.value = ticket.id;
        option.textContent = `#${ticket.id} - ${ticket.title} (${ticket.status})`;

        ticketSelect.appendChild(option);
      });

      // Populate support employee dropdown
      employeeSelect.innerHTML =
        '<option value="">Select Support Employee</option>';

      const supportEmployees = users.filter((user) => user.role === "SUPPORT");

      supportEmployees.forEach((employee) => {
        const option = document.createElement("option");
        option.value = employee.id;
        option.textContent = `${employee.name} (${employee.email})`;

        employeeSelect.appendChild(option);
      });

      if (tickets.length === 0) {
        ticketSelect.innerHTML =
          '<option value="">No tickets available</option>';
      }

      if (supportEmployees.length === 0) {
        employeeSelect.innerHTML =
          '<option value="">No support employees found</option>';
      }
    } catch (error) {
      alert("Unable to load data: " + error.message);
    }
  }

  await loadData();

  // Assign ticket
  form.addEventListener("submit", async function (event) {
    event.preventDefault();

    const ticketId = Number(ticketSelect.value);
    const employeeId = Number(employeeSelect.value);

    if (!ticketId || !employeeId) {
      message.textContent = "Please select both fields.";
      return;
    }

    try {
      const result = await apiRequest("/admin/assignments", "POST", {
        ticketId: ticketId,
        employeeId: employeeId,
      });

      message.textContent =
        typeof result === "string" ? result : "Ticket assigned successfully!";

      form.reset();
    } catch (error) {
      message.textContent = "Assignment failed: " + error.message;
    }
  });
});
