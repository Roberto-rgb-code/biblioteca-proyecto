package com.library.model;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "libraries")
public class Library implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(length = 150)
    private String location;

    public Library() {}

    public Library(String name, String location) {
        this.name = name;
        this.location = location;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    @Override
    public String toString() {
        return "Library{" + "id=" + id + ", name='" + name + '\'' + ", location='" + location + '\'' + '}';
    }
}
