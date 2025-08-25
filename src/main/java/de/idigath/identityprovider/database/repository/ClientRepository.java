package de.idigath.identityprovider.database.repository;

import de.idigath.identityprovider.database.entity.ClientEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 *
 * <pre>
 * JPA repository interface for accessing and managing data in the {@code clients} table.
 * This interface extends {@link JpaRepository} and provides methods for querying
 * {@link ClientEntity} objects, including custom queries with eager loading of related
 * entities (e.g., scopes) via {@link EntityGraph}.
 *
 * The repository supports standard CRUD operations and additional custom queries
 * to retrieve clients by their unique {@code clientname}, ensuring efficient data access
 * and relationship management.
 * </pre>
 *
 * @see ClientEntity
 * @see org.springframework.data.jpa.repository.JpaRepository
 * @see org.springframework.data.jpa.repository.EntityGraph
 */
public interface ClientRepository extends JpaRepository<ClientEntity, Integer> {

  /**
   * Finds a client by its unique {@code clientname} and eagerly loads the associated scopes. Uses
   * {@link EntityGraph} to fetch the client and its scopes in a single query, optimizing
   * performance by avoiding the N+1 problem. This ensures that the scopes are immediately available
   * for further processing without additional database queries.
   *
   * @param clientname the unique name of the client to search for
   * @return an {@link Optional} containing the client with eagerly loaded scopes, or an empty
   *     {@link Optional} if the client is not found
   */
  @EntityGraph(attributePaths = {"scopes"})
  Optional<ClientEntity> findByClientname(String clientname);
}
