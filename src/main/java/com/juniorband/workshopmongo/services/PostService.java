package com.juniorband.workshopmongo.services;

import com.juniorband.workshopmongo.entities.Post;
import com.juniorband.workshopmongo.entities.dtos.PostDTO;
import com.juniorband.workshopmongo.repositories.PostRepository;
import com.juniorband.workshopmongo.services.exceptions.ObjectNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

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
        return postRepository.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Post not found with id: " + id));
    }

    public Post insert(Post post) {
        // Validate post and post before inserting the post
        return postRepository.save(post);
    }

    public void delete(String id) {
        postRepository.deleteById(id);
    }

    public Post fromDTO(PostDTO postDTO) {
        return new Post(postDTO.getId(), postDTO.getTitle(),
                postDTO.getBody(), postDTO.getDate(), postDTO.getAuthor());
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
