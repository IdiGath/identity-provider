package de.idigath.identityprovider.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * ============================================================================= EN: Custom password
 * encoder that enhances security by using an additional pepper value alongside the user-provided
 * password during the encoding process. This approach provides an extra layer of protection against
 * common attacks like rainbow tables.
 *
 * <p>The pepper value should be securely stored in the environment configuration (e.g., in the
 * <code>.env</code> file for local development) and must not be hardcoded or exposed in version
 * control. The encoder is configured and integrated via the {@link SecurityConfig} class.
 *
 * <p><strong>Security Note:</strong> Ensure the pepper value is kept confidential and rotated
 * periodically to maintain security best practices.
 * ============================================================================= DE:
 * Benutzerdefinierter Passwort-Encoder, der die Sicherheit durch die Verwendung eines zusätzlichen
 * Pepper-Werts neben dem vom Benutzer bereitgestellten Passwort während des Kodierungsprozesses
 * erhöht. Dieser Ansatz bietet eine zusätzliche Schutzschicht gegen gängige Angriffe wie
 * Rainbow-Tables.
 *
 * <p>Der Pepper-Wert sollte sicher in der Umgebungskonfiguration gespeichert werden (z. B. in der
 * <code>.env</code>-Datei für die lokale Entwicklung) und darf nicht hartcodiert oder in der
 * Versionskontrolle hinterlegt werden. Der Encoder wird über die Klasse {@link SecurityConfig}
 * konfiguriert und integriert.
 *
 * <p><strong>Sicherheitshinweis:</strong> Stellen Sie sicher, dass der Pepper-Wert vertraulich
 * bleibt und regelmäßig rotiert wird, um die Sicherheitsstandards einzuhalten.
 * ============================================================================= RU:
 * Пользовательский шифратор паролей, который повышает безопасность за счёт использования
 * дополнительного значения "pepper" вместе с паролем пользователя во время шифрования. Такой подход
 * обеспечивает дополнительный уровень защиты от распространённых атак, например, с использованием
 * радужных таблиц.
 *
 * <p>Значение "pepper" должно безопасно храниться в конфигурации окружения (например, в файле
 * <code>.env</code> для локальной разработки) и не должно быть жёстко прописано или попадать в
 * систему контроля версий. Шифратор настраивается и интегрируется через класс {@link
 * SecurityConfig}.
 *
 * <p><strong>Примечание по безопасности:</strong> Убедитесь, что значение "pepper" остаётся
 * конфиденциальным и периодически обновляется для соблюдения лучших практик безопасности.
 * =============================================================================
 *
 * @see SecurityConfig
 */
public class ProviderPasswordEncoder implements PasswordEncoder {

  PasswordEncoder bcrypt = new BCryptPasswordEncoder();

  @Value("${PEPPER}")
  private String pepper;

  @Override
  public String encode(CharSequence rawPassword) {
    return bcrypt.encode(rawPassword.toString() + pepper);
  }

  @Override
  public boolean matches(CharSequence rawPassword, String encodedPassword) {

    return bcrypt.matches(rawPassword + pepper, encodedPassword);
  }
}
