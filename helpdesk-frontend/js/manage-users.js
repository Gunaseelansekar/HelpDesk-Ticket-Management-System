document.addEventListener("DOMContentLoaded", async function () {
  // Check Admin login
  if (!getToken()) {
    window.location.href = "../login.html";
    return;
  }

  const tableBody = document.getElementById("userTableBody");

  // Load all users
  async function loadUsers() {
    try {
      const users = await apiRequest("/admin/users");

      tableBody.innerHTML = "";

      if (users.length === 0) {
        tableBody.innerHTML = `
                    <tr>
                        <td colspan="6">No users found.</td>
                    </tr>
                `;
        return;
      }

      users.forEach((user) => {
        const row = document.createElement("tr");

        row.innerHTML = `
                    <td>${user.id}</td>
                    <td>${user.name}</td>
                    <td>${user.email}</td>
                    <td>${user.role}</td>

                    <td>
                        <select class="role-select">
                            <option value="EMPLOYEE" ${user.role === "EMPLOYEE" ? "selected" : ""}>EMPLOYEE</option>
                            <option value="SUPPORT" ${user.role === "SUPPORT" ? "selected" : ""}>SUPPORT</option>
                            <option value="ADMIN" ${user.role === "ADMIN" ? "selected" : ""}>ADMIN</option>
                        </select>
                    </td>

                    <td>
                        <button class="btn-primary update-btn">
                            Update
                        </button>
                    </td>
                `;

        const roleSelect = row.querySelector(".role-select");
        const updateButton = row.querySelector(".update-btn");

        updateButton.addEventListener("click", async function () {
          const newRole = roleSelect.value;

          try {
            await apiRequest(`/admin/users/${user.id}/role`, "PUT", {
              role: newRole,
            });

            alert("User role updated successfully!");

            await loadUsers();
          } catch (error) {
            alert("Role update failed: " + error.message);
          }
        });

        tableBody.appendChild(row);
      });
    } catch (error) {
      tableBody.innerHTML = `
                <tr>
                    <td colspan="6">
                        Unable to load users: ${error.message}
                    </td>
                </tr>
            `;
    }
  }

  await loadUsers();
});
