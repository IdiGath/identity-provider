package de.idigath.identityprovider.database;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

/** Entity-Klasse der User-Tabelle, welche vor allem der Authentifizierung des Benutzers dient. */
@Entity
@Data
@NoArgsConstructor
@Table(name = "users")
public class User {

  // id SERIAL PRIMARY KEY
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  // username VARCHAR(50) NOT NULL UNIQUE
  @NotBlank
  @Column(nullable = false, unique = true)
  @Size(min = 3, max = 50)
  private String username;

  // email VARCHAR(100) NOT NULL UNIQUE
  @NotBlank
  @Column(nullable = false, unique = true)
  @Size(min = 3, max = 1000)
  private String email;

  // password_hash TEXT NOT NULL
  @NotBlank
  @Column(nullable = false, name = "password_hash")
  private String password;

  // last_pwd_update TIMESTAMP
  @Column(name = "last_pwd_update")
  private LocalDateTime lastPwdUpdate;
}
