package de.idigath.identityprovider.configuration;

import io.github.cdimascio.dotenv.Dotenv;
import io.github.cdimascio.dotenv.DotenvEntry;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.env.EnvironmentPostProcessor;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.MapPropertySource;

/**
 *
 *
 * <pre>
 * =============================================================================
 * EN: Post-processor to integrate environment variables from the .env file
 * into the Spring Boot configuration. Used to substitute values from .env
 * into placeholders in application.yml.
 *
 * The .env file is ignored by Git and contains sensitive information (e.g.,
 * passwords, API keys) that should not be committed to the repository. This
 * post-processor loads variables from .env and adds them to the Spring
 * environment as a {@link MapPropertySource}.
 *
 * Registration of the post-processor is done via the spring.factories file.
 * =============================================================================
 * DE: Post-Prozessor zur Integration von Umgebungsvariablen aus der .env-Datei
 * in die Spring Boot-Konfiguration. Wird verwendet, um Werte aus .env in
 * Platzhalter in der application.yml einzufügen.
 *
 * Die .env-Datei wird von Git ignoriert und enthält vertrauliche Informationen
 * (z. B. Passwörter, API-Schlüssel), die nicht ins Repository gehören.
 * Dieser Post-Prozessor lädt die Variablen aus .env und fügt sie als
 * {@link MapPropertySource} zur Spring-Umgebung hinzu.
 *
 * Die Registrierung des Post-Prozessors erfolgt über die Datei spring.factories.
 * =============================================================================
 * RU: Post-processor для интеграции переменных окружения из файла .env
 * в конфигурацию Spring Boot. Используется для подстановки значений из .env
 * в плейсхолдеры файла application.yml.
 *
 * Файл .env игнорируется Git и содержит конфиденциальную информацию (например,
 * пароли, API-ключи), которая не должна попадать в репозиторий. Этот
 * пост-процессор загружает переменные из .env и добавляет их в окружение Spring
 * в виде {@link MapPropertySource}.
 *
 * Регистрация пост-процессора осуществляется через файл spring.factories.
 * =============================================================================
 * </pre>
 *
 * @see org.springframework.boot.env.EnvironmentPostProcessor
 * @see io.github.cdimascio.dotenv.Dotenv
 */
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