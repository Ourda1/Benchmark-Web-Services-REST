package com.example.TP6_JAX_RS.repositories;

import com.example.TP6_JAX_RS.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
