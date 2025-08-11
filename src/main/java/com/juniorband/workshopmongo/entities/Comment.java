package com.juniorband.workshopmongo.entities;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.juniorband.workshopmongo.entities.dtos.AuthorDTO;
import com.juniorband.workshopmongo.entities.dtos.PostDTO;
import com.juniorband.workshopmongo.entities.dtos.UserDTO;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.Objects;


@Data
@NoArgsConstructor
@Document(collection = "comment")
public class Comment {

    @Id
    private String id;
    private String text;

    @JsonIgnoreProperties({"posts", "email"})
    private AuthorDTO author;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss'Z'", timezone = "GMT")
    private Instant date;

    @JsonIgnoreProperties({"comments"})
    private PostDTO post;


    public Comment(String id, String text, AuthorDTO author, Instant date, PostDTO post) {
        super();
        this.id = id;
        this.text = text;
        this.author = author;
        this.post = post;
        this.date = date;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Comment comment = (Comment) o;
        return Objects.equals(id, comment.id) && Objects.equals(author, comment.author) && Objects.equals(post, comment.post);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, author, post);
    }
}
