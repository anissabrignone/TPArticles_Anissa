package com.mycompany.tparticles;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author anissa
 */
public class LigneDepot {
    private String numero;
    private int quantite;
    
    private LigneDepot[]lignes;
    private int nbLignes;
    
    public LigneDepot(String numero, int quantite) {
        this.numero = numero;
        this.quantite = quantite;
    }
    
 @Override
 public String toString() {
     return numero + " : " + quantite + " ex.";

 }
 /*
 public void ajouterLigne (String numero, int quantite){
     if (nbLignes < ligne )
 }
 */  

public String versFichier() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    public String getNumero() { return numero; }
public int getQuantite() { return quantite; }




}
