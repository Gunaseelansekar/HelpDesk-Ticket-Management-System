document.addEventListener("DOMContentLoaded", async function () {
  if (!getToken()) {
    window.location.href = "../login.html";
    return;
  }

  // Get ticket ID from URL
  const params = new URLSearchParams(window.location.search);
  const ticketId = params.get("id");

  if (!ticketId || !/^\d+$/.test(ticketId)) {
    alert("Invalid ticket ID");
    window.location.href = "my-tickets.html";
    return;
  }

  const commentsList = document.getElementById("commentsList");

  // Load ticket details
  async function loadTicket() {
    const tickets = await apiRequest("/tickets/my-tickets");

    const ticket = tickets.find((item) => String(item.id) === ticketId);

    if (!ticket) {
      throw new Error("Ticket not found");
    }

    document.getElementById("ticketId").textContent = ticket.id;
    document.getElementById("ticketTitle").textContent = ticket.title;
    document.getElementById("ticketDescription").textContent =
      ticket.description;
    document.getElementById("ticketPriority").textContent = ticket.priority;
    document.getElementById("ticketStatus").textContent = ticket.status;
  }

  // Load ticket comments
  async function loadComments() {
    const comments = await apiRequest(`/tickets/${ticketId}/comments`);

    commentsList.innerHTML = "";

    if (comments.length === 0) {
      commentsList.textContent = "No comments yet.";
      return;
    }

    comments.forEach((comment) => {
      const commentBox = document.createElement("div");
      commentBox.className = "comment-box";

      const name = document.createElement("h4");
      name.textContent = comment.userName;

      const message = document.createElement("p");
      message.textContent = comment.message;

      const date = document.createElement("small");
      date.textContent = new Date(comment.createdAt).toLocaleString();

      commentBox.append(name, message, date);
      commentsList.appendChild(commentBox);
    });
  }

  try {
    await loadTicket();
    await loadComments();
  } catch (error) {
    alert(error.message);
    window.location.href = "my-tickets.html";
    return;
  }

  // Add a new comment
  const commentForm = document.getElementById("commentForm");

  commentForm.addEventListener("submit", async function (event) {
    event.preventDefault();

    const message = document.getElementById("commentMessage").value.trim();

    if (!message) {
      alert("Please enter a comment.");
      return;
    }

    try {
      await apiRequest(`/tickets/${ticketId}/comments`, "POST", {
        message: message,
      });

      alert("Comment added successfully!");

      commentForm.reset();
      await loadComments();
    } catch (error) {
      alert(error.message);
    }
  });
});
