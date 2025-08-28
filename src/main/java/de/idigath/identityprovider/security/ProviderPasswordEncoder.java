package de.idigath.identityprovider.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Custom password encoder that enhances security by using an additional pepper value alongside the
 * user-provided password during the encoding process. This approach provides an extra layer of
 * protection against common attacks like rainbow tables.
 *
 * <p>The pepper value should be securely stored in the environment configuration (e.g., in the
 * <code>.env</code> file for local development) and must not be hardcoded or exposed in version
 * control. The encoder is configured and integrated via the {@link SecurityConfig} class.
 *
 * <p><strong>Security Note:</strong> Ensure the pepper value is kept confidential and rotated
 * periodically to maintain security best practices.
 *
 * @see SecurityConfig
 */
public class ProviderPasswordEncoder implements PasswordEncoder {

  private PasswordEncoder bcrypt = new BCryptPasswordEncoder();

  @Value("${PEPPER}")
  private String pepper;

  @Override
  public String encode(CharSequence rawPassword) {
    return bcrypt.encode(rawPassword.toString() + pepper);
  }

  @Override
  public boolean matches(CharSequence rawPassword, String encodedPassword) {

    return bcrypt.matches(rawPassword + pepper, encodedPassword);
  }
}
