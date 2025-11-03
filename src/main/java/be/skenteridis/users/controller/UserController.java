package be.skenteridis.users.controller;

import be.skenteridis.users.model.User;
import be.skenteridis.users.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService service;

    public UserController(UserService s) {
        service = s;
    }
    @GetMapping
    public List<User> listUsers() {
        return service.listUsers();
    }
    @GetMapping("/{id}")
    public User getUserByID(@PathVariable int id) {
        return service.getUserByID(id);
    }
    @PutMapping("/{id}")
    public User updateUser(@PathVariable int id, @RequestBody User user) {
        return service.updateUser(id, user);
    }
    @PostMapping
    public void addUser(@RequestBody User user) {
        service.addUser(user);
    }
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable int id) {
        service.deleteUser(id);
    }
}
