package de.idigath.identityprovider;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import de.idigath.identityprovider.configuration.DeniedEndpoint;
import de.idigath.identityprovider.configuration.PermittedEndpoint;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.annotation.DirtiesContext.ClassMode;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@DirtiesContext(classMode = ClassMode.AFTER_EACH_TEST_METHOD)
@TestPropertySource(properties = {"PEPPER=sfkan245na29b2"})
class OAuth2AuthenticationTest {

  @Autowired MockMvc mvc;

  @Test
  void testOAuth2Token_whenClientRequestsTokenWithCredentials_thenOk() throws Exception {
    mvc.perform(
            post(PermittedEndpoint.TOKEN.toString())
                .param("grant_type", "client_credentials")
                .param("scope", "grants")
                .with(httpBasic("gateway-client", "secret")))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.access_token").exists())
        .andExpect(jsonPath("$.token_type").value("Bearer"))
        .andExpect(jsonPath("$.scope").value("grants"));
  }

  @ParameterizedTest
  @EnumSource(
      value = DeniedEndpoint.class,
      names = {
        "AUTHORIZE",
        "PAR",
        "DEVICE_AUTHORIZATION",
        "DEVICE_VERIFICATION",
        "INTROSPECT",
        "REVOKE",
        "USERINFO",
        "LOGOUT",
        "REGISTER"
      })
  void testOAuth2Endpoint_whenCallDeniedEndpoint_then4xxClientError(DeniedEndpoint endpoint)
      throws Exception {
    mvc.perform(post(endpoint.toString()).with(httpBasic("gateway-client", "secret")))
        .andExpect(status().is4xxClientError());
  }

  @ParameterizedTest
  @EnumSource(
      value = PermittedEndpoint.class,
      names = {
        "WELL_KNOWN",
        "JWKS",
      })
  void testOAuth2Endpoint_whenCallpermitEndpoint_thenOk(PermittedEndpoint endpoint)
      throws Exception {
    mvc.perform(get(endpoint.toString(), "")).andExpect(status().isOk());
  }
}
