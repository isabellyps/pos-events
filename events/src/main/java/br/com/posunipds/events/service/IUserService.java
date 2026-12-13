package br.com.posunipds.events.service;

import br.com.posunipds.events.model.User;

import java.util.List;

public interface IUserService {
    User addUser(User user);
    User getUserById(Integer id);
    User getUserByEmail(String email);
    List<User> getAllUsers();
}
