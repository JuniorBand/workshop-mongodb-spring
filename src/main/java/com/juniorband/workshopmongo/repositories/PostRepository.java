package com.juniorband.workshopmongo.repositories;

import com.juniorband.workshopmongo.entities.Post;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostRepository extends MongoRepository<Post, String> {

    // Custom query methods can be defined here if needed
    // For example:
    // List<Post> findByTitle(String title);
    // List<Post> findByAuthorId(String authorId);
}
