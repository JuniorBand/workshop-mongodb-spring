package com.juniorband.workshopmongo.repositories;

import com.juniorband.workshopmongo.entities.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, String> {

    // Custom query methods can be defined here if needed
    // For example:
    // List<User> findByEmail(String email);
}
