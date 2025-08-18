package com.example.InsulinCalc.model;

import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "register")
public class Register {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "date", nullable = false)
    private LocalDateTime date;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "ratio_id", nullable = false)
    private Ratio ratio;

    @Column(name = "fc", nullable = false)
    private Double fc;

    @Column(name = "ia", nullable = false)
    private Double ia;

    @Column(name = "it", nullable = false)
    private Double totalInsulin;

    @ManyToMany
    @JoinTable(
            name = "register_food",
            joinColumns = @JoinColumn(name = "register_id"),
            inverseJoinColumns = @JoinColumn(name = "food_id")
    )
    private List<Food> foods;

    // --- Getters and Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDateTime getDate() {
        return date;
    }
    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public Ratio getRatio() { return ratio; }
    public void setRatio(Ratio ratio) { this.ratio = ratio; }

    public Double getFc() { return fc; }
    public void setFc(Double fc) { this.fc = fc; }

    public Double getIa() { return ia; }
    public void setIa(Double ia) { this.ia = ia; }

    public Double getTotalInsulin() { return totalInsulin; }
    public void setTotalInsulin(Double totalInsulin) { this.totalInsulin = totalInsulin; }

    public List<Food> getFoods() { return foods; }
    public void setFoods(List<Food> foods) { this.foods = foods; }

}