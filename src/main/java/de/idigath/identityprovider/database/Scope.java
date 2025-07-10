package de.idigath.identityprovider.database;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

@Entity
@Data
@NoArgsConstructor
@Table(name = "scopes")
public class Scope {

  // id SERIAL PRIMARY KEY
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private int id;

  // scopename VARCHAR(50) NOT NULL UNIQUE
  @NotBlank
  @Column(nullable = false, unique = true)
  private String scopename;
}
