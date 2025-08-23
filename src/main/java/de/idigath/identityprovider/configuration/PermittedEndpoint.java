package de.idigath.identityprovider.configuration;

/**
 * This Enum collects all string representations for denied endpoints from authorization server.
 * Because this service is just used for M2M communication.
 */
public enum PermittedEndpoint {
  // OpenApi
  API_DOCS("/v3/api-docs/**"),
  SWAGGER("/swagger-ui/**"),
  SWAGGER_HTML("/swagger-ui.html"),

  WELL_KNOWN("/.well-known/oauth-authorization-server"),
  JWKS("/oauth2/jwks"),
  TOKEN("/oauth2/token");

  private String stringValue;

  private PermittedEndpoint(String stringValue) {
    this.stringValue = stringValue;
  }

  @Override
  public String toString() {
    return stringValue;
  }
}
