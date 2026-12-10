const authGuest = document.getElementById("auth-guest");
const authUser = document.getElementById("auth-user");
const userEmailEl = document.getElementById("user-email");
const logoutBtn = document.getElementById("logout-btn");

async function initAuth() {
  try {
    const user = await api.me();
    userEmailEl.textContent = user.email;
    authGuest.hidden = true;
    authUser.hidden = false;
  } catch (err) {
    authGuest.hidden = false;
    authUser.hidden = true;
  }
}

if (logoutBtn) {
  logoutBtn.addEventListener("click", async () => {
    try {
      await api.logout();
      window.location.reload();
    } catch (err) {
      console.error("Logout failed:", err);
    }
  });
}
initAuth();
