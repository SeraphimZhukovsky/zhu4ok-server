package ru.zhukovskytechnologies.zhu4ok.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "safe_zones")
public class SafeZone {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String name;

  @Column(nullable = false)
  private String color; // HEX цвет для карты (#00FF00)

  // Владелец зоны
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "user_id", nullable = false)
  private User owner;

  // Питомцы, для которых применяется зона
  @ManyToMany
  @JoinTable(
          name = "safe_zone_pets",
          joinColumns = @JoinColumn(name = "safe_zone_id"),
          inverseJoinColumns = @JoinColumn(name = "pet_id")
  )
  private List<Pet> pets = new ArrayList<>();

  // Координаты полигона зоны (храним как JSON в текстовом поле)
  @Column(columnDefinition = "TEXT")
  private String polygonCoordinates;

  // Конструкторы
  public SafeZone() {}

  public SafeZone(String name, String color, User owner) {
    this.name = name;
    this.color = color;
    this.owner = owner;
  }

  // Геттеры и сеттеры
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public String getName() { return name; }
  public void setName(String name) { this.name = name; }

  public String getColor() { return color; }
  public void setColor(String color) { this.color = color; }

  public User getOwner() { return owner; }
  public void setOwner(User owner) { this.owner = owner; }

  public List<Pet> getPets() { return pets; }
  public void setPets(List<Pet> pets) { this.pets = pets; }

  public String getPolygonCoordinates() { return polygonCoordinates; }
  public void setPolygonCoordinates(String polygonCoordinates) { this.polygonCoordinates = polygonCoordinates; }
}