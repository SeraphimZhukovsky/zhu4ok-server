package ru.zhukovskytechnologies.zhu4ok.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.zhukovskytechnologies.zhu4ok.entity.Tracker;

import java.util.Optional;

@Repository
public interface TrackerRepository extends JpaRepository<Tracker, Long> {

  // Найти трекер по deviceId
  Optional<Tracker> findByDeviceId(String deviceId);

  // Проверить существование трекера по deviceId
  boolean existsByDeviceId(String deviceId);

  // Найти трекер по deviceId и секретному ключу
  Optional<Tracker> findByDeviceIdAndSecretKey(String deviceId, String secretKey);
}