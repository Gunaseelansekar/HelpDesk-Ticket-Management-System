document.addEventListener("DOMContentLoaded", function () {
  if (!getToken()) {
    window.location.href = "../login.html";
    return;
  }

  loadAssignedTickets();
});

// Fetch assigned tickets
async function loadAssignedTickets() {
  const tableBody = document.getElementById("assignedTicketTable");

  try {
    const assignments = await apiRequest("/support/assignments");

    tableBody.innerHTML = "";

    if (assignments.length === 0) {
      tableBody.innerHTML = `
                <tr>
                    <td colspan="6">No tickets assigned to you.</td>
                </tr>
            `;
      return;
    }

    assignments.forEach((ticket) => {
      const row = document.createElement("tr");

      const values = [
        ticket.ticketId,
        ticket.title,
        ticket.priority,
        ticket.status,
        ticket.createdBy,
      ];

      values.forEach((value) => {
        const cell = document.createElement("td");
        cell.textContent = value ?? "";
        row.appendChild(cell);
      });

      // Status update controls
      const actionCell = document.createElement("td");

      const statusSelect = document.createElement("select");

      ["IN_PROGRESS", "RESOLVED"].forEach((status) => {
        const option = document.createElement("option");
        option.value = status;
        option.textContent = status;
        statusSelect.appendChild(option);
      });

      statusSelect.value =
        ticket.status === "IN_PROGRESS" ? "IN_PROGRESS" : "RESOLVED";

      const updateButton = document.createElement("button");
      updateButton.textContent = "Update";
      updateButton.className = "btn-primary";

      updateButton.addEventListener("click", async function () {
        await updateTicketStatus(ticket.ticketId, statusSelect.value);
      });

      actionCell.appendChild(statusSelect);
      actionCell.appendChild(updateButton);

      row.appendChild(actionCell);
      tableBody.appendChild(row);
    });
  } catch (error) {
    tableBody.innerHTML = `
            <tr>
                <td colspan="6">Unable to load tickets: ${error.message}</td>
            </tr>
        `;
  }
}

// Update ticket status
async function updateTicketStatus(ticketId, status) {
  try {
    await apiRequest(`/support/tickets/${ticketId}/status`, "PUT", {
      status: status,
    });

    alert("Ticket status updated successfully!");

    loadAssignedTickets();
  } catch (error) {
    alert(error.message);
  }
}
