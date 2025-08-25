package de.idigath.identityprovider.configuration;

import io.swagger.v3.oas.models.*;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.*;
import io.swagger.v3.oas.models.parameters.RequestBody;
import io.swagger.v3.oas.models.responses.*;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import java.util.List;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;

/** Configuration for OpenAPI documentation (Swagger UI). */
@Configuration
public class OpenApiConfig {

  private static final String BASIC_AUTH_KEY = "basicAuth";
  private static final String BASIC_AUTH_SCHEME = "basic";
  private static final String OBJECT_SCHEME = "object";
  private static final String STRING_SCHEME = "string";
  private static final String FORM_URLENCODED = "application/x-www-form-urlencoded";

  /**
   * Creates the base OpenAPI bean with general information and security schemes.
   *
   * @return The configured OpenAPI object.
   */
  @Bean
  public OpenAPI customOpenAPI() {
    return new OpenAPI()
        .info(new Info().title("Identity Provider API").version("1.0.0"))
        .components(
            new Components()
                .addSecuritySchemes(
                    BASIC_AUTH_KEY,
                    new SecurityScheme().type(SecurityScheme.Type.HTTP).scheme(BASIC_AUTH_SCHEME)));
  }

  /**
   * Customizes the OpenAPI specification to manually add the Spring Authorization Server endpoints.
   *
   * @return The OpenApiCustomizer bean.
   */
  @Bean
  public OpenApiCustomizer springAuthorizationServerOpenApiCustomizer() {
    return openApi -> {
      final String OAUTH_TAG = "OAuth2 Endpoints";

      // Token Endpoint
      openApi
          .getPaths()
          .addPathItem(
              PermittedEndpoint.TOKEN.toString(),
              new PathItem()
                  .post(
                      new Operation()
                          .summary("Token Endpoint")
                          .tags(java.util.List.of(OAUTH_TAG))
                          .security(
                              java.util.List.of(new SecurityRequirement().addList(BASIC_AUTH_KEY)))
                          .requestBody(
                              new RequestBody()
                                  .content(
                                      new Content()
                                          .addMediaType(
                                              FORM_URLENCODED,
                                              new MediaType()
                                                  .schema(
                                                      new Schema<>()
                                                          .type(OBJECT_SCHEME)
                                                          .addProperty(
                                                              "grant_type",
                                                              new Schema<>()
                                                                  .type(STRING_SCHEME)
                                                                  .example("client_credentials"))
                                                          .addProperty(
                                                              "scope",
                                                              new Schema<>()
                                                                  .type(STRING_SCHEME)
                                                                  .example("grants"))))))
                          .responses(
                              new ApiResponses()
                                  .addApiResponse(
                                      String.valueOf(HttpStatus.OK.value()),
                                      new ApiResponse().description("OK"))
                                  .addApiResponse(
                                      String.valueOf(HttpStatus.BAD_REQUEST.value()),
                                      new ApiResponse().description("Wrong client credentials")))));

      // JWKS Endpoint
      openApi
          .getPaths()
          .addPathItem(
              PermittedEndpoint.JWKS.toString(),
              new PathItem()
                  .get(
                      new Operation()
                          .summary("JWK Set Endpoint")
                          .tags(List.of(OAUTH_TAG))
                          .responses(
                              new ApiResponses()
                                  .addApiResponse(
                                      String.valueOf(HttpStatus.OK.value()),
                                      new ApiResponse().description("OK")))));

      // Well-Known Endpoint
      openApi
          .getPaths()
          .addPathItem(
              PermittedEndpoint.WELL_KNOWN.toString(),
              new PathItem()
                  .get(
                      new Operation()
                          .summary("Provider Configuration")
                          .tags(List.of(OAUTH_TAG))
                          .responses(
                              new ApiResponses()
                                  .addApiResponse(
                                      String.valueOf(HttpStatus.OK.value()),
                                      new ApiResponse().description("OK")))));
    };
  }
}
