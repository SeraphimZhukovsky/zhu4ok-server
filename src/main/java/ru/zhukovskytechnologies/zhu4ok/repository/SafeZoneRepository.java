package ru.zhukovskytechnologies.zhu4ok.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.zhukovskytechnologies.zhu4ok.entity.SafeZone;

import java.util.List;
import java.util.Optional;

@Repository
public interface SafeZoneRepository extends JpaRepository<SafeZone, Long> {

  // Найти все зоны пользователя
  List<SafeZone> findByOwnerId(Long ownerId);

  // Найти зону по ID и владельцу (для проверки прав доступа)
  Optional<SafeZone> findByIdAndOwnerId(Long id, Long ownerId);

  // Найти зоны, применяемые к питомцу
  @Query("SELECT sz FROM SafeZone sz JOIN sz.pets p WHERE p.id = :petId")
  List<SafeZone> findByPetId(@Param("petId") Long petId);
}