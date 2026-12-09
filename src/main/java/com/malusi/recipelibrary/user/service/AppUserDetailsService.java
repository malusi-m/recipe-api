package com.malusi.recipelibrary.user.service;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.malusi.recipelibrary.user.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;

@Service
public class AppUserDetailsService implements UserDetailsService {

  private final UserRepository repository;

  public AppUserDetailsService(UserRepository repository) {
    this.repository = repository;
  }

  @Override
  public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
    return repository.findByEmail(email)
        .map(UserSecurity::new)
        .orElseThrow(() -> new UsernameNotFoundException("User not found"));
  }

}
