package com.example.InsulinCalc.model;

import jakarta.persistence.*;

@Entity
@Table(name = "ratio")
public class Ratio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "food_type", nullable = false, length = 50)
    private String foodType;

    @Column(name = "ratio", nullable = false)
    private Integer ratio;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFoodType() {
        return foodType;
    }

    public void setFoodType(String foodType) {
        this.foodType = foodType;
    }

    public Integer getRatio() {
        return ratio;
    }

    public void setRatio(Integer ratio) {
        this.ratio = ratio;
    }

}