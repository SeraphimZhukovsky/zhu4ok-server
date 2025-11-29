package ru.zhukovskytechnologies.zhu4ok.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import ru.zhukovskytechnologies.zhu4ok.dto.SafeZoneRequest;
import ru.zhukovskytechnologies.zhu4ok.dto.SafeZoneData;
import ru.zhukovskytechnologies.zhu4ok.dto.CoordinateData;
import ru.zhukovskytechnologies.zhu4ok.entity.SafeZone;
import ru.zhukovskytechnologies.zhu4ok.entity.Pet;
import ru.zhukovskytechnologies.zhu4ok.entity.User;
import ru.zhukovskytechnologies.zhu4ok.repository.SafeZoneRepository;
import ru.zhukovskytechnologies.zhu4ok.repository.PetRepository;
import ru.zhukovskytechnologies.zhu4ok.repository.UserRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/zones")
public class ZoneController {

  @Autowired
  private SafeZoneRepository safeZoneRepository;

  @Autowired
  private UserRepository userRepository;

  @Autowired
  private PetRepository petRepository;

  /**
   * Получить все безопасные зоны пользователя
   */
  @GetMapping
  public ResponseEntity<List<SafeZoneData>> getUserZones(Authentication authentication) {
    String username = authentication.getName();

    var userOpt = userRepository.findByUsername(username);
    if (userOpt.isEmpty()) {
      return ResponseEntity.notFound().build();
    }

    var user = userOpt.get();
    List<SafeZone> zones = safeZoneRepository.findByOwnerId(user.getId());

    List<SafeZoneData> zoneData = zones.stream()
            .map(this::convertToSafeZoneData)
            .collect(Collectors.toList());

    return ResponseEntity.ok(zoneData);
  }

  /**
   * Создать новую безопасную зону
   */
  @PostMapping
  public ResponseEntity<SafeZoneData> createZone(@Valid @RequestBody SafeZoneRequest request,
                                                 Authentication authentication) {
    String username = authentication.getName();

    var userOpt = userRepository.findByUsername(username);
    if (userOpt.isEmpty()) {
      return ResponseEntity.notFound().build();
    }

    var user = userOpt.get();

    // Создаем зону
    SafeZone zone = new SafeZone();
    zone.setName(request.getName());
    zone.setColor(request.getColor());
    zone.setOwner(user);

    // Сохраняем координаты как JSON строку
    String coordinatesJson = convertCoordinatesToJson(request.getPolygon());
    zone.setPolygonCoordinates(coordinatesJson);

    // Привязываем питомцев если указаны
    if (request.getPetIds() != null && !request.getPetIds().isEmpty()) {
      List<Pet> pets = petRepository.findAllById(request.getPetIds())
              .stream()
              .filter(pet -> pet.getOwner().getId().equals(user.getId())) // Проверяем владение
              .collect(Collectors.toList());
      zone.setPets(pets);
    }

    SafeZone savedZone = safeZoneRepository.save(zone);
    return ResponseEntity.ok(convertToSafeZoneData(savedZone));
  }

  /**
   * Обновить существующую зону
   */
  @PutMapping("/{zoneId}")
  public ResponseEntity<SafeZoneData> updateZone(@PathVariable Long zoneId,
                                                 @Valid @RequestBody SafeZoneRequest request,
                                                 Authentication authentication) {
    String username = authentication.getName();

    var userOpt = userRepository.findByUsername(username);
    if (userOpt.isEmpty()) {
      return ResponseEntity.notFound().build();
    }

    var user = userOpt.get();

    // Проверяем что зона принадлежит пользователю
    Optional<SafeZone> zoneOpt = safeZoneRepository.findByIdAndOwnerId(zoneId, user.getId());
    if (zoneOpt.isEmpty()) {
      return ResponseEntity.notFound().build();
    }

    SafeZone zone = zoneOpt.get();
    zone.setName(request.getName());
    zone.setColor(request.getColor());

    // Обновляем координаты
    String coordinatesJson = convertCoordinatesToJson(request.getPolygon());
    zone.setPolygonCoordinates(coordinatesJson);

    // Обновляем привязку питомцев
    if (request.getPetIds() != null) {
      List<Pet> pets = petRepository.findAllById(request.getPetIds())
              .stream()
              .filter(pet -> pet.getOwner().getId().equals(user.getId()))
              .collect(Collectors.toList());
      zone.setPets(pets);
    }

    SafeZone updatedZone = safeZoneRepository.save(zone);
    return ResponseEntity.ok(convertToSafeZoneData(updatedZone));
  }

  /**
   * Удалить зону
   */
  @DeleteMapping("/{zoneId}")
  public ResponseEntity<?> deleteZone(@PathVariable Long zoneId, Authentication authentication) {
    String username = authentication.getName();

    var userOpt = userRepository.findByUsername(username);
    if (userOpt.isEmpty()) {
      return ResponseEntity.notFound().build();
    }

    var user = userOpt.get();

    // Проверяем что зона принадлежит пользователю
    Optional<SafeZone> zoneOpt = safeZoneRepository.findByIdAndOwnerId(zoneId, user.getId());
    if (zoneOpt.isEmpty()) {
      return ResponseEntity.notFound().build();
    }

    safeZoneRepository.delete(zoneOpt.get());
    return ResponseEntity.ok().build();
  }

  /**
   * Преобразует координаты в JSON строку (упрощенная версия)
   */
  private String convertCoordinatesToJson(List<CoordinateData> coordinates) {
    // Простая реализация - в реальном приложении используйте Jackson/Gson
    StringBuilder sb = new StringBuilder("[");
    for (int i = 0; i < coordinates.size(); i++) {
      CoordinateData coord = coordinates.get(i);
      sb.append("{\"lat\":").append(coord.getLat())
              .append(",\"lng\":").append(coord.getLng()).append("}");
      if (i < coordinates.size() - 1) {
        sb.append(",");
      }
    }
    sb.append("]");
    return sb.toString();
  }

  /**
   * Преобразует JSON строку в список координат
   */
  private List<CoordinateData> convertJsonToCoordinates(String json) {
    // Упрощенная реализация - в реальном приложении используйте Jackson/Gson
    List<CoordinateData> coordinates = new ArrayList<>();
    if (json == null || json.trim().isEmpty()) {
      return coordinates;
    }

    // Простой парсинг для демонстрации
    String cleanJson = json.replace("[", "").replace("]", "").replace("\"", "");
    String[] pairs = cleanJson.split("\\},\\{");

    for (String pair : pairs) {
      String[] parts = pair.split(",");
      if (parts.length >= 2) {
        try {
          double lat = Double.parseDouble(parts[0].split(":")[1]);
          double lng = Double.parseDouble(parts[1].split(":")[1]);
          coordinates.add(new CoordinateData(lat, lng));
        } catch (Exception e) {
          // Игнорируем некорректные координаты
        }
      }
    }

    return coordinates;
  }

  /**
   * Преобразует SafeZone в SafeZoneData
   */
  private SafeZoneData convertToSafeZoneData(SafeZone zone) {
    List<CoordinateData> polygon = convertJsonToCoordinates(zone.getPolygonCoordinates());
    return new SafeZoneData(zone.getId(), zone.getName(), zone.getColor(), polygon);
  }
}