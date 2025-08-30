package de.idigath.identityprovider.database.repository;

import de.idigath.identityprovider.database.entity.ClientEntity;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.NotImplementedException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.Nullable;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.core.ClientAuthenticationMethod;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;
import org.springframework.stereotype.Repository;

/**
 * Central class that implements OAuth 2.0 logic. Http-Filter from the Configuration class redirects
 * authorization service calls into this class. At the currect stage it should not be possible
 * create new clients with this class, to block any updates in the table "clients" and keep it safe
 * from the changes. New clients should be inserted in the Database with the script.
 */
@Repository
@Slf4j
public class JpaRegisteredClientRepository implements RegisteredClientRepository {

  private ClientRepository clientRepository;

  @Autowired
  public JpaRegisteredClientRepository(ClientRepository clientRepository) {
    this.clientRepository = clientRepository;
  }

  @Override
  public void save(RegisteredClient registeredClient) {
    log.debug(
        "Unimplemented method 'save' because registration for technical clients should be done via"
            + " INSERT in DB");
  }

  @Override
  @Nullable
  public RegisteredClient findById(String id) {

    log.debug("Unimplemented method 'findById' the search is only possible with clientId");
    throw new NotImplementedException(
        "Unimplemented method 'findById' the search is only possible with clientId");
  }

  @Override
  @Nullable
  public RegisteredClient findByClientId(String clientId) {
    var result =
        clientRepository
            .findByClientname(clientId)
            .map(this::mapClientEntityToRegisteredClient)
            .orElse(null);
    return result;
  }

  private RegisteredClient mapClientEntityToRegisteredClient(ClientEntity clientEntity) {

    return RegisteredClient.withId(clientEntity.getId().toString())
        .clientId(clientEntity.getClientname())
        .clientSecret(clientEntity.getPassword())
        .clientAuthenticationMethod(ClientAuthenticationMethod.CLIENT_SECRET_BASIC)
        .authorizationGrantType(AuthorizationGrantType.CLIENT_CREDENTIALS)
        .scopes(
            scopes -> clientEntity.getScopes().forEach(scope -> scopes.add(scope.getScopename())))
        .build();
  }
}
