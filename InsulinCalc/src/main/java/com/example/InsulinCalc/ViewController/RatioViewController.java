package com.example.InsulinCalc.ViewController;

import com.example.InsulinCalc.model.Ratio;
import com.example.InsulinCalc.repository.RatioRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ratios")
public class RatioViewController {

    private final RatioRepository ratioRepository;

    public RatioViewController(RatioRepository ratioRepository) {
        this.ratioRepository = ratioRepository;
    }

    @GetMapping
    public String getAllRatios(Model model) {
        model.addAttribute("ratios", ratioRepository.findAll());
        return "ratios/list"; // → templates/ratios/list.html
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("ratio", new Ratio());
        return "ratios/form";
    }

    @PostMapping
    public String createRatio(@ModelAttribute Ratio ratio) {
        ratioRepository.save(ratio);
        return "redirect:/ratios";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Ratio ratio = ratioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ratio not found"));
        model.addAttribute("ratio", ratio);
        return "ratios/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteRatio(@PathVariable Long id) {
        ratioRepository.deleteById(id);
        return "redirect:/ratios";
    }
}
