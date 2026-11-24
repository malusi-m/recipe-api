package com.malusi.recipelibrary.user.entity;

import com.malusi.recipelibrary.recipe.enums.Role;

import java.util.Objects;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;

@Entity
@Table(name = "users")
public class User {

  private @Id @GeneratedValue Long id;
  private String firstName;
  private String lastName;
  private String username;
  private String email;
  private String password;
  private Role role;
  private ZonedDateTime createdAt;
  private ZonedDateTime updatedAt;

  public User() {
  }

  public User(String firstName, String lastName, String username, String email, String password) {

    this.firstName = firstName;
    this.lastName = lastName;
    this.username = username;
    this.email = email;
    this.role = Role.USER;
    this.password = password;

    // For date creation
    Instant now = Instant.now();
    ZonedDateTime zonedTime = now.atZone(ZoneId.systemDefault());
    this.createdAt = zonedTime;
    this.updatedAt = zonedTime;
  }

  public User(String firstName, String lastName, String username, String email, String password, Role role) {

    this.firstName = firstName;
    this.lastName = lastName;
    this.username = username;
    this.email = email;
    this.role = role;
    this.password = password;

    // For date creation
    Instant now = Instant.now();
    ZonedDateTime zonedTime = now.atZone(ZoneId.systemDefault());
    this.createdAt = zonedTime;
    this.updatedAt = zonedTime;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getFirstName() {
    return firstName;
  }

  public void setFirstName(String firstName) {
    this.firstName = firstName;
  }

  public String getLastName() {
    return lastName;
  }

  public void setLastName(String lastName) {
    this.lastName = lastName;
  }

  public String getUsername() {
    return username;
  }

  public void setUsername(String username) {
    this.username = username;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getPassword() {
    return password;
  }

  public void setPassword(String password) {
    this.password = password;
  }

  public Role getRole() {
    return role;
  }

  public void setRole(Role role) {
    this.role = role;
  }

  public void setCreatedAt(ZonedDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public ZonedDateTime getCreatedAt() {
    return createdAt;
  }

  public ZonedDateTime getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(ZonedDateTime updatedAt) {
    this.updatedAt = updatedAt;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o)
      return true;
    if (!(o instanceof User))
      return false;

    User user = (User) o;

    return this.id != null && Objects.equals(this.id, user.id);
  }

  @Override
  public int hashCode() {
    return User.class.hashCode();
  }

  @Override
  public String toString() {
    return "User{" +
        "id=" + this.id + ", " +
        "firstName='" + this.firstName + "', " +
        "lastName='" + this.lastName + "', " +
        "username='" + this.username + "', " +
        "email=" + this.email + "', " +
        "password=" + this.password + ", " +
        "role='" + this.role + "', " +
        "}";
  }

}
