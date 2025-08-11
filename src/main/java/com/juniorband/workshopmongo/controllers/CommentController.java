package com.juniorband.workshopmongo.controllers;

import com.juniorband.workshopmongo.entities.Comment;
import com.juniorband.workshopmongo.entities.Comment;
import com.juniorband.workshopmongo.entities.Comment;
import com.juniorband.workshopmongo.entities.dtos.CommentDTO;
import com.juniorband.workshopmongo.entities.dtos.CommentDTO;
import com.juniorband.workshopmongo.services.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/comments")
public class CommentController {

    @Autowired
    private CommentService commentService;

    @GetMapping
    public ResponseEntity<List<Comment>> findAll() {
        List<Comment> comments = commentService.findAll();
        return ResponseEntity.ok().body(comments);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Comment> findById(@PathVariable String id) {
        Comment comment = commentService.findById(id);
        return ResponseEntity.ok().body(comment);
    }

    @PostMapping
    public ResponseEntity<CommentDTO> insert(@RequestBody CommentDTO commentDTO) {
        Comment comment = commentService.fromDTO(commentDTO);
        comment = commentService.insert(comment);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(comment.getId())
                .toUri();
        return ResponseEntity.created(uri).build();
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@RequestParam String id) {
        commentService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<Void> update(@PathVariable String id, @RequestBody CommentDTO commentDTO) {
        Comment comment = commentService.fromDTO(commentDTO);
        comment.setId(id); // Ensure the ID is set for the update
        comment = commentService.update(comment);
        return ResponseEntity.ok().build();
    }


}
