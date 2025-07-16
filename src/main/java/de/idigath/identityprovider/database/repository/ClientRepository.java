package de.idigath.identityprovider.database.repository;

import de.idigath.identityprovider.database.entity.ClientEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<ClientEntity, Integer> {

  Optional<ClientEntity> findByClientname(String clientname);
}
