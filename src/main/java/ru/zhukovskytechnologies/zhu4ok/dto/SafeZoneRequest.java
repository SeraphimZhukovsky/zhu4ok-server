package ru.zhukovskytechnologies.zhu4ok.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public class SafeZoneRequest {
  @NotBlank(message = "Название зоны обязательно")
  private String name;

  @NotBlank(message = "Цел зоны обязателен")
  private String color;

  @NotNull(message = "Координаты полигона обязательны")
  private List<CoordinateData> polygon;

  private List<Long> petIds; // ID питомцев, для которых применяется зона

  // Конструкторы
  public SafeZoneRequest() {}

  public SafeZoneRequest(String name, String color, List<CoordinateData> polygon, List<Long> petIds) {
    this.name = name;
    this.color = color;
    this.polygon = polygon;
    this.petIds = petIds;
  }

  // Геттеры и сеттеры
  public String getName() { return name; }
  public void setName(String name) { this.name = name; }

  public String getColor() { return color; }
  public void setColor(String color) { this.color = color; }

  public List<CoordinateData> getPolygon() { return polygon; }
  public void setPolygon(List<CoordinateData> polygon) { this.polygon = polygon; }

  public List<Long> getPetIds() { return petIds; }
  public void setPetIds(List<Long> petIds) { this.petIds = petIds; }
}