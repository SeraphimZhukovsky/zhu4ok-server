package ru.zhukovskytechnologies.zhu4ok.dto;

public class CoordinateData {
  private Double lat;
  private Double lng;

  // Конструкторы
  public CoordinateData() {}

  public CoordinateData(Double lat, Double lng) {
    this.lat = lat;
    this.lng = lng;
  }

  // Геттеры и сеттеры
  public Double getLat() { return lat; }
  public void setLat(Double lat) { this.lat = lat; }

  public Double getLng() { return lng; }
  public void setLng(Double lng) { this.lng = lng; }
}