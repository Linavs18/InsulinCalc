package com.example.InsulinCalc.dto;

import java.util.List;

public class RegisterRequest {

    private Long ratioId;
    private double glycemia;
    private List<Long> foodIds;

    // Getters and Setters
    public Long getRatioId() {
        return ratioId;
    }

    public void setRatioId(Long ratioId) {
        this.ratioId = ratioId;
    }

    public double getGlycemia() {
        return glycemia;
    }

    public void setGlycemia(double glycemia) {
        this.glycemia = glycemia;
    }

    public List<Long> getFoodIds() {
        return foodIds;
    }

    public void setFoodIds(List<Long> foodIds) {
        this.foodIds = foodIds;
    }
}
