package ru.zhukovskytechnologies.zhu4ok.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import ru.zhukovskytechnologies.zhu4ok.entity.*;
import ru.zhukovskytechnologies.zhu4ok.repository.*;

import java.util.Arrays;

@Component
public class DataInitializer implements CommandLineRunner {

  @Autowired
  private UserRepository userRepository;

  @Autowired
  private TrackerRepository trackerRepository;

  @Autowired
  private PetRepository petRepository;

  @Autowired
  private PasswordEncoder passwordEncoder;

  @Autowired
  private TrackerAuthService trackerAuthService;

  @Override
  public void run(String... args) throws Exception {
    // Создаем тестового пользователя
    if (userRepository.count() == 0) {
      User user = new User();
      user.setUsername("testuser");
      user.setPassword(passwordEncoder.encode("password123"));
      user.setEmail("test@zhu4ok.ru");
      userRepository.save(user);

      // Создаем тестовые трекеры
      createTestTracker("TRACKER_001", "Трекер Барсика", "Барсик", user);
      createTestTracker("TRACKER_002", "Трекер Шарика", "Шарик", user);

      System.out.println("=== ТЕСТОВЫЕ ДАННЫЕ СОЗДАНЫ ===");
      System.out.println("Логин: testuser");
      System.out.println("Пароль: password123");
      System.out.println("Трекер 1: TRACKER_001");
      System.out.println("Трекер 2: TRACKER_002");
      System.out.println("==============================");
    }
  }

  private void createTestTracker(String deviceId, String trackerName, String petName, User user) {
    // Создаем секретный ключ для трекера
    String secretKey = trackerAuthService.generateSecretKey();

    // Сохраняем трекер
    Tracker tracker = new Tracker();
    tracker.setDeviceId(deviceId);
    tracker.setSecretKey(secretKey);
    trackerRepository.save(tracker);

    // Создаем питомца
    Pet pet = new Pet();
    pet.setName(petName);
    pet.setOwner(user);
    pet.setTracker(tracker);
    petRepository.save(pet);

    System.out.println("Создан трекер: " + deviceId + " с ключом: " + secretKey);
  }
}