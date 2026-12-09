package com.malusi.recipelibrary.user.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.malusi.recipelibrary.user.config.SecurityConfig;
import com.malusi.recipelibrary.user.dto.LoginRequest;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;




@RestController
@RequestMapping("/api/v1/auth")
public class LoginController {

  private final AuthenticationManager authenticationManager;

  public LoginController(AuthenticationManager authenticationManager) {
    this.authenticationManager = authenticationManager;
  }

  @PostMapping("/login")
  public ResponseEntity<Void> login(@RequestBody LoginRequest loginRequest) {

    //Recieving the authorization request
    Authentication authenticationRequest = UsernamePasswordAuthenticationToken
        .unauthenticated(loginRequest.username(), loginRequest.password());

    //Authenticated response
    Authentication authenticationResponse = this.authenticationManager.authenticate(authenticationRequest);

    SecurityContext context = SecurityContextHolder.createEmptyContext();
    context.setAuthentication(authenticationResponse);
    SecurityContextHolder.setContext(context);
    
    return ResponseEntity.ok().build();
  }

}
