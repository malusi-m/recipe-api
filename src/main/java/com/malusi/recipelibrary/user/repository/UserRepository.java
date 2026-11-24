package com.malusi.recipelibrary.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.malusi.recipelibrary.user.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
