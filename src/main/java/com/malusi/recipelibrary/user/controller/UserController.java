package com.malusi.recipelibrary.user.controller;

import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

import com.malusi.recipelibrary.user.entity.User;
import com.malusi.recipelibrary.user.dto.RegisterRequest;

import com.malusi.recipelibrary.user.service.UserService;
import com.malusi.recipelibrary.user.dto.RegisterResponse;

@RestController
@RequestMapping(path = "/api/v1/")
public class UserController {

  private final UserService userService;

  public UserController(UserService userService) {
    this.userService = userService;
  }

  // Aggregate root

  @GetMapping({ "/users", "/users/" })
  public List<User> all() {
    return userService.getAllUsers();
  }
  // end::get-aggregate root[]

  @PostMapping("/register")
  public RegisterResponse newUser(@RequestBody RegisterRequest request) {
    return userService.CreateNewUser(request);
  }

  // Get a single user
  @GetMapping("/users/{id}")
  public User one(@PathVariable Long id) {
    return userService.getUserById(id);
  }

  @PutMapping("/users/{id}")
  public User replaceUser(@RequestBody User newUser, @PathVariable Long id) {
    return userService.updateUser(id, newUser);
  }

  @DeleteMapping("/users/{id}")
  public boolean deleteUser(@PathVariable Long id) {
    return userService.deleteUser(id);
  }

}
