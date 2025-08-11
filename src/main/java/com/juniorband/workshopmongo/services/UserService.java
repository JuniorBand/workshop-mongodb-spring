package com.juniorband.workshopmongo.services;

import com.juniorband.workshopmongo.entities.Post;
import com.juniorband.workshopmongo.entities.User;
import com.juniorband.workshopmongo.entities.dtos.UserDTO;
import com.juniorband.workshopmongo.repositories.UserRepository;
import com.juniorband.workshopmongo.services.exceptions.ObjectNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public User findById(String id) {
        Optional<User> user = userRepository.findById(id);
        return user.orElseThrow(() ->
                        new ObjectNotFoundException("User not found with id: " + id));
    }

    public User insert(User user) {
        return userRepository.insert(user);
    }

    public void delete(String id) {
        userRepository.deleteById(id);
    }

    public User fromDTO(UserDTO userDTO) {
        return new User(userDTO.getId(), userDTO.getName(), userDTO.getEmail());
    }

    public User update(User user) {
        User existingUser = findById(user.getId());
        updateData(existingUser, user);
        return userRepository.save(existingUser);
    }

    private void updateData(User existingUser, User user) {
        existingUser.setName(user.getName());
        existingUser.setEmail(user.getEmail());
        existingUser.setPosts(user.getPosts());
    }


}
