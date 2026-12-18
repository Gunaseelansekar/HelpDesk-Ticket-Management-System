document.addEventListener("DOMContentLoaded", async function () {
  // Check admin login
  if (!getToken()) {
    window.location.href = "../login.html";
    return;
  }

  const tableBody = document.getElementById("ticketTableBody");

  // Load all tickets
  async function loadTickets() {
    try {
      const tickets = await apiRequest("/admin/tickets");

      tableBody.innerHTML = "";

      if (tickets.length === 0) {
        tableBody.innerHTML = `
                    <tr>
                        <td colspan="6">No tickets found.</td>
                    </tr>
                `;
        return;
      }

      tickets.forEach((ticket) => {
        const row = document.createElement("tr");

        row.innerHTML = `
                    <td>${ticket.id}</td>
                    <td>${ticket.title}</td>
                    <td>${ticket.createdBy}</td>
                    <td>
                        <select class="priority-select">
                            <option value="LOW" ${ticket.priority === "LOW" ? "selected" : ""}>LOW</option>
                            <option value="MEDIUM" ${ticket.priority === "MEDIUM" ? "selected" : ""}>MEDIUM</option>
                            <option value="HIGH" ${ticket.priority === "HIGH" ? "selected" : ""}>HIGH</option>
                            <option value="URGENT" ${ticket.priority === "URGENT" ? "selected" : ""}>URGENT</option>
                        </select>
                    </td>
                    <td>${ticket.status}</td>
                    <td>
                        <button class="btn-primary update-btn">Update</button>
                        <button class="btn-logout delete-btn">Delete</button>
                    </td>
                `;

        const prioritySelect = row.querySelector(".priority-select");
        const updateButton = row.querySelector(".update-btn");
        const deleteButton = row.querySelector(".delete-btn");

        // Update priority
        updateButton.addEventListener("click", async function () {
          try {
            await apiRequest(`/admin/tickets/${ticket.id}/priority`, "PUT", {
              priority: prioritySelect.value,
            });

            alert("Ticket priority updated successfully!");
            await loadTickets();
          } catch (error) {
            alert("Update failed: " + error.message);
          }
        });

        // Delete ticket
        deleteButton.addEventListener("click", async function () {
          const confirmed = confirm(
            "Are you sure you want to delete this ticket?",
          );

          if (!confirmed) return;

          try {
            await apiRequest(`/admin/tickets/${ticket.id}`, "DELETE");

            alert("Ticket deleted successfully!");
            await loadTickets();
          } catch (error) {
            alert("Delete failed: " + error.message);
          }
        });

        tableBody.appendChild(row);
      });
    } catch (error) {
      tableBody.innerHTML = `
                <tr>
                    <td colspan="6">
                        Unable to load tickets: ${error.message}
                    </td>
                </tr>
            `;
    }
  }

  await loadTickets();
});
