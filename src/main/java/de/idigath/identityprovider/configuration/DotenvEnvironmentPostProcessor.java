package de.idigath.identityprovider.configuration;

import io.github.cdimascio.dotenv.Dotenv;
import io.github.cdimascio.dotenv.DotenvEntry;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.env.EnvironmentPostProcessor;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.MapPropertySource;

public class DotenvEnvironmentPostProcessor implements EnvironmentPostProcessor {

  @Override
  public void postProcessEnvironment(
      ConfigurableEnvironment environment, SpringApplication application) {
    Map<String, Object> env =
        Dotenv.load().entries().stream()
            .collect(Collectors.toMap(DotenvEntry::getKey, DotenvEntry::getValue));
    environment.getPropertySources().addLast(new MapPropertySource("dotenvProperties", env));
  }
}