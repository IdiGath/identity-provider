package de.idigath.identityprovider.service;

import org.springframework.stereotype.Service;

@Service
public class PasswordManager {

  public String encode(String input) {
    return input;
  }

  public String decode(String input) {
    return input;
  }

  // TODO: How to user SALT
  // TODO: Hotw to user PEPPER
  // TODO: Check PWD

}
