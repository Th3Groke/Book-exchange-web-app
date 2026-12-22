package com.se_ltd.bookExchange.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "shelves", uniqueConstraints = @UniqueConstraint(name = "uq_shelves_user_type", columnNames = {"user_id", "type"}))
public class Shelf {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false, length = 20)
    private ShelfType type;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "is_public", nullable = false)
    private boolean isPublic = false;

    @OneToMany(mappedBy = "shelf", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ShelfItem> items = new ArrayList<>();

    public Shelf() {}

    public Shelf(String name, ShelfType type, User user) {
        this.name = name;
        this.type = type;
        setUser(user);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ShelfType getType() {
        return type;
    }

    public void setType(ShelfType type) {
        this.type = type;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        if (this.user == user) {
            return;
        }

        User previousUser = this.user;
        this.user = user;

        if (previousUser != null) {
            previousUser.getShelves().remove(this);
        }
        if (user != null && !user.getShelves().contains(this)) {
            user.getShelves().add(this);
        }
    }

    public boolean isPublic() {
        return isPublic;
    }

    public void setPublic(boolean isPublic) {
        this.isPublic = isPublic;
    }

    public List<ShelfItem> getItems() {
        return items;
    }

    public void addItem(ShelfItem item) {
        if (!items.contains(item)) {
            items.add(item);
        }
        item.setShelf(this);
    }

    public void removeItem(ShelfItem item) {
        if (items.remove(item)) {
            item.setShelf(null);
        }
    }
}
