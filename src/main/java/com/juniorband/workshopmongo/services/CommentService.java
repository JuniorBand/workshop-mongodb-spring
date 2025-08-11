package com.juniorband.workshopmongo.services;

import com.juniorband.workshopmongo.entities.Comment;
import com.juniorband.workshopmongo.entities.Post;
import com.juniorband.workshopmongo.entities.User;
import com.juniorband.workshopmongo.entities.dtos.CommentDTO;
import com.juniorband.workshopmongo.repositories.CommentRepository;
import com.juniorband.workshopmongo.services.exceptions.ObjectNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
public class CommentService {

    @Autowired
    private PostService postService;

    @Autowired
    private CommentRepository commentRepository;

    public List<Comment> findAll() {
        return commentRepository.findAll();
    }

    public Comment findById(String id) {
        Optional<Comment> comment = commentRepository.findById(id);
        return comment.orElseThrow(() -> new ObjectNotFoundException("Comment not found with id: " + id));
    }

    public Comment insert(Comment comment) {
        // Validate comment and post before inserting the comment
        Post post = postService.findById(comment.getPost().getId()); // Ensure the author exists
        post.getComments().add(new CommentDTO(comment));
        postService.update(post);
        return commentRepository.insert(comment);
    }

    public void delete(String id) {
        commentRepository.deleteById(id);
    }

    public Comment fromDTO(CommentDTO commentDTO) {
        return new Comment(commentDTO.getId(), commentDTO.getText(), commentDTO.getAuthor(),
                commentDTO.getDate(), commentDTO.getPost());
    }

    public Comment update(Comment comment) {
        Comment existingComment = findById(comment.getId());
        updateData(existingComment, comment);
        return commentRepository.save(existingComment);
    }

    private void updateData(Comment existingComment, Comment comment) {
        existingComment.setText(comment.getText());
        existingComment.setAuthor(comment.getAuthor());
        existingComment.setDate(comment.getDate() != null ? comment.getDate() : Instant.now());
        existingComment.setPost(comment.getPost());
    }

}
