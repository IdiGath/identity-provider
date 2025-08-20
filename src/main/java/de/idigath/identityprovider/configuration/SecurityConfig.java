package de.idigath.identityprovider.configuration;

import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jose.jwk.source.ImmutableJWKSet;
import com.nimbusds.jose.jwk.source.JWKSource;
import com.nimbusds.jose.proc.SecurityContext;
import de.idigath.identityprovider.security.KeyGenerator;
import de.idigath.identityprovider.security.ProviderPasswordEncoder;
import java.security.KeyPair;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.util.UUID;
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
   * JWTDecoder and JWTEncoder will be automaticly created from Springю
   *
   * @return
   */
  @Bean
  public JWKSource<SecurityContext> jwkSource() {
    KeyPair keyPair = KeyGenerator.generateRsaKey();
    RSAPublicKey publicKey = (RSAPublicKey) keyPair.getPublic();
    RSAPrivateKey privateKey = (RSAPrivateKey) keyPair.getPrivate();
    RSAKey rsaKey =
        new RSAKey.Builder(publicKey)
            .privateKey(privateKey)
            .keyID(UUID.randomUUID().toString())
            .build();
    JWKSet jwkSet = new JWKSet(rsaKey);
    return new ImmutableJWKSet<>(jwkSet);
  }
}
