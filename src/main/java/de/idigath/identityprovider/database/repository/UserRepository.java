package de.idigath.identityprovider.database.repository;

import de.idigath.identityprovider.database.entity.UserEntity;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<UserEntity, Integer> {}
