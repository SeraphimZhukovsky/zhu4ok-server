package ru.zhukovskytechnologies.zhu4ok.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
public class User {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank
  @Size(min = 3, max = 50)
  @Column(unique = true, nullable = false)
  private String username;

  @NotBlank
  @Size(min = 6)
  @Column(nullable = false)
  private String password;

  @Email
  @Column(unique = true)
  private String email;

  @Column(name = "created_at")
  private LocalDateTime createdAt;

  // Связи
  @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  private List<Pet> pets = new ArrayList<>();

  @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  private List<SafeZone> safeZones = new ArrayList<>();

  // Конструкторы
  public User() {
    this.createdAt = LocalDateTime.now();
  }

  public User(String username, String password, String email) {
    this();
    this.username = username;
    this.password = password;
    this.email = email;
  }

  // Геттеры и сеттеры
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public String getUsername() { return username; }
  public void setUsername(String username) { this.username = username; }

  public String getPassword() { return password; }
  public void setPassword(String password) { this.password = password; }

  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }

  public LocalDateTime getCreatedAt() { return createdAt; }
  public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

  public List<Pet> getPets() { return pets; }
  public void setPets(List<Pet> pets) { this.pets = pets; }

  public List<SafeZone> getSafeZones() { return safeZones; }
  public void setSafeZones(List<SafeZone> safeZones) { this.safeZones = safeZones; }
}