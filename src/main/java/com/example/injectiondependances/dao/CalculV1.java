package com.example.injectiondependances.dao;

import org.springframework.stereotype.Component;

@Component("calculV1")
public class CalculV1 implements ICalcul {
    @Override
    public double getValue() {
        double d = 100;
        return d;
    }
}
