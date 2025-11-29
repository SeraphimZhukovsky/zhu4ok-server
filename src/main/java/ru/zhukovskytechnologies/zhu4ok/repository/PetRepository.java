package ru.zhukovskytechnologies.zhu4ok.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.zhukovskytechnologies.zhu4ok.entity.Pet;

import java.util.List;
import java.util.Optional;

@Repository
public interface PetRepository extends JpaRepository<Pet, Long> {

  // Найти всех питомцев пользователя
  List<Pet> findByOwnerId(Long ownerId);

  // Найти питомца по ID и владельцу (для проверки прав доступа)
  Optional<Pet> findByIdAndOwnerId(Long id, Long ownerId);

  // Найти питомца по trackerId
  Optional<Pet> findByTrackerDeviceId(String deviceId);

  // Проверить, принадлежит ли питомец пользователю
  boolean existsByIdAndOwnerId(Long petId, Long ownerId);
}