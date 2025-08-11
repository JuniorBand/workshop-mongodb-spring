package com.juniorband.workshopmongo.entities.dtos;
import com.juniorband.workshopmongo.entities.User;
import com.juniorband.workshopmongo.services.UserService;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
public class AuthorDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String name;
    private String email;

    public AuthorDTO(User user) {
        id = user.getId();
        name = user.getName();
        email = user.getEmail();
    }

}
