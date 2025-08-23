package de.idigath.identityprovider.configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Configuration for OpenAPI documentation (Swagger UI). */
@Configuration
public class OpenApiConfig {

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
                    "basicAuth",
                    new SecurityScheme().type(SecurityScheme.Type.HTTP).scheme("basic")));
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
              "/oauth2/token",
              new io.swagger.v3.oas.models.PathItem()
                  .post(
                      new io.swagger.v3.oas.models.Operation()
                          .summary("Token Endpoint")
                          .tags(java.util.List.of(OAUTH_TAG))
                          .security(
                              java.util.List.of(new SecurityRequirement().addList("basicAuth")))
                          .requestBody(
                              new io.swagger.v3.oas.models.parameters.RequestBody()
                                  .content(
                                      new io.swagger.v3.oas.models.media.Content()
                                          .addMediaType(
                                              "application/x-www-form-urlencoded",
                                              new io.swagger.v3.oas.models.media.MediaType()
                                                  .schema(
                                                      new io.swagger.v3.oas.models.media.Schema<>()
                                                          .type("object")
                                                          .addProperty(
                                                              "grant_type",
                                                              new io.swagger.v3.oas.models.media
                                                                      .Schema<>()
                                                                  .type("string")
                                                                  .example("client_credentials"))
                                                          .addProperty(
                                                              "scope",
                                                              new io.swagger.v3.oas.models.media
                                                                      .Schema<>()
                                                                  .type("string")
                                                                  .example("grants"))))))
                          .responses(
                              new io.swagger.v3.oas.models.responses.ApiResponses()
                                  .addApiResponse(
                                      "200",
                                      new io.swagger.v3.oas.models.responses.ApiResponse()
                                          .description("OK")))));

      // JWKS Endpoint
      openApi
          .getPaths()
          .addPathItem(
              "/oauth2/jwks",
              new io.swagger.v3.oas.models.PathItem()
                  .get(
                      new io.swagger.v3.oas.models.Operation()
                          .summary("JWK Set Endpoint")
                          .tags(java.util.List.of(OAUTH_TAG))
                          .responses(
                              new io.swagger.v3.oas.models.responses.ApiResponses()
                                  .addApiResponse(
                                      "200",
                                      new io.swagger.v3.oas.models.responses.ApiResponse()
                                          .description("OK")))));

      // Well-Known Endpoint
      openApi
          .getPaths()
          .addPathItem(
              "/.well-known/oauth-authorization-server",
              new io.swagger.v3.oas.models.PathItem()
                  .get(
                      new io.swagger.v3.oas.models.Operation()
                          .summary("OIDC Provider Configuration")
                          .tags(java.util.List.of(OAUTH_TAG))
                          .responses(
                              new io.swagger.v3.oas.models.responses.ApiResponses()
                                  .addApiResponse(
                                      "200",
                                      new io.swagger.v3.oas.models.responses.ApiResponse()
                                          .description("OK")))));
    };
  }
}
