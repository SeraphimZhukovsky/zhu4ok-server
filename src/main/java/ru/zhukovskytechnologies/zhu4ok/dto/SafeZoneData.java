package ru.zhukovskytechnologies.zhu4ok.dto;

import java.util.List;

public class SafeZoneData {
  private Long id;
  private String name;
  private String color;
  private List<CoordinateData> polygon;

  // Конструкторы
  public SafeZoneData() {}

  public SafeZoneData(Long id, String name, String color, List<CoordinateData> polygon) {
    this.id = id;
    this.name = name;
    this.color = color;
    this.polygon = polygon;
  }

  // Геттеры и сеттеры
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public String getName() { return name; }
  public void setName(String name) { this.name = name; }

  public String getColor() { return color; }
  public void setColor(String color) { this.color = color; }

  public List<CoordinateData> getPolygon() { return polygon; }
  public void setPolygon(List<CoordinateData> polygon) { this.polygon = polygon; }
}