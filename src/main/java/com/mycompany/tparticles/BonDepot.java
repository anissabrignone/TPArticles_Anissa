package com.mycompany.tparticles;

import java.time.LocalDate;

public class BonDepot {
    private static int compteur = 0; 

    private int numeroBon;
    private String telephone;
    private LocalDate dateDepot;
    private int nbLignes;

    private LigneDepot[] lignes; 

    public BonDepot (String telephone, int maxArticles) {
        this.numeroBon = compteur ++; 

        this.telephone = telephone;
        this.dateDepot = LocalDate.now();
        this.lignes = new LigneDepot[maxArticles];
        this.nbLignes = 0;

    }
    public String versFichier() {
    String s = numeroBon + ";" + telephone + ";" + dateDepot + ";" + nbLignes;

    for (int i = 0; i < nbLignes; i++) {
        s += "\n" + lignes[i].versFichier();
    }

    return s;
}
    public BonDepot(int numeroBon, String telephone, LocalDate dateDepot, int maxArticles) {
    this.numeroBon = numeroBon;
    this.telephone = telephone;
    this.dateDepot = dateDepot;
    this.lignes = new LigneDepot[maxArticles];
    this.nbLignes = 0;
    if (numeroBon >= compteur) compteur = numeroBon + 1;
}

public int getNumeroBon() { return numeroBon; }
public String getTelephone() { return telephone; }
public LocalDate getDateDepot() { return dateDepot; }
public int getNbLignes() { return nbLignes; }

public void ajouterLigne(String numero, int quantite) {
    if (nbLignes < lignes.length) {
        lignes[nbLignes] = new LigneDepot(numero, quantite);
        nbLignes++;
    }
}

public boolean concerne(String numero) {
    for (int i = 0; i < nbLignes; i++) {
        if (lignes[i].getNumero().equals(numero)) return true;
    }
    return false;
}

@Override
public String toString() {
    String s = "BonDepot n°" + numeroBon + " - " + telephone + " - " + dateDepot + " - " + nbLignes + " ligne(s)";
    for (int i = 0; i < nbLignes; i++) s += "\n  " + lignes[i];
    return s;
}

}

