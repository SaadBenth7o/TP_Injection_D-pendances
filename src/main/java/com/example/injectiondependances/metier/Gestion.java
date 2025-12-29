package com.example.injectiondependances.metier;

import com.example.injectiondependances.dao.ICalcul;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class Gestion implements IGestion {
    //couplage faible
    @Autowired
    @Qualifier("calculV1")
    private ICalcul cal;
    
    @Override
    public double calcul() {
        double d = cal.getValue();
        double resultat = d * 10;
        return resultat;
    }
    
    public void setCal(ICalcul c) {
        this.cal = c;
    }
}
