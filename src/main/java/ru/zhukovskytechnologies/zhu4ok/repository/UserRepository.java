package ru.zhukovskytechnologies.zhu4ok.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.zhukovskytechnologies.zhu4ok.entity.User;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

  // Найти пользователя по username
  Optional<User> findByUsername(String username);

  // Проверить существование пользователя по username
  boolean existsByUsername(String username);

  // Проверить существование пользователя по email
  boolean existsByEmail(String email);
}