const registerForm = document.getElementById("register-form");

if (registerForm) {
  const errorEl = document.getElementById("error-message");
  const submitBtn = document.getElementById("submit-btn");

  registerForm.addEventListener("submit", async (event) => {
    event.preventDefault();
    errorEl.textContent = "";

    const email = registerForm.email.value.trim();
    const password = registerForm.password.value;
    const confirmPassword = registerForm.confirmPassword.value;

    if (password !== confirmPassword) {
      errorEl.textContent = "Passwords do not match.";
      return;
    }

    submitBtn.disabled = true;
    submitBtn.textContent = "Registering...";

    try {
      await api.register(email, password);
      window.location.href = "/login.html";
    } catch (err) {
      if (err.status === 409) {
        errorEl.textContent = "An account with this email already exists.";
      } else if (err.status === 400) {
        errorEl.textContent = err.message;
      } else if (!err.status) {
        errorEl.textContent =
          "Server cannot be reached. (did you run the docker u idiot?)";
      } else {
        errorEl.textContent = "Something went wrong. Please try again.";
      }
    } finally {
      submitBtn.disabled = false;
      submitBtn.textContent = "Register";
    }
  });
}

const loginForm = document.getElementById("login-form");

if (loginForm) {
  const errorEl = document.getElementById("error-message");
  const submitBtn = document.getElementById("submit-btn");

  loginForm.addEventListener("submit", async (event) => {
    event.preventDefault();
    errorEl.textContent = "";

    const email = loginForm.email.value.trim();
    const password = loginForm.password.value;
    submitBtn.disabled = true;
    submitBtn.textContent = "Logging in...";

    try {
      await api.login(email, password);
      window.location.href = "/index.html";
    } catch (err) {
      if (err.status === 401) {
        errorEl.textContent = "Invalid email or password.";
      } else if (err.status === 400) {
        errorEl.textContent = err.message;
      } else if (!err.status) {
        errorEl.textContent = "Server cannot be reached.";
      } else {
        errorEl.textContent = "Something went wrong. Please try again.";
      }
    } finally {
      submitBtn.disabled = false;
      submitBtn.textContent = "Login";
    }
  });
}
