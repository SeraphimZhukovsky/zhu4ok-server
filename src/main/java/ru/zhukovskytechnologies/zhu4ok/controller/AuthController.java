package ru.zhukovskytechnologies.zhu4ok.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import ru.zhukovskytechnologies.zhu4ok.dto.AuthRequest;
import ru.zhukovskytechnologies.zhu4ok.entity.User;
import ru.zhukovskytechnologies.zhu4ok.repository.UserRepository;
import ru.zhukovskytechnologies.zhu4ok.service.JwtService;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

  @Autowired
  private UserRepository userRepository;

  @Autowired
  private JwtService jwtService;

  @Autowired
  private PasswordEncoder passwordEncoder;

  /**
   * Аутентификация пользователя
   */
  @PostMapping("/login")
  public ResponseEntity<?> login(@Valid @RequestBody AuthRequest authRequest) {

    // Ищем пользователя
    Optional<User> userOpt = userRepository.findByUsername(authRequest.getUsername());
    if (userOpt.isEmpty()) {
      return ResponseEntity.status(401).body("Неверное имя пользователя или пароль");
    }

    User user = userOpt.get();

    // Проверяем пароль
    if (!passwordEncoder.matches(authRequest.getPassword(), user.getPassword())) {
      return ResponseEntity.status(401).body("Неверное имя пользователя или пароль");
    }

    // Генерируем JWT токен
    String token = jwtService.generateToken(user.getUsername());

    // Возвращаем токен
    Map<String, String> response = new HashMap<>();
    response.put("token", token);
    response.put("username", user.getUsername());

    return ResponseEntity.ok(response);
  }

  /**
   * Регистрация нового пользователя
   */
  @PostMapping("/register")
  public ResponseEntity<?> register(@Valid @RequestBody AuthRequest authRequest) {

    // Проверяем, не занят ли username
    if (userRepository.existsByUsername(authRequest.getUsername())) {
      return ResponseEntity.badRequest().body("Имя пользователя уже занято");
    }

    // Создаем нового пользователя
    User user = new User();
    user.setUsername(authRequest.getUsername());
    user.setPassword(passwordEncoder.encode(authRequest.getPassword()));

    userRepository.save(user);

    // Генерируем токен
    String token = jwtService.generateToken(user.getUsername());

    Map<String, String> response = new HashMap<>();
    response.put("token", token);
    response.put("username", user.getUsername());
    response.put("message", "Пользователь успешно зарегистрирован");

    return ResponseEntity.ok(response);
  }
}