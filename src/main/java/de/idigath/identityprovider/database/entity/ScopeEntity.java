package de.idigath.identityprovider.database.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import java.util.HashSet;
import java.util.Set;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.data.annotation.Id;

/**
 * Represents a scope (permission) that can be assigned to a user.
 *
 * <p>This entity maps to the {@code scopes} table and participates in a many-to-many relationship
 * with the {@link UserEntity} entity. The relationship is owned by the {@code User} side, making
 * this the inverse (non-owning) side.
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
  private Set<UserEntity> users = new HashSet<>();
}
