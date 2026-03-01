package com.example.librarymanagement.service;

import com.example.librarymanagement.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private List<User> users = new ArrayList<>();

    public void register(User user) {
        users.add(user);
    }

    public boolean login(String email, String password) {
        for (User user : users) {
            if (user.getEmail().equals(email) &&
                    user.getPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }
}