package com.ctos.dummy.library.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "library")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Library {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer libraryId;
    @Column(name = "library_name")
    private String libraryName;
    @OneToMany(mappedBy = "library", cascade = CascadeType.ALL)
    private List<Aisle> aisles = new ArrayList<>();

    public void addAisle(Aisle aisle) {
        aisles.add(aisle);
        aisle.setLibrary(this);
    }

    public void removeAisle(Aisle aisle) {
        aisles.remove(aisle);
        aisle.setLibrary(null);
    }
}
