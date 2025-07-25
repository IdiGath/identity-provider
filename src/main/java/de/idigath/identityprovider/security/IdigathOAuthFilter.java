package de.idigath.identityprovider.security;

import de.idigath.identityprovider.database.entity.ClientEntity;
import de.idigath.identityprovider.database.repository.ClientRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Objects;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.lang.NonNull;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.OAuth2ErrorCodes;
import org.springframework.web.filter.OncePerRequestFilter;

public class IdigathOAuthFilter extends OncePerRequestFilter {

  public static final String OAUTH_URL = "/oauth2/token";
  public static final String BASIC_PREFIX = "Basic ";
  private static final String CLIENT_CREDENTIALS_GRANT = "client_credentials";

  private final ClientRepository clientRepository;
  private final PasswordEncoder passwordEncoder;

  @Autowired
  public IdigathOAuthFilter(ClientRepository clientRepository, PasswordEncoder passwordEncoder) {
    this.clientRepository = clientRepository;
    this.passwordEncoder = passwordEncoder;
  }

  @Override
  protected void doFilterInternal(
      @NonNull HttpServletRequest request,
      @NonNull HttpServletResponse response,
      @NonNull FilterChain filterChain)
      throws ServletException, IOException {

    if (!isOAuthRequest(request)) {
      filterChain.doFilter(request, response);
      return;
    }

    try {

      if (!CLIENT_CREDENTIALS_GRANT.equals(request.getParameter("grant_type"))) {
        throw new OAuth2AuthenticationException(OAuth2ErrorCodes.UNSUPPORTED_GRANT_TYPE);
      }

      String[] credentials = extractClientCredentials(request);
      Optional<ClientEntity> clientOpt = clientRepository.findByClientname(credentials[0]);
      if (clientOpt.isEmpty()) {
        throw new OAuth2AuthenticationException(OAuth2ErrorCodes.INVALID_CLIENT);
      }
      ClientEntity client = clientOpt.get();
      if (!passwordEncoder.matches(credentials[1], client.getPassword())) {
        throw new OAuth2AuthenticationException(OAuth2ErrorCodes.INVALID_CLIENT);
      }
      filterChain.doFilter(request, response);
    } catch (OAuth2AuthenticationException e) {
      SecurityContextHolder.clearContext();
      response.sendError(HttpStatus.UNAUTHORIZED.value(), e.getMessage());
    }
  }

  private boolean isOAuthRequest(HttpServletRequest request) {

    return OAUTH_URL.equals(request.getRequestURI())
        && HttpMethod.POST.name().equals(request.getMethod());
  }

  private String[] extractClientCredentials(HttpServletRequest request) {
    String header = request.getHeader(HttpHeaders.AUTHORIZATION);

    if (Objects.isNull(header) || !header.startsWith(BASIC_PREFIX)) {
      throw new OAuth2AuthenticationException(OAuth2ErrorCodes.INVALID_CLIENT);
    }

    String cuttedHeader = header.substring(BASIC_PREFIX.length());
    String decoded = new String(Base64.getDecoder().decode(cuttedHeader), StandardCharsets.UTF_8);

    return decoded.split(":", 2);
  }
}
