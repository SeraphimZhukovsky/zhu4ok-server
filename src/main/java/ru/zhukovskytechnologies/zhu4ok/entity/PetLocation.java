package ru.zhukovskytechnologies.zhu4ok.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "locations")  // Таблица в БД остается с именем locations
public class PetLocation {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  // Связь с питомцем
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "pet_id", nullable = false)
  private Pet pet;

  // Координаты
  @Column(nullable = false)
  private Double latitude;

  @Column(nullable = false)
  private Double longitude;

  // Точность GPS в метрах
  private Double accuracy;

  // Внутри безопасной зоны?
  @Column(name = "in_safe_zone")
  private Boolean inSafeZone;

  // Временная метка
  @Column(nullable = false)
  private LocalDateTime timestamp;

  // Конструкторы
  public PetLocation() {
    this.timestamp = LocalDateTime.now();
  }

  public PetLocation(Pet pet, Double latitude, Double longitude, Double accuracy) {
    this();
    this.pet = pet;
    this.latitude = latitude;
    this.longitude = longitude;
    this.accuracy = accuracy;
  }

  // Геттеры и сеттеры
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public Pet getPet() { return pet; }
  public void setPet(Pet pet) { this.pet = pet; }

  public Double getLatitude() { return latitude; }
  public void setLatitude(Double latitude) { this.latitude = latitude; }

  public Double getLongitude() { return longitude; }
  public void setLongitude(Double longitude) { this.longitude = longitude; }

  public Double getAccuracy() { return accuracy; }
  public void setAccuracy(Double accuracy) { this.accuracy = accuracy; }

  public Boolean getInSafeZone() { return inSafeZone; }
  public void setInSafeZone(Boolean inSafeZone) { this.inSafeZone = inSafeZone; }

  public LocalDateTime getTimestamp() { return timestamp; }
  public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}