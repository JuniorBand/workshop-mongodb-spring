package com.juniorband.workshopmongo.entities;


import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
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
    private User author;
    private Instant date;
    private Post post;


    public Comment(String id, String text, User author) {
        this.id = id;
        this.text = text;
        this.author = author;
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
