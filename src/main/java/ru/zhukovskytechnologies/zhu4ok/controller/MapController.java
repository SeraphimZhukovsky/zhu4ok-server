package ru.zhukovskytechnologies.zhu4ok.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import ru.zhukovskytechnologies.zhu4ok.dto.*;
import ru.zhukovskytechnologies.zhu4ok.entity.Pet;
import ru.zhukovskytechnologies.zhu4ok.entity.PetLocation;
import ru.zhukovskytechnologies.zhu4ok.entity.SafeZone;
import ru.zhukovskytechnologies.zhu4ok.repository.PetRepository;
import ru.zhukovskytechnologies.zhu4ok.repository.LocationRepository;
import ru.zhukovskytechnologies.zhu4ok.repository.SafeZoneRepository;
import ru.zhukovskytechnologies.zhu4ok.repository.UserRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/map")
public class MapController {

  @Autowired
  private PetRepository petRepository;

  @Autowired
  private LocationRepository locationRepository;

  @Autowired
  private SafeZoneRepository safeZoneRepository;

  @Autowired
  private UserRepository userRepository;

  /**
   * Получение всех данных для отображения на карте
   */
  @GetMapping("/data")
  public ResponseEntity<MapDataResponse> getMapData(Authentication authentication) {
    String username = authentication.getName();

    // Находим пользователя
    var userOpt = userRepository.findByUsername(username);
    if (userOpt.isEmpty()) {
      return ResponseEntity.notFound().build();
    }

    var user = userOpt.get();

    // Получаем питомцев пользователя
    List<Pet> pets = petRepository.findByOwnerId(user.getId());

    // Получаем безопасные зоны пользователя
    List<SafeZone> safeZones = safeZoneRepository.findByOwnerId(user.getId());

    // Преобразуем в DTO
    List<PetMapData> petData = pets.stream()
            .map(this::convertToPetMapData)
            .collect(Collectors.toList());

    List<SafeZoneData> zoneData = safeZones.stream()
            .map(this::convertToSafeZoneData)
            .collect(Collectors.toList());

    MapDataResponse response = new MapDataResponse(petData, zoneData);
    return ResponseEntity.ok(response);
  }

  /**
   * Преобразует Pet в PetMapData
   */
  private PetMapData convertToPetMapData(Pet pet) {
    // Получаем последнюю локацию питомца
    Optional<PetLocation> lastLocationOpt = locationRepository.findLatestByPetId(pet.getId());

    LocationData locationData = null;
    if (lastLocationOpt.isPresent()) {
      PetLocation location = lastLocationOpt.get();
      locationData = new LocationData(
              location.getLatitude(),
              location.getLongitude(),
              location.getAccuracy(),
              location.getInSafeZone()
      );
    }

    return new PetMapData(
            pet.getId(),
            pet.getName(),
            pet.getAvatarUrl(),
            locationData
    );
  }

  /**
   * Преобразует SafeZone в SafeZoneData
   */
  private SafeZoneData convertToSafeZoneData(SafeZone zone) {
    List<CoordinateData> polygon = convertJsonToCoordinates(zone.getPolygonCoordinates());

    return new SafeZoneData(
            zone.getId(),
            zone.getName(),
            zone.getColor(),
            polygon
    );
  }

  /**
   * Преобразует JSON строку в список координат
   */
  private List<CoordinateData> convertJsonToCoordinates(String json) {
    List<CoordinateData> coordinates = new ArrayList<>();
    if (json == null || json.trim().isEmpty()) {
      return coordinates;
    }

    // Упрощенный парсинг JSON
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
}