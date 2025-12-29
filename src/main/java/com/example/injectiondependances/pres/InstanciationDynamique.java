package com.example.injectiondependances.pres;

import com.example.injectiondependances.dao.CalculV2;
import com.example.injectiondependances.metier.Gestion;

public class InstanciationDynamique {
    public static void main(String[] args) throws Exception {
        //injection des dépendances par instanciation dynamique
        Gestion gestion = new Gestion();
        String className = "com.example.injectiondependances.dao.CalculV2";
        Class<?> clazz = Class.forName(className);
        Object obj = clazz.getDeclaredConstructor().newInstance();
        CalculV2 cal = (CalculV2) obj;
        gestion.setCal(cal);
        System.out.println(gestion.calcul());
    }
}

