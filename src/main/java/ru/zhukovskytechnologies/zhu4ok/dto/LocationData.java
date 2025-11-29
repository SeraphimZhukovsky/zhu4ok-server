package ru.zhukovskytechnologies.zhu4ok.dto;

public class LocationData {
  private Double lat;
  private Double lng;
  private Double accuracy;
  private Boolean inSafeZone;

  // Конструкторы
  public LocationData() {}

  public LocationData(Double lat, Double lng, Double accuracy, Boolean inSafeZone) {
    this.lat = lat;
    this.lng = lng;
    this.accuracy = accuracy;
    this.inSafeZone = inSafeZone;
  }

  // Геттеры и сеттеры
  public Double getLat() { return lat; }
  public void setLat(Double lat) { this.lat = lat; }

  public Double getLng() { return lng; }
  public void setLng(Double lng) { this.lng = lng; }

  public Double getAccuracy() { return accuracy; }
  public void setAccuracy(Double accuracy) { this.accuracy = accuracy; }

  public Boolean getInSafeZone() { return inSafeZone; }
  public void setInSafeZone(Boolean inSafeZone) { this.inSafeZone = inSafeZone; }
}