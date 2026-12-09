package com.malusi.recipelibrary.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.malusi.recipelibrary.user.entity.User;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
  Optional<User> findByEmail(String email);
}
