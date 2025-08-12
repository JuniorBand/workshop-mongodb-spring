package com.juniorband.workshopmongo.controllers;

import com.juniorband.workshopmongo.controllers.util.URL;
import com.juniorband.workshopmongo.entities.*;
import com.juniorband.workshopmongo.entities.Post;
import com.juniorband.workshopmongo.entities.Post;
import com.juniorband.workshopmongo.entities.dtos.CommentDTO;
import com.juniorband.workshopmongo.entities.dtos.PostDTO;
import com.juniorband.workshopmongo.entities.dtos.PostDTO;
import com.juniorband.workshopmongo.services.PostService;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {

    @Autowired
    private PostService postService;

    @GetMapping
    public ResponseEntity<List<Post>> findAll() {
        List<Post> posts = postService.findAll();
        return ResponseEntity.ok().body(posts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Post> findById(@PathVariable String id) {
            Post post = postService.findById(id);
        return ResponseEntity.ok().body(post);
    }

    @PostMapping
    public ResponseEntity<PostDTO> insert(@RequestBody PostDTO postDTO) {
        Post post = postService.fromDTO(postDTO);
        post = postService.insert(post);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(post.getId())
                .toUri();
        return ResponseEntity.created(uri).build();
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@RequestParam String id) {
        postService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<Void> update(@PathVariable String id, @RequestBody PostDTO postDTO) {
        Post post = postService.fromDTO(postDTO);
        post.setId(id); // Ensure the ID is set for the update
        post = postService.update(post);
        return ResponseEntity.ok().build();
    }

    @GetMapping(value = "/{id}/comments")
    public ResponseEntity<List<CommentDTO>> findComments(@PathVariable String id) {
        Post post = postService.findById(id);
        return ResponseEntity.ok().body(post.getComments());
    }


    @GetMapping(value = "/title-search")
    public ResponseEntity<List<Post>> findByTitle(@RequestParam(value = "text", defaultValue = "") String text) {
        text = URL.decodeParam(text);
        List<Post> posts = postService.findByTitle(text);
        return ResponseEntity.ok().body(posts);
    }

    @GetMapping(value = "/full-search")
    public ResponseEntity<List<Post>> fullSearch(
            @RequestParam(value = "text", defaultValue = "") String text,
            @RequestParam(value = "startDate", defaultValue = "") String startDate,
            @RequestParam(value = "endDate", defaultValue = "") String endDate) {
        text = URL.decodeParam(text);
        Instant start = URL.convertDate(startDate, Instant.ofEpochSecond(0));
        Instant end = URL.convertDate(endDate, Instant.now());
        List<Post> posts = postService.fullSearch(text, start, end);
        return ResponseEntity.ok().body(posts);
    }

}
