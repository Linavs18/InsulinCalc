package com.example.InsulinCalc.ViewController;

import com.example.InsulinCalc.dto.RegisterRequest;
import com.example.InsulinCalc.model.Food;
import com.example.InsulinCalc.model.Ratio;
import com.example.InsulinCalc.model.Register;
import com.example.InsulinCalc.repository.FoodRepository;
import com.example.InsulinCalc.repository.RatioRepository;
import com.example.InsulinCalc.repository.RegisterRepository;
import com.example.InsulinCalc.service.InsulinCalcService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/registers")
public class RegisterViewController {
    private final RegisterRepository registerRepository;
    private final RatioRepository ratioRepository;
    private final FoodRepository foodRepository;
    private final InsulinCalcService insulinCalcService;

    public RegisterViewController(RegisterRepository registerRepository,
                                  RatioRepository ratioRepository,
                                  FoodRepository foodRepository, InsulinCalcService insulinCalcService) {
        this.registerRepository = registerRepository;
        this.ratioRepository = ratioRepository;
        this.foodRepository = foodRepository;
        this.insulinCalcService = insulinCalcService;
    }

    @GetMapping
    public String getAllRegisters(Model model) {
        model.addAttribute("registers", registerRepository.findAll());
        return "registers/list"; // → templates/registers/list.html
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("register", new Register());
        model.addAttribute("ratios", ratioRepository.findAll());
        model.addAttribute("foods", foodRepository.findAll());
        return "registers/form";
    }

    @PostMapping
    public String createRegister(@ModelAttribute RegisterRequest request, RedirectAttributes redirectAttributes) {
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

        registerRepository.save(register);
        redirectAttributes.addFlashAttribute("successMessage", "Calculation saved!");

        return "redirect:/registers";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Register register = registerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Register not found"));
        redirectAttributes.addFlashAttribute("successMessage", "Food saved successfully!");
        model.addAttribute("register", register);
        model.addAttribute("ratios", ratioRepository.findAll());
        model.addAttribute("foods", foodRepository.findAll());
        return "registers/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteRegister(@PathVariable Long id) {
        registerRepository.deleteById(id);
        return "redirect:/registers";
    }
}
