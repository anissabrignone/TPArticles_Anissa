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
public class Etablissement {
 
    private String NomBoutique;
    private Article[] articles;
    private BonDepot[] bons;
    private int nbArticles;
    private int nbBons;
 
    public Etablissement(String NomBoutique, int maxArticles, int maxBons) {
        this.NomBoutique = NomBoutique;
        this.articles = new Article[maxArticles];
        this.bons = new BonDepot[maxBons];
        this.nbArticles = 0;
        this.nbBons = 0;
    }
 
    

    
    @Override
    public String toString() {
        String s = "Etablissement : " + NomBoutique + "\n";
 
        s += "Articles disponibles (" + nbArticles + ") :\n";
        for (int i = 0; i < nbArticles; i++) {
            s += "  - " + articles[i] + "\n";
        }
 
        s += "Bons de dépôt émis (" + nbBons + ") :\n";
        for (int i = 0; i < nbBons; i++) {
            s += "  - " + bons[i] + "\n";
        }
 
        return s;
    }
    
public void insererTrie(Article a) {
    int i = nbArticles - 1;
    while(i>= 0 && a.placerApres(articles[i])){
        articles [i+1] = a;
        nbArticles ++;
       
    }
}



public void AjouterLivre (String description, double prix, int stock, String ISBN, int pages){
    insererTrie(new Livre(description, prix, stock, ISBN, pages));
    
}
        
public void AjouterManuel(String description, double prix, int stock, String ISBN, int pages, String matiere, String niveau){
    insererTrie(new Manuel(description, prix, stock, ISBN, pages, matiere, niveau));
}
        
        
public void AjouterMagazine (String description, double prix, int stock, String ISSN, String periodicite, String date){
        LocalDate d = java.time.LocalDate.parse(date);
    insererTrie (new Magazine(description, prix, stock, ISSN, periodicite, d));
}
        
      

public Article rechercher(String numero) {
    for (int i =  0; i < nbArticles; i++){
        if(articles[i].getNumero().equals(numero)){
            return articles[i];
        }
    }
    return null;
}

public void ajouter(String numero ,int qte){
    Article a= rechercher(numero);
    if (a != null) a.ajouter(qte);
    else System.out.println("Article introuvable");
    
}

public void retirer (String numero, int qte){
    Article a = rechercher(numero);
    if (a!= null) a.retirer(qte);
    else System.out.println("Article introuvable");
}

public void lister() {
    Article[] t = new Article[nbArticles];
    for (int i = 0; i < nbArticles; i++) t[i] = articles[i];

    for (int i = 0; i < nbArticles - 1; i++) {
        int min = i;
        for (int j = i + 1; j < nbArticles; j++) {
            if (t[j].NbExamplaires < t[min].NbExamplaires) min = j;
        }
        Article tmp = t[i];
        t[i] = t[min];
        t[min] = tmp;
    }

    LocalDate d = LocalDate.now();
    for (int i = 0; i < nbArticles; i++) {
        System.out.println(t[i] + " - Prix courant : " + t[i].calculerPrix(d) + " €");
    }
}
public void lister(String telephone) {
    for (int i = 0; i < nbBons - 1; i++) {
        for (int j = 0; j < nbBons - 1 - i; j++) {
            if (bons[j].getDateDepot().isAfter(bons[j + 1].getDateDepot())) {
                BonDepot tmp = bons[j];
                bons[j] = bons[j + 1];
                bons[j + 1] = tmp;
            }
        }
    }

    for (int i = 0; i < nbBons; i++) {
        if (bons[i].getTelephone().equals(telephone)) {
            System.out.println(bons[i]);
        }
    }
}
public void lister(String numero, LocalDate debut, LocalDate fin) {
    for (int i = 0; i < nbBons - 1; i++) {
        for (int j = 0; j < nbBons - 1 - i; j++) {
            if (bons[j].getDateDepot().isAfter(bons[j + 1].getDateDepot())) {
                BonDepot tmp = bons[j];
                bons[j] = bons[j + 1];
                bons[j + 1] = tmp;
            }
        }
    }

    for (int i = 0; i < nbBons; i++) {
        LocalDate d = bons[i].getDateDepot();
        if ((d.isAfter(debut) || d.equals(debut)) && (d.isBefore(fin) || d.equals(fin)) && bons[i].concerne(numero)) {
            System.out.println(bons[i]);
        }
    }
}
public void versFichierDepots(String nomF) throws java.io.IOException {
    java.io.FileWriter fw = new java.io.FileWriter(nomF, false);
    for (int i = 0; i < nbBons; i++) {
        fw.write(bons[i].versFichier());
        if (i < nbBons - 1) fw.write(System.lineSeparator());
        if (i < nbBons - 1) fw.write(System.lineSeparator());
    }
    fw.close();
}

public void depuisFichierDepots(String nomF, int maxLignesParBon) throws java.io.IOException {
    java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(nomF));
    String lig;

    nbBons = 0;

    while ((lig = br.readLine()) != null) {
        lig = lig.trim();
        if (lig.isEmpty()) continue;

        String[] h = lig.split(";");
        int num = Integer.parseInt(h[0].trim());
        String tel = h[1].trim();
        java.time.LocalDate date = java.time.LocalDate.parse(h[2].trim());
        int n = Integer.parseInt(h[3].trim());

        BonDepot b = new BonDepot(tel, maxLignesParBon);

        for (int k = 0; k < n; k++) {
            String l2 = br.readLine().trim();
            String[] p = l2.split(";");
            int qte = Integer.parseInt(p[0].trim());
            String numero = p[1].trim();

            b.ajouterLigne(numero, qte);
        }

        if (nbBons < bons.length) {
            bons[nbBons] = b;
            nbBons++;
        }
    }

    br.close();
}

}
