package com.pam.control.controller;

import com.pam.control.dto.AuthRequest;
import com.pam.control.dto.AuthResponse;
import com.pam.control.entity.AppUser;
import com.pam.control.repo.AppUserRepository;
import com.pam.control.service.jwt.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

  @Autowired private AuthenticationManager authenticationManager;

  @Autowired private JwtService jwtService;

  @Autowired private AppUserRepository repository;

  @Autowired PasswordEncoder encoder;

  @PostMapping("/register")
  public String register(@RequestBody AuthRequest request) {

    AppUser user = new AppUser();

    user.setUsername(request.getUsername());
    user.setPassword(encoder.encode(request.getPassword()));

    repository.save(user);

    return "User registered";
  }

  @PostMapping("/login")
  public AuthResponse login(@RequestBody AuthRequest request) {

    authenticationManager.authenticate(
        new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));

    String token = jwtService.generateToken(request.getUsername());

    return new AuthResponse(token);
  }
}
