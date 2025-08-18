package com.example.InsulinCalc.ViewController;

import com.example.InsulinCalc.model.Food;
import com.example.InsulinCalc.repository.CategoryRepository;
import com.example.InsulinCalc.repository.FoodRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/foods")
public class FoodViewController {

    private final FoodRepository foodRepository;
    private final CategoryRepository categoryRepository;

    public FoodViewController(FoodRepository foodRepository, CategoryRepository categoryRepository) {
        this.foodRepository = foodRepository;
        this.categoryRepository = categoryRepository;
    }

    // Mostrar lista de alimentos
    @GetMapping
    public String getAllFoods(Model model) {
        model.addAttribute("foods", foodRepository.findAll());
        return "foods/list"; // → templates/foods/list.html
    }

    // Mostrar formulario para crear alimento
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("food", new Food());
        model.addAttribute("categories", categoryRepository.findAll());
        return "foods/form"; // → templates/foods/form.html
    }

    // Guardar alimento nuevo
    @PostMapping
    public String createFood(@ModelAttribute Food food) {
        foodRepository.save(food);
        return "redirect:/foods";
    }

    // Mostrar formulario para editar alimento
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Food food = foodRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Food not found"));
        model.addAttribute("food", food);
        model.addAttribute("categories", categoryRepository.findAll());
        return "foods/form";
    }

    // Eliminar alimento
    @GetMapping("/delete/{id}")
    public String deleteFood(@PathVariable Long id) {
        foodRepository.deleteById(id);
        return "redirect:/foods";
    }
}
