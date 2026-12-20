package com.distribution.security;

import com.distribution.TestcontainersConfiguration;
import com.distribution.database.DbInit;
import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Login flow used by the React client: POST /login returns a JWT, which then
 * opens every other endpoint. Guards against the password-encoder mismatch and
 * the missing "anyRequest" rule that made every call return 403.
 */
@SpringBootTest
@Import(TestcontainersConfiguration.class)
class AuthenticationIntegrationTest {
    @MockitoBean
    DbInit dbInit;
    @Autowired
    WebApplicationContext context;
    MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(context).apply(springSecurity()).build();
    }

    @Test
    void loginWithValidCredentialsReturnsJwt() throws Exception {
        mockMvc.perform(login("sergiu", "sergiu")).andExpect(status().isOk()).andExpect(jsonPath("$.jwt").isNotEmpty());
    }

    @Test
    void loginWithWrongPasswordIsRejected() throws Exception {
        mockMvc.perform(login("sergiu", "wrong")).andExpect(status().isUnauthorized());
    }

    @Test
    void loginWithUnknownUserIsRejected() throws Exception {
        mockMvc.perform(login("someone-else", "sergiu")).andExpect(status().isUnauthorized());
    }

    @Test
    void protectedEndpointWithTokenIsAllowed() throws Exception {
        String body = mockMvc.perform(login("sergiu", "sergiu")).andExpect(status().isOk()).andReturn().getResponse()
                .getContentAsString();
        String jwt = JsonPath.read(body, "$.jwt");
        mockMvc.perform(get("/categories").header("Authorization", "Bearer " + jwt)).andExpect(status().isOk());
    }

    @Test
    void protectedEndpointWithoutTokenIsRejected() throws Exception {
        mockMvc.perform(get("/categories")).andExpect(status().is4xxClientError());
    }

    private static org.springframework.test.web.servlet.RequestBuilder login(String username, String password) {
        return post("/login").contentType(MediaType.APPLICATION_JSON)
                .content("{\"username\":\"" + username + "\",\"password\":\"" + password + "\"}");
    }
}
