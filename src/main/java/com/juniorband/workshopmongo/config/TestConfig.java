package com.juniorband.workshopmongo.config;

import com.juniorband.workshopmongo.entities.Comment;
import com.juniorband.workshopmongo.entities.Post;
import com.juniorband.workshopmongo.entities.User;
import com.juniorband.workshopmongo.entities.dtos.AuthorDTO;
import com.juniorband.workshopmongo.entities.dtos.CommentDTO;
import com.juniorband.workshopmongo.entities.dtos.PostDTO;
import com.juniorband.workshopmongo.entities.dtos.AuthorDTO;
import com.juniorband.workshopmongo.repositories.CommentRepository;
import com.juniorband.workshopmongo.repositories.PostRepository;
import com.juniorband.workshopmongo.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.time.Instant;
import java.util.Arrays;
import java.util.List;

@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private CommentRepository commentRepository;

    @Override
    public void run(String... args) throws Exception {

        commentRepository.deleteAll();
        userRepository.deleteAll();
        postRepository.deleteAll();

        User maria = new User(null, "Maria Brown", "maria@gmail.com");
        User alex = new User(null,"Alex Green", "alex@gmail.com");
        User bob = new User(null,"Bob Grey", "bob@gmail.com");

        userRepository.saveAll(Arrays.asList(maria, alex, bob));

        Post post1 = new Post(null, "Partiu Viagem", "Vou viajar para São Paulo. Abraços!", Instant.parse("2023-10-01T19:53:07Z"), new AuthorDTO(maria));
        Post post2 = new Post(null, "Bom dia", "Acordei feliz hoje!", Instant.parse("2023-10-02T09:15:30Z"), new AuthorDTO(alex));
        Post post3 = new Post(null, "Férias", "Estou de férias!", Instant.parse("2023-10-03T12:00:00Z"), new AuthorDTO(bob));

        postRepository.saveAll(Arrays.asList(post1, post2, post3));

        Comment comment1 = new Comment(null, "Boa viagem!", new AuthorDTO(alex), Instant.parse("2023-10-01T20:00:00Z"), new PostDTO(post1));
        Comment comment2 = new Comment(null, "Aproveite!", new AuthorDTO(alex), Instant.parse("2023-10-01T20:05:00Z"), new PostDTO(post1));
        Comment comment3 = new Comment(null, "Bom dia!", new AuthorDTO(bob), Instant.parse("2023-10-02T09:20:00Z"), new PostDTO(post2));
        Comment comment4 = new Comment(null, "Divirta-se!", new AuthorDTO(maria), Instant.parse("2023-10-03T12:05:00Z"), new PostDTO(post3));

        commentRepository.saveAll(Arrays.asList(comment1, comment2, comment3, comment4));

        List<User> users = userRepository.findAll();
        List<Post> posts = postRepository.findAll();
        List<Comment> comments = commentRepository.findAll();
        for (User user : users) {
            user.getPosts().addAll(posts
                    .stream().filter(
                            post -> post.getAuthor().getId().equals(user.getId()))
                    .toList());
        }
        for (Post post : posts) {
            List<Comment> filteredComments = comments
                    .stream().filter(
                            comment -> comment.getPost().getId().equals(post.getId()))
                    .toList();
            post.getComments().addAll(filteredComments
                    .stream().map(
                            filteredComment -> new CommentDTO(filteredComment))
                    .toList());
        }
        userRepository.saveAll(users);
        postRepository.saveAll(posts);

    }
}
