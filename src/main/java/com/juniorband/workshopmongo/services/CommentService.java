package com.juniorband.workshopmongo.services;

import com.juniorband.workshopmongo.entities.Comment;
import com.juniorband.workshopmongo.entities.dtos.CommentDTO;
import com.juniorband.workshopmongo.repositories.CommentRepository;
import com.juniorband.workshopmongo.services.exceptions.ObjectNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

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
        return commentRepository.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Comment not found with id: " + id));
    }

    public Comment insert(Comment comment) {
        // Validate comment and post before inserting the comment
        return commentRepository.save(comment);
    }

    public void delete(String id) {
        commentRepository.deleteById(id);
    }

    public Comment fromDTO(CommentDTO commentDTO) {
        return new Comment(commentDTO.getId(),
                commentDTO.getText(), commentDTO.getAuthor());
    }

    public Comment update(Comment comment) {
        Comment existingComment = findById(comment.getId());
        updateData(existingComment, comment);
        return commentRepository.save(existingComment);
    }

    private void updateData(Comment existingComment, Comment comment) {
        existingComment.setText(comment.getText());
        existingComment.setAuthor(comment.getAuthor());
    }

}
