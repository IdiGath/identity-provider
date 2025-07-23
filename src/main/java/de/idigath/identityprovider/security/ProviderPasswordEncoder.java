package de.idigath.identityprovider.security;

import org.springframework.security.crypto.password.PasswordEncoder;

public class ProviderPasswordEncoder implements PasswordEncoder {

  // TODO: Which one Password-Encoder should i use?

  @Override
  public String encode(CharSequence rawPassword) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'encode'");
  }

  @Override
  public boolean matches(CharSequence rawPassword, String encodedPassword) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'matches'");
  }
}
