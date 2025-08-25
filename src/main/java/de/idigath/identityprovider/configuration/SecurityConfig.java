package de.idigath.identityprovider.configuration;

import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jose.jwk.source.ImmutableJWKSet;
import com.nimbusds.jose.jwk.source.JWKSource;
import com.nimbusds.jose.proc.SecurityContext;
import de.idigath.identityprovider.security.ProviderPasswordEncoder;
import java.io.FileReader;
import java.io.IOException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.UUID;
import org.bouncycastle.util.io.pem.PemReader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.server.authorization.config.annotation.web.configurers.OAuth2AuthorizationServerConfigurer;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Configuration class for Spring Security and OAuth2 Authorization Server. Defines security filter
 * chains, password encoding, and JWT key management.
 *
 * <p>This class configures: - Authorization server endpoints and security rules - Default security
 * rules for all other endpoints - Password encoding strategy - JWT key generation and management
 *
 * @see org.springframework.context.annotation.Configuration
 */
@Configuration
public class SecurityConfig {

  private static final String RSA = "RSA";
  private static final String PRIVATE_KEY_FILE = "private.pem";
  private static final String PUBLIC_KEY_FILE = "public.pem";

  /**
   * Configures the main security filter chain for the OAuth2 Authorization Server. This chain has
   * the highest priority and handles all standard OAuth2 endpoints.
   *
   * @param http The HttpSecurity to configure.
   * @return The configured SecurityFilterChain.
   * @throws Exception If an error occurs during configuration.
   */
  @Bean
  @Order(1)
  public SecurityFilterChain authorizationServerSecurityFilterChain(HttpSecurity http)
      throws Exception {
    OAuth2AuthorizationServerConfigurer authorizationServerConfigurer =
        new OAuth2AuthorizationServerConfigurer();
    http.securityMatcher(authorizationServerConfigurer.getEndpointsMatcher());

    http.with(authorizationServerConfigurer, Customizer.withDefaults());
    return http.build();
  }

  /**
   * Configures the default security filter chain for all other requests. This chain has a lower
   * priority and handles application-specific endpoints, Swagger UI, etc. It also explicitly blocks
   * unused OAuth2 endpoints that are not needed for the M2M flow.
   *
   * @param http The HttpSecurity to configure.
   * @return The configured SecurityFilterChain.
   * @throws Exception If an error occurs during configuration.
   */
  @Bean
  @Order(2)
  public SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) throws Exception {
    http.authorizeHttpRequests(
        authorize ->
            authorize
                // Block unused OAuth2 endpoints explicitly
                .requestMatchers(
                    DeniedEndpoint.AUTHORIZE.toString(),
                    DeniedEndpoint.PAR.toString(),
                    DeniedEndpoint.DEVICE_AUTHORIZATION.toString(),
                    DeniedEndpoint.DEVICE_VERIFICATION.toString(),
                    DeniedEndpoint.INTROSPECT.toString(),
                    DeniedEndpoint.REVOKE.toString(),
                    DeniedEndpoint.USERINFO.toString(),
                    DeniedEndpoint.LOGOUT.toString(),
                    DeniedEndpoint.REGISTER.toString())
                .denyAll()
                // Allow public access to Swagger UI
                .requestMatchers(
                    PermittedEndpoint.API_DOCS.toString(),
                    PermittedEndpoint.SWAGGER.toString(),
                    PermittedEndpoint.SWAGGER_HTML.toString())
                .permitAll()
                // All other requests must be authenticated
                .anyRequest()
                .authenticated());
    return http.build();
  }

  /**
   * Provides a custom PasswordEncoder bean for the application.
   *
   * @return PasswordEncoder instance
   */
  @Bean
  public PasswordEncoder passwordEncoder() {
    return new ProviderPasswordEncoder();
  }

  /**
   * Provides a JWKSource bean for JWT (JSON Web Token) encoding and decoding. The method uses RSA
   * keys to create a JWKSet for JWT operations.
   *
   * @return JWKSource&lt;SecurityContext&gt; instance for JWT operations.
   */
  @Bean
  public JWKSource<SecurityContext> jwkSource() {
    RSAPublicKey publicKey = (RSAPublicKey) getPublicKey();
    RSAPrivateKey privateKey = (RSAPrivateKey) getPrivateKey();
    RSAKey rsaKey =
        new RSAKey.Builder(publicKey)
            .privateKey(privateKey)
            .keyID(UUID.randomUUID().toString())
            .build();
    JWKSet jwkSet = new JWKSet(rsaKey);
    return new ImmutableJWKSet<>(jwkSet);
  }

  private PrivateKey getPrivateKey() {
    try (FileReader keyReader = new FileReader(PRIVATE_KEY_FILE);
        PemReader pemReader = new PemReader(keyReader)) {
      PKCS8EncodedKeySpec privateKeySpec =
          new PKCS8EncodedKeySpec(pemReader.readPemObject().getContent());
      return KeyFactory.getInstance(RSA).generatePrivate(privateKeySpec);
    } catch (IOException | InvalidKeySpecException | NoSuchAlgorithmException e) {
      throw new IllegalStateException("Failed to read private key: " + PRIVATE_KEY_FILE, e);
    }
  }

  private PublicKey getPublicKey() {
    try (FileReader keyReader = new FileReader(PUBLIC_KEY_FILE);
        PemReader pemReader = new PemReader(keyReader)) {
      X509EncodedKeySpec publicKeySpec =
          new X509EncodedKeySpec(pemReader.readPemObject().getContent());
      return KeyFactory.getInstance(RSA).generatePublic(publicKeySpec);
    } catch (IOException | InvalidKeySpecException | NoSuchAlgorithmException e) {
      throw new IllegalStateException("Failed to read public key: " + PUBLIC_KEY_FILE, e);
    }
  }
}
