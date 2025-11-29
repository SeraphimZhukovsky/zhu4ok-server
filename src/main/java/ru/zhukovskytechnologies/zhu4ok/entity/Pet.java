package ru.zhukovskytechnologies.zhu4ok.entity;

import jakarta.persistence.*;

import javax.xml.stream.Location;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pets")
public class Pet {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String name;

  @Column(name = "avatar_url")
  private String avatarUrl;

  // Владелец
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "user_id", nullable = false)
  private User owner;

  // Трекер
  @OneToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "tracker_id")
  private Tracker tracker;

  // История локаций
  @OneToMany(mappedBy = "pet", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  private List<PetLocation> locations = new ArrayList<>();

  // Конструкторы
  public Pet() {}

  public Pet(String name, User owner) {
    this.name = name;
    this.owner = owner;
  }

  // Геттеры и сеттеры
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public String getName() { return name; }
  public void setName(String name) { this.name = name; }

  public String getAvatarUrl() { return avatarUrl; }
  public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }

  public User getOwner() { return owner; }
  public void setOwner(User owner) { this.owner = owner; }

  public Tracker getTracker() { return tracker; }
  public void setTracker(Tracker tracker) { this.tracker = tracker; }

  public List<PetLocation> getLocations() { return locations; }
  public void setLocations(List<PetLocation> locations) { this.locations = locations; }
}