package com.example.InsulinCalc.repository;

import com.example.InsulinCalc.model.Food;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface FoodRepository extends JpaRepository<Food, Long> {

}
