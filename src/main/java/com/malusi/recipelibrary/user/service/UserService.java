package com.malusi.recipelibrary.user.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.malusi.recipelibrary.user.repository.UserRepository;

import jakarta.transaction.Transactional;

import java.util.List;

import com.malusi.recipelibrary.user.entity.User;
import com.malusi.recipelibrary.user.exception.UserNotFoundException;
import com.malusi.recipelibrary.user.dto.RegisterRequest;
import com.malusi.recipelibrary.user.dto.RegisterResponse;

@Service
@Transactional
public class UserService {
  private final UserRepository userRepository;
  

  @Autowired
  private PasswordEncoder passwordEncoder;

  public UserService(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  public List<User> getAllUsers() {
    return userRepository.findAll();
  }

  public User getUserById(Long id) {
    return userRepository.findById(id)
        .orElseThrow(() -> new UserNotFoundException(id));
  }

  public RegisterResponse CreateNewUser(RegisterRequest user){
    User newUser = new User(user.firstName(), user.lastName(), user.username(), user.email(), passwordEncoder.encode(user.password()));
    User savedUser = userRepository.save(newUser);

    return new RegisterResponse(
        savedUser.getId(),
        savedUser.getFirstName(),
        savedUser.getLastName(),
        savedUser.getUsername(),
        savedUser.getEmail(),
        savedUser.getRole()
        );
  }

  public User createUser(User user) {
    User newUser = new User(user.getFirstName(), user.getLastName(), user.getUsername(), user.getEmail(),
        passwordEncoder.encode(user.getPassword()));
    return userRepository.save(newUser);
  }

  public User updateUser(Long id, User newUser) {
    return userRepository.findById(id)
        .map(user -> {
          user.setFirstName(newUser.getFirstName());
          user.setLastName(newUser.getLastName());
          user.setUsername(newUser.getUsername());
          user.setEmail(newUser.getEmail());
          user.setPassword(newUser.getPassword());
          user.setRole(newUser.getRole());
          user.setCreatedAt(newUser.getCreatedAt());
          return userRepository.save(user);
        })
        .orElseThrow(() -> {
          return new UserNotFoundException(id);
        });
  }

  public boolean deleteUser(Long id) {
    return userRepository.findById(id)
        .map(user -> {
          userRepository.delete(user);
          return true;
        })
        .orElse(false);
  }

}
