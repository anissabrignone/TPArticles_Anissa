package com.mycompany.tparticles;


import java.time.LocalDate;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author anissa
 */
public abstract class Article {
    protected String description;
    protected double PrixInitial;
    protected int NbExamplaires;
    
public Article (String description, double PrixInitial, int NbExamplaires){
    this.description = description;
    this.PrixInitial = PrixInitial;
    this.NbExamplaires = NbExamplaires;
}

public abstract String getNumero();

public boolean placerApres(Article autre){
    return this.getNumero().compareTo(autre.getNumero()) > 0; //CompareTo permet de comparer les chaines
}

public void ajouter (int qte) {
    this.NbExamplaires += qte;
}

public void retirer (int qte) {
    if (this.NbExamplaires >= qte) {
    this.NbExamplaires -= qte;} //VERIFIE que ca ne devient pas négatif
}



@Override
public String toString() {
    return description + " - Prix : " + PrixInitial + " € - Stock : " + NbExamplaires;
}


public String versFichier(){
    return description + ";" + PrixInitial + ";" + NbExamplaires;
}

public abstract double calculerPrix(LocalDate dateCourante);


}