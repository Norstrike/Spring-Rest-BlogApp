package com.spring.BlogApp.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "categoryid")
    private int categoryId;

    @Column(name = "categorytype", nullable = false, unique = true)
    private String categoryType;

    @OneToMany(mappedBy = "category", cascade = CascadeType.REMOVE)
    private List<Post> postList = new ArrayList<>();
}
