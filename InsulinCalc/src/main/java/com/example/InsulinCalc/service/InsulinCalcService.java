package com.example.InsulinCalc.service;

import org.springframework.stereotype.Service;

@Service
public class InsulinCalcService {

    public double calculateIa(double totalCho, int ratio) {
        return totalCho / ratio;
    }

    public double calculateCf(double glycemia) {
        if (glycemia >= 70 && glycemia <= 100) return -1;
        else if (glycemia >= 140 && glycemia <= 200) return 2;
        else if (glycemia > 200 && glycemia <= 250) return 3;
        else if (glycemia > 250) return 4;
        return 0;
    }

    public double calculateTotal(double ia, double cf) {
        return ia + cf;
    }
}
