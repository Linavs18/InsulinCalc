package com.example.InsulinCalc.service;

public class InsulinCalcService {

    public double calcIA(double choTotal, int ratio) {
        return choTotal / ratio;
    }

    public double calcFC(double glicemia) {
        if (glicemia >= 70 && glicemia <= 100) return -1;
        else if (glicemia >= 140 && glicemia <= 200) return 2;
        else if (glicemia > 200 && glicemia <= 250) return 3;
        else if (glicemia > 250) return 4;
        return 0;
    }

    public double calcTotal(double ia, double fc) {
        return ia + fc;
    }
}
