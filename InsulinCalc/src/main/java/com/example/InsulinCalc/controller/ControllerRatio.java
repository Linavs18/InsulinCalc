package com.example.InsulinCalc.controller;

import com.example.InsulinCalc.model.Ratio;
import com.example.InsulinCalc.repository.RatioRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public class ControllerRatio {
    private final RatioRepository ratioRepository;

    public ControllerRatio(RatioRepository ratioRepository) {
        this.ratioRepository = ratioRepository;
    }

    @GetMapping
    public List<Ratio> getAllRatios() {
        return ratioRepository.findAll();
    }

    @GetMapping("/{id}")
    public Ratio getRatioById(@PathVariable Long id) {
        return ratioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ratio not found"));
    }

    @PostMapping
    public Ratio createRatio(@RequestBody Ratio ratio) {
        return ratioRepository.save(ratio);
    }

    @PutMapping("/{id}")
    public Ratio updateRatio(@PathVariable Long id, @RequestBody Ratio updatedRatio) {
        Ratio ratio = ratioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ratio not found"));
        ratio.setFoodType(updatedRatio.getFoodType());
        ratio.setRatio(updatedRatio.getRatio());
        return ratioRepository.save(ratio);
    }

    @DeleteMapping("/{id}")
    public void deleteRatio(@PathVariable Long id) {
        ratioRepository.deleteById(id);
    }
}
