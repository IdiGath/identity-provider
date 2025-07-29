package de.idigath.identityprovider.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Custom Password encoder that uses additionally pepper-value to encrypt the password. The useage
 * of this encoder is defined in the SecurtiyCongig-Class. Pepper-Variable for the local development
 * should be stored into the .env-file in the root folder.
 *
 * @see SecurityConfig
 */
public class ProviderPasswordEncoder implements PasswordEncoder {

  PasswordEncoder bcrypt = new BCryptPasswordEncoder();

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
