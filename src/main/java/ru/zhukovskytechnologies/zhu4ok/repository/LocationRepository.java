package ru.zhukovskytechnologies.zhu4ok.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.zhukovskytechnologies.zhu4ok.entity.PetLocation;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface LocationRepository extends JpaRepository<PetLocation, Long> {

  // Найти все локации питомца
  List<PetLocation> findByPetIdOrderByTimestampDesc(Long petId);

  // Найти локации питомца за период
  List<PetLocation> findByPetIdAndTimestampBetweenOrderByTimestampDesc(
          Long petId, LocalDateTime start, LocalDateTime end);

  // Найти последнюю локацию питомца
  @Query("SELECT l FROM PetLocation l WHERE l.pet.id = :petId ORDER BY l.timestamp DESC LIMIT 1")
  Optional<PetLocation> findLatestByPetId(@Param("petId") Long petId);

  // Найти локации нескольких питомцев
  @Query("SELECT l FROM PetLocation l WHERE l.pet.id IN :petIds AND l.timestamp = " +
          "(SELECT MAX(l2.timestamp) FROM PetLocation l2 WHERE l2.pet.id = l.pet.id)")
  List<PetLocation> findLatestLocationsForPets(@Param("petIds") List<Long> petIds);
}