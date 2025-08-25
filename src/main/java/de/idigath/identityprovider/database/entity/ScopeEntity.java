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
 * Represents a scope (permission) that can be assigned to a client in the system. This entity is
 * mapped to the {@code scopes} database table and participates in a many-to-many relationship with
 * {@link ClientEntity}. The relationship is managed by the {@code ClientEntity} side, making this
 * the inverse (non-owning) side.
 *
 * <p>The scope defines a specific permission or access level that can be granted to clients. It
 * ensures granular control over client capabilities within the system.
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