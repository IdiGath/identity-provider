package de.idigath.identityprovider.service;

import de.idigath.identityprovider.database.entity.ClientEntity;
import de.idigath.identityprovider.database.repository.ClientRepository;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class ClientAuthenticationProvider implements AuthenticationProvider {

  private final ClientRepository clientRepository;
  private final PasswordEncoder passwordEncoder;

  @Autowired
  public ClientAuthenticationProvider(
      ClientRepository clientRepository, PasswordEncoder passwordEncoder) {
    this.clientRepository = clientRepository;
    this.passwordEncoder = passwordEncoder;
  }

  @Override
  public Authentication authenticate(Authentication authentication) throws AuthenticationException {
    String authName = authentication.getName();
    String authtSecret = authentication.getCredentials().toString();

    Optional<ClientEntity> clientOpt = clientRepository.findByClientname(authName);

    if (clientOpt.isEmpty()) {
      throw new BadCredentialsException("Invalid Client Credentials");
    }

    ClientEntity client = clientOpt.get();

    passwordEncoder.matches(authtSecret, client.getPassword());

    return new UsernamePasswordAuthenticationToken(clientOpt, client);
  }

  @Override
  public boolean supports(Class<?> authentication) {
    return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
  }
}
