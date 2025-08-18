package com.example.InsulinCalc.ViewController;

import com.example.InsulinCalc.model.Register;
import com.example.InsulinCalc.repository.FoodRepository;
import com.example.InsulinCalc.repository.RatioRepository;
import com.example.InsulinCalc.repository.RegisterRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/registers")
public class RegisterViewController {
    private final RegisterRepository registerRepository;
    private final RatioRepository ratioRepository;
    private final FoodRepository foodRepository;

    public RegisterViewController(RegisterRepository registerRepository,
                                  RatioRepository ratioRepository,
                                  FoodRepository foodRepository) {
        this.registerRepository = registerRepository;
        this.ratioRepository = ratioRepository;
        this.foodRepository = foodRepository;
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
    public String createRegister(@ModelAttribute Register register) {
        registerRepository.save(register);
        return "redirect:/registers";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Register register = registerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Register not found"));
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
