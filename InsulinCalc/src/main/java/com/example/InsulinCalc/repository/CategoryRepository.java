package com.example.InsulinCalc.repository;

import com.example.InsulinCalc.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
