package com.mycompany.tparticles;


import java.time.LocalDate;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */



/**
 *
 * @author anissa
 */
public class TPArticles {

    public static void main(String[] args) {
    Livre l = new Livre ("Mon Livre 2025", 15, 10, "1234", 200);
    System.out.println(l.getNumero());
    System.out.println(l.toString());
    
    Manuel m = new Manuel ("Mon Livre 2025", 15, 10, "1234", 200, "JAVA", "annee 2");
    System.out.println(m.getNumero());
    System.out.println(m.toString());
    
    Magazine mg = new Magazine ("Mon magazine 2025", 4, 40, "5678","mensuel", LocalDate.parse("2025-11-28"));
    System.out.println(mg.getNumero());
    System.out.println(mg.toString());
       
    
    }
}
