document.addEventListener("DOMContentLoaded", function () {
  // Check whether user is logged in
  if (!getToken()) {
    window.location.href = "../login.html";
    return;
  }

  const ticketForm = document.getElementById("ticketForm");

  if (ticketForm) {
    ticketForm.addEventListener("submit", async function (event) {
      event.preventDefault();

      const title = document.getElementById("title").value.trim();
      const description = document.getElementById("description").value.trim();
      const priority = document.getElementById("priority").value;

      const ticketData = {
        title: title,
        description: description,
        priority: priority,
      };

      try {
        const response = await apiRequest("/tickets", "POST", ticketData);

        alert("Ticket created successfully!");

        ticketForm.reset();

        window.location.href = "my-tickets.html";
      } catch (error) {
        alert(error.message);
      }
    });
  }
});
