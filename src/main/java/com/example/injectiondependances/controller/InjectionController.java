package com.example.injectiondependances.controller;

import com.example.injectiondependances.metier.Gestion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InjectionController {
    
    @Autowired
    private Gestion gestion;
    
    @GetMapping("/version1")
    public String version1() {
        return "Version 1: Instanciation statique - Voir la classe InstanciationStatique";
    }
    
    @GetMapping("/version2")
    public String version2() {
        return "Version 2: Instanciation dynamique - Voir la classe InstanciationDynamique";
    }
    
    @GetMapping("/version3")
    public String version3() {
        return "Version 3: Spring IoC avec XML - Voir la classe InstanciationXML";
    }
    
    @GetMapping("/version4")
    public double version4() {
        //Version 4: Spring IoC avec Annotations
        return gestion.calcul();
    }
}

