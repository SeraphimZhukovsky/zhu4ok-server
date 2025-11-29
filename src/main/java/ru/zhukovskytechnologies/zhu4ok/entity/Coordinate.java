package ru.zhukovskytechnologies.zhu4ok.entity;

import jakarta.persistence.*;

@Embeddable
public class Coordinate {
  @Column(nullable = false)
  private Double lat;

  @Column(nullable = false)
  private Double lng;

  // Конструкторы
  public Coordinate() {}

  public Coordinate(Double lat, Double lng) {
    this.lat = lat;
    this.lng = lng;
  }

  // Геттеры и сеттеры
  public Double getLat() { return lat; }
  public void setLat(Double lat) { this.lat = lat; }

  public Double getLng() { return lng; }
  public void setLng(Double lng) { this.lng = lng; }
}