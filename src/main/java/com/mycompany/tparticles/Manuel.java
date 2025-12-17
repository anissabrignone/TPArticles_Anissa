package com.mycompany.tparticles;

public class Manuel extends Livre {
    private String matiere;
    private String niveau;

    public Manuel (String description, double PrixInitial, int NbExamplaires, String ISBN, int NbPages, String matiere, String niveau) {
        super(description, PrixInitial, NbExamplaires, ISBN, NbPages);

        this.matiere = matiere; 
        this.niveau = niveau;
    }

    @Override
    public String toString() {

        return super.toString() + " - matière : " + matiere + " - Niveau : " + niveau;
    }
    @Override
public String versFichier() {
    return "MANUEL;" + super.versFichier() + ";" + getNumero() + ";" +
           matiere + ";" + niveau;
}
}