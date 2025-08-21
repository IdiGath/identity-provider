package de.idigath.identityprovider.database.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 *
 *
 * <pre>
 * =============================================================================
 * EN: Represents a client entity, primarily used for authentication and authorization
 * within the system. This entity is mapped to the {@code clients} database table
 * and maintains a many-to-many relationship with {@link ScopeEntity} via the
 * {@code client_scopes} join table.
 * =============================================================================
 * DE: Stellt eine Client-Entität dar, die hauptsächlich für Authentifizierung und
 * Autorisierung im System verwendet wird. Diese Entität wird auf die
 * {@code clients}-Datenbanktabelle abgebildet und verwaltet eine Many-to-Many-
 * Beziehung zu {@link ScopeEntity} über die Verbindungstabelle
 * {@code client_scopes}.
 * =============================================================================
 * RU: Представляет сущность клиента, используемую в первую очередь для аутентификации
 * и авторизации в системе. Эта сущность сопоставлена с таблицей {@code clients}
 * в базе данных и поддерживает связь "многие ко многим" с {@link ScopeEntity}
 * через промежуточную таблицу {@code client_scopes}.
 * =============================================================================
 * </pre>
 *
 * @see ScopeEntity
 * @see jakarta.persistence.Entity
 */
@Entity
@Data
@NoArgsConstructor
@Table(name = "clients", schema = "public")
public class ClientEntity {

  // id SERIAL PRIMARY KEY
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  // clientname VARCHAR(50) NOT NULL UNIQUE
  @NotBlank
  @Column(length = 50, nullable = false, unique = true)
  @Size(min = 3, max = 50)
  private String clientname;

  // email VARCHAR(100) NOT NULL UNIQUE
  @NotBlank
  @Column(length = 100, nullable = false, unique = true)
  @Size(min = 3, max = 1000)
  private String email;

  // password_hash TEXT NOT NULL
  @NotBlank
  @Column(nullable = false, name = "password_hash", columnDefinition = "TEXT")
  private String password;

  // last_pwd_update TIMESTAMP
  @Column(name = "last_pwd_update")
  private LocalDateTime lastPwdUpdate;

  // FetchType.LAZY is used for performance, ensuring that associated scopes are only loaded from
  // the database when explicitly accessed.
  @ManyToMany(fetch = FetchType.LAZY)
  @JoinTable(
      name = "client_scopes",
      schema = "public",
      joinColumns = @JoinColumn(name = "client_id"),
      inverseJoinColumns = @JoinColumn(name = "scope_id"))
  @ToString.Exclude
  @EqualsAndHashCode.Exclude
  private Set<ScopeEntity> scopes = new HashSet<>();
}
