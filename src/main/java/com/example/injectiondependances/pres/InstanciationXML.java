package com.example.injectiondependances.pres;

import com.example.injectiondependances.metier.Gestion;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class InstanciationXML {
    public static void main(String[] args) throws Exception {
        //injection des dépendances par Spring IoC - Version XML
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        Gestion gestion = (Gestion) context.getBean("gestion");
        System.out.println(gestion.calcul());
    }
}

