document.addEventListener("DOMContentLoaded", async function () {
  // Check login
  if (!getToken()) {
    window.location.href = "../login.html";
    return;
  }

  const tableBody = document.getElementById("ticketTableBody");

  try {
    // Fetch employee tickets
    const tickets = await apiRequest("/tickets/my-tickets");

    tableBody.innerHTML = "";

    if (tickets.length === 0) {
      tableBody.innerHTML = `
                <tr>
                    <td colspan="5">No tickets found.</td>
                </tr>
            `;
      return;
    }

    // Display each ticket
    tickets.forEach((ticket) => {
      const row = document.createElement("tr");

      const values = [ticket.id, ticket.title, ticket.priority, ticket.status];

      values.forEach((value) => {
        const cell = document.createElement("td");
        cell.textContent = value;
        row.appendChild(cell);
      });

      const actionCell = document.createElement("td");
      const viewLink = document.createElement("a");

      viewLink.href = `ticket-details.html?id=${ticket.id}`;
      viewLink.textContent = "View";

      actionCell.appendChild(viewLink);
      row.appendChild(actionCell);

      tableBody.appendChild(row);
    });
  } catch (error) {
    tableBody.innerHTML = `
            <tr>
                <td colspan="5">Unable to load tickets.</td>
            </tr>
        `;

    alert(error.message);
  }
});
