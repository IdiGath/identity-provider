package de.idigath.identityprovider.configuration;

/**
 * This Enum collects all string representations for denied endpoints from authorization server.
 * Because this service is just used for M2M communication.
 */
public enum DeniedEndpoint {
  AUTHORIZE("/oauth2/authorize"),
  PAR("/oauth2/par"),
  DEVICE_AUTHORIZATION("/oauth2/device_authorization"),
  DEVICE_VERIFICATION("/oauth2/device_verification"),
  INTROSPECT("/oauth2/introspect"),
  REVOKE("/oauth2/revoke"),
  USERINFO("/userinfo"),
  LOGOUT("/connect/logout"),
  REGISTER("/connect/register");

  private String stringValue;

  private DeniedEndpoint(String stringValue) {
    this.stringValue = stringValue;
  }

  @Override
  public String toString() {
    return stringValue;
  }
}
