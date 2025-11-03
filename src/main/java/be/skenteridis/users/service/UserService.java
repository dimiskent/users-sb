package be.skenteridis.users.service;

import be.skenteridis.users.model.User;
import be.skenteridis.users.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository repository;
    public UserService(UserRepository userRepository) {
        repository = userRepository;
    }
    public void addUser(User user) {
        repository.save(user);
    }
    public void deleteUser(int id) {
        repository.deleteById(id);
    }
    public List<User> listUsers() {
        return repository.findAll();
    }
    public User getUserByID(int id) {
        return repository.findById(id).orElse(null);
    }
    public User updateUser(int id, User user) {
        user.setId(id);
        return repository.save(user);
    }
}
