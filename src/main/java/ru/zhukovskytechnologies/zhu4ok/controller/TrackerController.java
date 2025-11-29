package ru.zhukovskytechnologies.zhu4ok.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.zhukovskytechnologies.zhu4ok.dto.TrackerLocationRequest;
import ru.zhukovskytechnologies.zhu4ok.entity.Pet;
import ru.zhukovskytechnologies.zhu4ok.entity.PetLocation;
import ru.zhukovskytechnologies.zhu4ok.entity.Tracker;
import ru.zhukovskytechnologies.zhu4ok.repository.LocationRepository;
import ru.zhukovskytechnologies.zhu4ok.repository.PetRepository;
import ru.zhukovskytechnologies.zhu4ok.repository.TrackerRepository;
import ru.zhukovskytechnologies.zhu4ok.service.RateLimitService;
import ru.zhukovskytechnologies.zhu4ok.service.TrackerAuthService;

import java.time.LocalDateTime;
import java.util.Optional;

@RestController
@RequestMapping("/api/tracker")
public class TrackerController {

  @Autowired
  private TrackerRepository trackerRepository;

  @Autowired
  private PetRepository petRepository;

  @Autowired
  private LocationRepository locationRepository;

  @Autowired
  private TrackerAuthService trackerAuthService;

  @Autowired
  private RateLimitService rateLimitService;

  /**
   * Эндпоинт для получения GPS данных от трекеров
   */
  @PostMapping("/location")
  public ResponseEntity<?> receiveLocation(@Valid @RequestBody TrackerLocationRequest request) {

    // 1. Проверяем Rate Limiting (15 секунд)
    if (!rateLimitService.isAllowed(request.getDeviceId())) {
      return ResponseEntity.status(429).body("Слишком частые запросы. Подождите 15 секунд.");
    }

    // 2. Ищем трекер в базе
    Optional<Tracker> trackerOpt = trackerRepository.findByDeviceId(request.getDeviceId());
    if (trackerOpt.isEmpty()) {
      return ResponseEntity.status(404).body("Трекер не найден");
    }

    Tracker tracker = trackerOpt.get();

    // 3. Проверяем HMAC подпись
    String requestData = buildRequestData(request);
    boolean isValidSignature = trackerAuthService.validateSignature(
            request.getDeviceId(),
            request.getSignature(),
            requestData,
            tracker.getSecretKey()
    );

    if (!isValidSignature) {
      return ResponseEntity.status(401).body("Неверная подпись запроса");
    }

    // 4. Ищем питомца, связанного с трекером
    Optional<Pet> petOpt = petRepository.findByTrackerDeviceId(request.getDeviceId());
    if (petOpt.isEmpty()) {
      return ResponseEntity.status(404).body("Питомец не найден для данного трекера");
    }

    Pet pet = petOpt.get();

    // 5. Сохраняем локацию
    PetLocation location = new PetLocation();
    location.setPet(pet);
    location.setLatitude(request.getLatitude());
    location.setLongitude(request.getLongitude());
    location.setAccuracy(request.getAccuracy());
    location.setTimestamp(LocalDateTime.now());

    // TODO: Проверить находится ли в безопасной зоне (добавим позже)
    location.setInSafeZone(true);

    locationRepository.save(location);

    // 6. Обновляем время последнего запроса трекера
    tracker.setLastRequestTime(LocalDateTime.now());
    trackerRepository.save(tracker);

    return ResponseEntity.ok("Координаты приняты");
  }

  /**
   * Строит строку для проверки подписи
   */
  private String buildRequestData(TrackerLocationRequest request) {
    return String.format("%s:%.6f:%.6f:%.1f",
            request.getDeviceId(),
            request.getLatitude(),
            request.getLongitude(),
            request.getAccuracy()
    );
  }
}