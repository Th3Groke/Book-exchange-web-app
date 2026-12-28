package com.se_ltd.bookExchange.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
public class User {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column private String username;

  @Column(nullable = false, unique = true)
  private String email;

  @Column(name = "phone_number")
  private String phoneNumber;

  @Column(name = "password_hash", nullable = false)
  private String passwordHash;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private UserRole role = UserRole.USER;

  @Column(name = "created_at", nullable = false, updatable = false)
  private Instant createdAt = Instant.now();

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private AccountStatus status = AccountStatus.ACTIVE;

  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<Shelf> shelves = new ArrayList<>();

  public User() {}

  public User(String email, String passwordHash) {
    this.email = email;
    this.passwordHash = passwordHash;
  }

  public Long getId() {
    return id;
  }

  public String getUsername() {
    return username;
  }

  public void setUsername(String newUsername) {
    this.username = newUsername;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String newEmail) {
    this.email = newEmail;
  }

  public String getPhoneNumber() {
    return phoneNumber;
  }

  public void setPhoneNumber(String newPhoneNumber) {
    this.phoneNumber = newPhoneNumber;
  }

  public String getPasswordHash() {
    return passwordHash;
  }

  public void setPasswordHash(String newPasswordHash) {
    this.passwordHash = newPasswordHash;
  }

  public UserRole getUserRole() {
    return role;
  }

  public void setUserRole(UserRole newUserRole) {
    this.role = newUserRole;
  }

  public AccountStatus getAccountStatus() {
    return status;
  }

  public void setAccountStatus(AccountStatus newAccountStatus) {
    this.status = newAccountStatus;
  }

  public Instant getAccountCreationDate() {
    return createdAt;
  }

  public List<Shelf> getShelves() {
    return shelves;
  }

  public void addShelf(Shelf shelf) {
    shelf.setUser(this);
  }

  public void removeShelf(Shelf shelf) {
    if (shelves.remove(shelf)) {
      shelf.setUser(null);
    }
  }
}
