package com.juniorband.workshopmongo.entities.dtos;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.juniorband.workshopmongo.entities.Comment;
import com.juniorband.workshopmongo.entities.Post;
import com.juniorband.workshopmongo.entities.User;
import jakarta.servlet.http.PushBuilder;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PostDTO {

    private String id;
    private String title;
    private String body;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss'Z'", timezone = "GMT")
    private Instant date;

    private AuthorDTO author;
    private List<Comment> comments = new ArrayList<>();

    public PostDTO(Post post) {
        this.id = post.getId();
        this.title = post.getTitle();
        this.body = post.getBody();
        this.author = post.getAuthor();
        if (this.date != null) {
            this.date = post.getDate();
        } else {
            this.date = Instant.now(); // Default to current time if date is not set
        }
        this.comments = post.getComments();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PostDTO postDTO = (PostDTO) o;
        return Objects.equals(id, postDTO.id) && Objects.equals(author, postDTO.author);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, author);
    }
}
