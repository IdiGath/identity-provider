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
 *
 *
 * <pre>
 * =============================================================================
 * EN: Configuration class for Spring Security and OAuth2 Authorization Server.
 * Defines security filter chains, password encoding, and JWT key management.
 *
 * This class configures:
 * - Authorization server endpoints and security rules
 * - Default security rules for all other endpoints
 * - Password encoding strategy
 * - JWT key generation and management
 * =============================================================================
 * DE: Konfigurationsklasse für Spring Security und OAuth2-Autorisierungsserver.
 * Definiert Sicherheitsfilterketten, Passwortkodierung und JWT-Schlüsselverwaltung.
 *
 * Diese Klasse konfiguriert:
 * - Endpunkte und Sicherheitsregeln des Autorisierungsservers
 * - Standard-Sicherheitsregeln für alle anderen Endpunkte
 * - Passwortkodierungsstrategie
 * - JWT-Schlüsselgenerierung und -verwaltung
 * =============================================================================
 * RU: Класс конфигурации для Spring Security и OAuth2 Authorization Server.
 * Определяет цепочки фильтров безопасности, кодирование паролей и управление ключами JWT.
 *
 * Этот класс настраивает:
 * - Эндпоинты сервера авторизации и правила безопасности
 * - Правила безопасности по умолчанию для всех остальных эндпоинтов
 * - Стратегию кодирования паролей
 * - Генерацию и управление ключами JWT
 * =============================================================================
 * </pre>
 *
 * @see org.springframework.context.annotation.Configuration
 * @see org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
 */
@Configuration
public class SecurityConfig {

  private static final String RSA = "RSA";
  private static final String PRIVATE_KEY_FILE = "private.pem";
  private static final String PUBLIC_KEY_FILE = "public.pem";

  /**
   * <pre>
   * =============================================================================
   * EN: Configures security filter chain for OAuth2 authorization server endpoints.
   * This chain is applied first (highest priority) to handle authorization server URIs.
   *
   * @param http Incoming HttpSecurity configuration
   * @return Configured SecurityFilterChain for authorization server
   * @throws Exception if configuration fails
   * =============================================================================
   * DE: Konfiguriert die Sicherheitsfilterkette für OAuth2-Autorisierungsserver-Endpunkte.
   * Diese Kette wird zuerst angewendet (höchste Priorität), um URIs des Autorisierungsservers zu verarbeiten.
   *
   * @param http Eingehende HttpSecurity-Konfiguration
   * @return Konfigurierte SecurityFilterChain für den Autorisierungsserver
   * @throws Exception bei Konfigurationsfehlern
   * =============================================================================
   * RU: Настраивает цепочку фильтров безопасности для эндпоинтов OAuth2 Authorization Server.
   * Эта цепочка применяется первой (максимальный приоритет) для обработки URI сервера авторизации.
   *
   * @param http Входящая конфигурация HttpSecurity
   * @return Настроенная SecurityFilterChain для сервера авторизации
   * @throws Exception в случае ошибки конфигурации
   * =============================================================================
   * </pre>
   */
  @Bean
  @Order(1)
  public SecurityFilterChain authorizationServerSecurityFilterChain(HttpSecurity http)
      throws Exception {
    OAuth2AuthorizationServerConfigurer configurer =
        OAuth2AuthorizationServerConfigurer.authorizationServer();
    http.securityMatcher(configurer.getEndpointsMatcher());
    http.with(configurer, Customizer.withDefaults());
    return http.build();
  }

  /**
   * <pre>
   * =============================================================================
   * EN: Configures default security filter chain for all other endpoints.
   *
   * @param http Incoming HttpSecurity configuration
   * @return Configured SecurityFilterChain for default security
   * @throws Exception if configuration fails
   * =============================================================================
   * DE: Konfiguriert die Standard-Sicherheitsfilterkette für alle anderen Endpunkte.
   *
   * @param http Eingehende HttpSecurity-Konfiguration
   * @return Konfigurierte SecurityFilterChain für die Standard-Sicherheit
   * @throws Exception bei Konfigurationsfehlern
   * =============================================================================
   * RU: Настраивает цепочку фильтров безопасности по умолчанию для всех остальных эндпоинтов.
   *
   * @param http Входящая конфигурация HttpSecurity
   * @return Настроенная SecurityFilterChain для безопасности по умолчанию
   * @throws Exception в случае ошибки конфигурации
   * =============================================================================
   * </pre>
   */
  @Bean
  @Order(2)
  public SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) throws Exception {
    http.authorizeHttpRequests(authorize -> authorize.anyRequest().denyAll());
    return http.build();
  }

  /**
   * <pre>
   * =============================================================================
   * EN: Provides a custom PasswordEncoder bean for the application.
   *
   * @return PasswordEncoder instance
   * =============================================================================
   * DE: Stellt einen benutzerdefinierten PasswordEncoder-Bean für die Anwendung bereit.
   *
   * @return PasswordEncoder-Instanz
   * =============================================================================
   * RU: Предоставляет кастомный PasswordEncoder для приложения.
   *
   * @return Экземпляр PasswordEncoder
   * =============================================================================
   * </pre>
   */
  @Bean
  public PasswordEncoder passwordEncoder() {
    return new ProviderPasswordEncoder();
  }

  /**
   * <pre>
   * =============================================================================
   * EN: Provides a JWKSource bean for JWT (JSON Web Token) encoding and decoding.
   *     The JWTEncoder and JWTDecoder beans are automatically created by Spring
   *     based on this JWKSource. The method uses RSA keys (public and private)
   *     to create a JWKSet for JWT operations.
   *
   *     The RSA key pair is generated with a random UUID as the key ID.
   *
   * @return JWKSource&lt;SecurityContext&gt; instance for JWT operations
   * =============================================================================
   * DE: Stellt einen JWKSource-Bean für die Kodierung und Dekodierung von JWT
   *     (JSON Web Token) bereit. Die JWTEncoder- und JWTDecoder-Beans werden
   *     automatisch von Spring basierend auf diesem JWKSource erstellt.
   *     Die Methode verwendet RSA-Schlüssel (öffentlich und privat), um ein JWKSet
   *     für JWT-Operationen zu erstellen.
   *
   *     Das RSA-Schlüsselpaar wird mit einer zufälligen UUID als Schlüssel-ID generiert.
   *
   * @return JWKSource&lt;SecurityContext&gt;-Instanz für JWT-Operationen
   * =============================================================================
   * RU: Предоставляет JWKSource для кодирования и декодирования JWT (JSON Web Token).
   *     Бины JWTEncoder и JWTDecoder автоматически создаются Spring на основе
   *     этого JWKSource. Метод использует пару RSA-ключей (публичный и приватный)
   *     для создания JWKSet, необходимого для операций с JWT.
   *
   *     Пара ключей RSA генерируется с случайным UUID в качестве идентификатора ключа.
   *
   * @return Экземпляр JWKSource&lt;SecurityContext&gt; для операций с JWT
   * =============================================================================
   * </pre>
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
      throw new IllegalStateException(e);
    }
  }

  private PublicKey getPublicKey() {
    try (FileReader keyReader = new FileReader(PUBLIC_KEY_FILE);
        PemReader pemReader = new PemReader(keyReader)) {
      X509EncodedKeySpec publicKeySpec =
          new X509EncodedKeySpec(pemReader.readPemObject().getContent());
      return KeyFactory.getInstance(RSA).generatePublic(publicKeySpec);
    } catch (IOException | InvalidKeySpecException | NoSuchAlgorithmException e) {
      throw new IllegalStateException(e);
    }
  }
}
