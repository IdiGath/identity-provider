package de.idigath.identityprovider.database.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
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
 * EN: Represents a scope (permission) that can be assigned to a client in the system.
 * This entity is mapped to the {@code scopes} database table and participates in
 * a many-to-many relationship with {@link ClientEntity}. The relationship is
 * managed by the {@code ClientEntity} side, making this the inverse (non-owning) side.
 *
 * The scope defines a specific permission or access level that can be granted to clients.
 * It ensures granular control over client capabilities within the system.
 * =============================================================================
 * DE: Stellt einen Scope (Berechtigung) dar, der einem Client im System zugewiesen
 * werden kann. Diese Entität wird auf die {@code scopes}-Datenbanktabelle
 * abgebildet und nimmt an einer Many-to-Many-Beziehung mit {@link ClientEntity} teil.
 * Die Beziehung wird von der {@code ClientEntity}-Seite verwaltet, wodurch dies
 * die inverse (nicht besitzende) Seite ist.
 *
 * Der Scope definiert eine spezifische Berechtigung oder Zugriffsebene, die Clients
 * gewährt werden kann. Er ermöglicht eine feingranulare Steuerung der Client-Fähigkeiten
 * innerhalb des Systems.
 * =============================================================================
 * RU: Представляет область доступа (разрешение), которая может быть назначена клиенту
 * в системе. Эта сущность сопоставлена с таблицей {@code scopes} в базе данных
 * и участвует в связи "многие ко многим" с {@link ClientEntity}. Связь управляется
 * со стороны {@code ClientEntity}, что делает эту сторону обратной (не владеющей).
 *
 * Область доступа определяет конкретное разрешение или уровень доступа, который
 * может быть предоставлен клиентам. Обеспечивает гибкий контроль за возможностями
 * клиентов в системе.
 * =============================================================================
 * </pre>
 *
 * @see ClientEntity
 * @see jakarta.persistence.Entity
 */
@Entity
@Data
@NoArgsConstructor
@Table(name = "scopes", schema = "public")
public class ScopeEntity {

  // id SERIAL PRIMARY KEY
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  // scopename VARCHAR(50) NOT NULL UNIQUE
  @NotBlank
  @Column(length = 50, nullable = false, unique = true)
  private String scopename;

  @ManyToMany(mappedBy = "scopes", fetch = FetchType.LAZY)
  @ToString.Exclude
  @EqualsAndHashCode.Exclude
  private Set<ClientEntity> clients = new HashSet<>();
}