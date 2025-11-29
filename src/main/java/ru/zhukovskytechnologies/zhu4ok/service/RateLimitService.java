package ru.zhukovskytechnologies.zhu4ok.service;

import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class RateLimitService {

  // Храним время последнего запроса для каждого deviceId
  private final ConcurrentHashMap<String, LocalDateTime> requestHistory = new ConcurrentHashMap<>();

  // Лимит: 1 запрос в 15 секунд
  private static final long RATE_LIMIT_SECONDS = 15;

  /**
   * Проверяет, разрешен ли запрос для данного deviceId
   */
  public boolean isAllowed(String deviceId) {
    LocalDateTime lastRequest = requestHistory.get(deviceId);

    if (lastRequest == null) {
      // Первый запрос - разрешаем
      updateLastRequest(deviceId);
      return true;
    }

    LocalDateTime now = LocalDateTime.now();
    LocalDateTime allowedTime = lastRequest.plusSeconds(RATE_LIMIT_SECONDS);

    if (now.isAfter(allowedTime)) {
      // Прошло больше 15 секунд - разрешаем
      updateLastRequest(deviceId);
      return true;
    }

    // Еще не прошло 15 секунд - запрещаем
    return false;
  }

  /**
   * Обновляет время последнего запроса
   */
  public void updateLastRequest(String deviceId) {
    requestHistory.put(deviceId, LocalDateTime.now());
  }

  /**
   * Очищает старые записи (можно вызывать периодически)
   */
  public void cleanupOldEntries() {
    LocalDateTime cutoff = LocalDateTime.now().minusHours(1);
    requestHistory.entrySet().removeIf(entry ->
            entry.getValue().isBefore(cutoff)
    );
  }
}