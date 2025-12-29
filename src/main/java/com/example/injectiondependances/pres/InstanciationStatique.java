package com.example.injectiondependances.pres;

import com.example.injectiondependances.dao.CalculV1;
import com.example.injectiondependances.metier.Gestion;

public class InstanciationStatique {
    public static void main(String[] args) throws Exception {
        //injection des dépendances par instanciation statique
        Gestion gestion = new Gestion();
        CalculV1 cal = new CalculV1();
        gestion.setCal(cal);
        System.out.println(gestion.calcul());
    }
}

