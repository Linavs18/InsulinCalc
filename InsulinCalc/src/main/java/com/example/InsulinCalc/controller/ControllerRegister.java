package com.example.InsulinCalc.controller;

import com.example.InsulinCalc.dto.RegisterRequest;
import com.example.InsulinCalc.model.Food;
import com.example.InsulinCalc.model.Ratio;
import com.example.InsulinCalc.model.Register;
import com.example.InsulinCalc.repository.FoodRepository;
import com.example.InsulinCalc.repository.RatioRepository;
import com.example.InsulinCalc.repository.RegisterRepository;
import com.example.InsulinCalc.service.InsulinCalcService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/registers")
public class ControllerRegister {

    private final RegisterRepository registerRepository;
    private final FoodRepository foodRepository;
    private final RatioRepository ratioRepository;
    private final InsulinCalcService insulinCalcService;

    public ControllerRegister(RegisterRepository registerRepository,
                              FoodRepository foodRepository,
                              RatioRepository ratioRepository,
                              InsulinCalcService insulinCalcService) {
        this.registerRepository = registerRepository;
        this.foodRepository = foodRepository;
        this.ratioRepository = ratioRepository;
        this.insulinCalcService = insulinCalcService;
    }

    @GetMapping
    public List<Register> getAllRegisters() {
        return registerRepository.findAll();
    }

    @GetMapping("/{id}")
    public Register getRegisterById(@PathVariable Long id) {
        return registerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Register not found"));
    }

    @PostMapping
    public Register createRegister(@RequestBody RegisterRequest request) {
        // Find ratio
        Ratio ratio = ratioRepository.findById(request.getRatioId())
                .orElseThrow(() -> new RuntimeException("Ratio not found"));

        // Calculate total CHO
        double totalCho = request.getFoodIds().stream()
                .map(foodRepository::findById)
                .filter(Optional::isPresent)
                .mapToDouble(f -> f.get().getGramsCarbs())
                .sum();

        // Calculations
        double ia = insulinCalcService.calculateIa(totalCho, ratio.getRatio());
        double cf = insulinCalcService.calculateCf(request.getGlycemia());
        double totalInsulin = insulinCalcService.calculateTotal(ia, cf);

        // Save register
        Register register = new Register();
        register.setDate(LocalDateTime.now());
        register.setRatio(ratio);
        register.setIa(ia);
        register.setFc(cf);
        register.setTotalInsulin(totalInsulin);

        List<Food> foods = foodRepository.findAllById(request.getFoodIds());
        register.setFoods(foods);

        return registerRepository.save(register);
    }
}
