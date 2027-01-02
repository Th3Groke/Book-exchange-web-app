package com.se_ltd.bookExchange;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.se_ltd.bookExchange.util.SessionUtils;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class AuthIntegrationTest {
  @Autowired private MockMvc mockMvc;

  @Test
  void registerCreatesUserAndNormalizesEmail() throws Exception {
    mockMvc
        .perform(
            post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(
                    """
                    {"email": "NewUser@Example.com", "password": "password123"}
                    """))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.id").isNumber())
        .andExpect(jsonPath("$.email").value("newuser@example.com"))
        .andExpect(jsonPath("$.role").value("USER"))
        .andExpect(jsonPath("$.passwordHash").doesNotExist());
  }

  @Test
  void registerRejectsDuplicateEmail() throws Exception {
    registerUser("duplicate@example.com", "password123");

    mockMvc
        .perform(
            post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(
                    """
                    {"email": "DUPLICATE@example.com", "password": "password123"}
                    """))
        .andExpect(status().isConflict())
        .andExpect(jsonPath("$.message").value("An account with this email already exists."));
  }

  @Test
  void registerRejectsInvalidInput() throws Exception {
    mockMvc
        .perform(
            post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(
                    """
                    {"email": "not-an-email", "password": "char5"}
                    """))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.message").isNotEmpty());
  }

  @Test
  void loginReturnsSessionAndMeAndLogoutWorkEndToEnd() throws Exception {
    registerUser("jacek@example.com", "password123");

    MvcResult loginResult =
        mockMvc
            .perform(
                post("/api/auth/login")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(
                        """
                        {"email": "jacek@example.com", "password": "password123"}
                        """))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.email").value("jacek@example.com"))
            .andExpect(jsonPath("$.role").value("USER"))
            .andReturn();

    MockHttpSession session = (MockHttpSession) loginResult.getRequest().getSession(false);
    assertThat(session).isNotNull();
    assertThat(session.getAttribute(SessionUtils.USER_ID_ATTR)).isNotNull();

    mockMvc
        .perform(get("/api/auth/me").session(session))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.email").value("jacek@example.com"));

    mockMvc.perform(post("/api/auth/logout").session(session)).andExpect(status().isNoContent());

    assertThat(session.isInvalid()).isTrue();

    mockMvc
        .perform(get("/api/auth/me").session(session))
        .andExpect(status().isUnauthorized())
        .andExpect(jsonPath("$.message").value("Not logged in."));
  }

  @Test
  void loginRejectsWrongPasswordAndUnknownEmail() throws Exception {
    registerUser("wojtek@example.com", "password123");

    mockMvc
        .perform(
            post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(
                    """
                    {"email": "wojtek@example.com", "password": "wrong-password"}
                    """))
        .andExpect(status().isUnauthorized())
        .andExpect(jsonPath("$.message").value("Invalid email or password."));

    mockMvc
        .perform(
            post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(
                    """
                    {"email": "not-wojtek@example.com", "password": "password123"}
                    """))
        .andExpect(status().isUnauthorized())
        .andExpect(jsonPath("$.message").value("Invalid email or password."));
  }

  @Test
  void meWithoutSessionReturnsUnauthorized() throws Exception {
    mockMvc
        .perform(get("/api/auth/me"))
        .andExpect(status().isUnauthorized())
        .andExpect(jsonPath("$.message").value("Not logged in."));
  }

  private void registerUser(String email, String password) throws Exception {
    mockMvc
        .perform(
            post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(
                    "{\"email\": \""
                        + email
                        + "\", \"password\": \""
                        + password
                        + "\"}")) // I know this syntax looks ugly
        .andExpect(status().isCreated());
  }
}
