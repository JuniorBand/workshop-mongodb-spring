package com.juniorband.workshopmongo.services;

import com.juniorband.workshopmongo.entities.Post;
import com.juniorband.workshopmongo.entities.User;
import com.juniorband.workshopmongo.entities.dtos.PostDTO;
import com.juniorband.workshopmongo.repositories.PostRepository;
import com.juniorband.workshopmongo.services.exceptions.ObjectNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static java.time.temporal.ChronoField.INSTANT_SECONDS;
import static java.time.temporal.ChronoUnit.HOURS;

@Service
public class PostService {

    @Autowired
    private UserService userService;

    @Autowired
    private PostRepository postRepository;

    public List<Post> findAll() {
        return postRepository.findAll();
    }

    public Post findById(String id) {
        Optional<Post> post = postRepository.findById(id);
        return post.orElseThrow(() -> new ObjectNotFoundException("Post not found with id: " + id));
    }

    public List<Post> findByTitle(String title) {
        try {
            List<Post> posts = postRepository.searchTitle(title);
            return posts;
        } catch (ObjectNotFoundException e) {
            throw new ObjectNotFoundException("No posts found with title containing: " + title);
        }
    }

    public Post insert(Post post) {
        // Validate post and post before inserting the post
        User user = userService.findById(post.getAuthor().getId()); // Ensure the author exists
        user.getPosts().add(post);
        userService.update(user);
        return postRepository.insert(post);
    }

    public List<Post> fullSearch(String text, Instant startDate, Instant endDate) {
        endDate = endDate.plus(24, HOURS); // Add one day to include the end date
        return postRepository.fullSearch(text, startDate, endDate);
    }

    public void delete(String id) {
        postRepository.deleteById(id);
    }

    public Post fromDTO(PostDTO postDTO) {
        return new Post(postDTO.getId(), postDTO.getTitle(), postDTO.getBody(),
                postDTO.getDate(), postDTO.getAuthor());
    }

    public Post update(Post post) {
        Post existingPost = findById(post.getId());
        updateData(existingPost, post);
        return postRepository.save(existingPost);
    }

    private void updateData(Post existingPost, Post post) {
        existingPost.setTitle(post.getTitle());
        existingPost.setBody(post.getBody());
        existingPost.setDate(post.getDate());
        existingPost.setAuthor(post.getAuthor());
    }
}
