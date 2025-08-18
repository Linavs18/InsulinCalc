package com.example.InsulinCalc.controller;


import com.example.InsulinCalc.model.Food;
import com.example.InsulinCalc.repository.FoodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/foods")
public class ControllerFood {

    private final FoodRepository foodRepository;


    public ControllerFood(FoodRepository foodRepository) {
        this.foodRepository = foodRepository;
    }

    @GetMapping
    public List<Food> getAllFoods() {
        return foodRepository.findAll();
    }

    @GetMapping("/{id}")
    public Food getFoodById(@PathVariable Long id) {
        return foodRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Food not found with id " + id));
    }

    @PostMapping
    public Food createFood(@RequestBody Food food) {
        return foodRepository.save(food);
    }

    @PutMapping("/{id}")
    public Food updateFood(@PathVariable Long id, @RequestBody Food foodDetails) {
        Food food = foodRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Food not found with id " + id));

        food.setName(foodDetails.getName());
        food.setPortion(foodDetails.getPortion());
        food.setWeightGrams(foodDetails.getWeightGrams());
        food.setGramsCarbs(foodDetails.getGramsCarbs());
        food.setCategory(foodDetails.getCategory());

        return foodRepository.save(food);
    }

    @DeleteMapping("/{id}")
    public void deleteFood(@PathVariable Long id) {
        foodRepository.deleteById(id);
    }
}
