package ru.zhukovskytechnologies.zhu4ok.dto;

import java.util.List;

public class MapDataResponse {
  private List<PetMapData> pets;
  private List<SafeZoneData> safeZones;

  // Конструкторы
  public MapDataResponse() {}

  public MapDataResponse(List<PetMapData> pets, List<SafeZoneData> safeZones) {
    this.pets = pets;
    this.safeZones = safeZones;
  }

  // Геттеры и сеттеры
  public List<PetMapData> getPets() { return pets; }
  public void setPets(List<PetMapData> pets) { this.pets = pets; }

  public List<SafeZoneData> getSafeZones() { return safeZones; }
  public void setSafeZones(List<SafeZoneData> safeZones) { this.safeZones = safeZones; }
}