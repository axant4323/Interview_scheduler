package com.example.interviewscheduler.service;

import com.example.interviewscheduler.model.User;
import com.example.interviewscheduler.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) { this.userRepository = userRepository; }
    public Optional<User> login(String username, String password) {
        return userRepository.findByUsername(username)
                .filter(u -> u.getPassword().equals(password));
    }
    public void save(User user) { userRepository.save(user); }
}
