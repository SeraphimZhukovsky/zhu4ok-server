package ru.zhukovskytechnologies.zhu4ok.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "trackers")
public class Tracker {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "device_id", unique = true, nullable = false)
  private String deviceId;

  @Column(name = "secret_key", nullable = false)
  private String secretKey; // HMAC секрет в хэшированном виде

  @Column(name = "last_request_time")
  private LocalDateTime lastRequestTime;

  @Column(name = "created_at")
  private LocalDateTime createdAt;

  @OneToOne(mappedBy = "tracker")
  private Pet pet;

  // Конструкторы
  public Tracker() {
    this.createdAt = LocalDateTime.now();
  }

  public Tracker(String deviceId, String secretKey) {
    this();
    this.deviceId = deviceId;
    this.secretKey = secretKey;
  }

  // Геттеры и сеттеры
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public String getDeviceId() { return deviceId; }
  public void setDeviceId(String deviceId) { this.deviceId = deviceId; }

  public String getSecretKey() { return secretKey; }
  public void setSecretKey(String secretKey) { this.secretKey = secretKey; }

  public LocalDateTime getLastRequestTime() { return lastRequestTime; }
  public void setLastRequestTime(LocalDateTime lastRequestTime) { this.lastRequestTime = lastRequestTime; }

  public LocalDateTime getCreatedAt() { return createdAt; }
  public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

  public Pet getPet() { return pet; }
  public void setPet(Pet pet) { this.pet = pet; }
}