package com.juniorband.workshopmongo.entities.dtos;

import com.juniorband.workshopmongo.entities.Comment;
import com.juniorband.workshopmongo.entities.Post;
import com.juniorband.workshopmongo.entities.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.Objects;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CommentDTO {

    private String id;
    private String text;
    private AuthorDTO author;
    private Instant date;
    private Post post;

    public CommentDTO(Comment comment) {
        this.id = comment.getId();
        this.text = comment.getText();
        this.author = comment.getAuthor();
        if (this.date != null) {
            this.date = post.getDate();
        } else {
            this.date = Instant.now(); // Default to current time if date is not set
        }
        this.post = comment.getPost();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CommentDTO that = (CommentDTO) o;
        return Objects.equals(id, that.id) && Objects.equals(author, that.author);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, author);
    }
}
