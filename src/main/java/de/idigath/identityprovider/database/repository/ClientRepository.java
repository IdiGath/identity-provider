package de.idigath.identityprovider.database.repository;

import de.idigath.identityprovider.database.entity.ClientEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 *
 * <pre>
 * =============================================================================
 * EN: JPA repository interface for accessing and managing data in the {@code clients} table.
 * This interface extends {@link JpaRepository} and provides methods for querying
 * {@link ClientEntity} objects, including custom queries with eager loading of related
 * entities (e.g., scopes) via {@link EntityGraph}.
 *
 * The repository supports standard CRUD operations and additional custom queries
 * to retrieve clients by their unique {@code clientname}, ensuring efficient data access
 * and relationship management.
 * =============================================================================
 * DE: JPA-Repository-Schnittstelle für den Zugriff und die Verwaltung von Daten in der
 * {@code clients}-Tabelle. Diese Schnittstelle erweitert {@link JpaRepository} und
 * bietet Methoden zum Abfragen von {@link ClientEntity}-Objekten, einschließlich
 * benutzerdefinierter Abfragen mit Eager-Loading verwandter Entitäten (z. B. Scopes)
 * über {@link EntityGraph}.
 *
 * Das Repository unterstützt Standard-CRUD-Operationen und zusätzliche benutzerdefinierte
 * Abfragen, um Clients anhand ihres eindeutigen {@code clientname} abzurufen, und
 * gewährleistet so einen effizienten Datenzugriff und Beziehungsmanagement.
 * =============================================================================
 * RU: Интерфейс JPA-репозитория для доступа и управления данными в таблице {@code clients}.
 * Данный интерфейс расширяет {@link JpaRepository} и предоставляет методы для выполнения
 * запросов к объектам {@link ClientEntity}, включая кастомные запросы с подгрузкой
 * связанных сущностей (например, scopes) через {@link EntityGraph}.
 *
 * Репозиторий поддерживает стандартные CRUD-операции, а также дополнительные кастомные
 * запросы для поиска клиентов по уникальному {@code clientname}, обеспечивая эффективный
 * доступ к данным и управление связями.
 * =============================================================================
 * </pre>
 *
 * @see ClientEntity
 * @see org.springframework.data.jpa.repository.JpaRepository
 * @see org.springframework.data.jpa.repository.EntityGraph
 */
public interface ClientRepository extends JpaRepository<ClientEntity, Integer> {

  /**
   *
   *
   * <pre>
   * =============================================================================
   * EN: Finds a client by its unique {@code clientname} and eagerly loads the associated scopes.
   * Uses {@link EntityGraph} to fetch the client and its scopes in a single query,
   * optimizing performance by avoiding the N+1 problem. This ensures that the scopes
   * are immediately available for further processing without additional database queries.
   * =============================================================================
   * DE: Sucht einen Client anhand seines eindeutigen {@code clientname} und lädt die
   * zugehörigen Scopes sofort. Verwendet {@link EntityGraph}, um den Client und seine
   * Scopes in einer einzigen Abfrage zu laden, wodurch die N+1-Problematik vermieden
   * und die Performance optimiert wird. Dies stellt sicher, dass die Scopes sofort für
   * die weitere Verarbeitung verfügbar sind, ohne zusätzliche Datenbankabfragen.
   * =============================================================================
   * RU: Находит клиента по уникальному имени {@code clientname} с немедленной подгрузкой
   * связанных областей доступа (scopes). Использует {@link EntityGraph} для загрузки
   * клиента и его областей доступа в одном запросе, оптимизируя производительность
   * и избегая проблемы N+1. Гарантирует, что области доступа сразу доступны для
   * дальнейшей обработки без дополнительных запросов к базе данных.
   * =============================================================================
   * </pre>
   *
   * @param clientname the unique name of the client to search for
   * @return an {@link Optional} containing the client with eagerly loaded scopes, or an empty
   *     {@link Optional} if the client is not found
   */
  @EntityGraph(attributePaths = {"scopes"})
  Optional<ClientEntity> findByClientname(String clientname);
}
