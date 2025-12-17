package com.mycompany.tparticles;

import java.time.LocalDate;

public class Magazine extends Article {
    private String ISSN;
    private String periodicite;
    private LocalDate datePublication;

    public Magazine (String description, double PrixInitial, int NbExamplaires, String ISSN, String periodicite, LocalDate datePublication){
        super(description, PrixInitial, NbExamplaires);
        this.ISSN = ISSN;
        this.periodicite = periodicite;
        this.datePublication = datePublication;
    } 

    @Override
    public String getNumero() {
        return ISSN;
    }

    @Override
    public String toString() {
        return super.toString() + " - ISSN : " + ISSN + " - " + periodicite + " - Publié le : " + datePublication;
    }
    @Override
public String versFichier() {
    return "MAGAZINE;" + super.versFichier() + ";" + getNumero() + ";" +
           periodicite + ";" + datePublication;
}
@Override
public double calculerPrix(LocalDate dateCourante) {
    if (dateCourante == null) return PrixInitial;

    double prix = PrixInitial;

    if (periodicite.equalsIgnoreCase("hebdomadaire")) {
        long w = java.time.temporal.ChronoUnit.WEEKS.between(datePublication, dateCourante);
        if (w > 4) prix *= 0.25;
        else if (w > 2) prix *= 0.5;
    } else if (periodicite.equalsIgnoreCase("mensuel")) {
        long m = java.time.temporal.ChronoUnit.MONTHS.between(datePublication, dateCourante);
        if (m > 4) prix *= 0.25;
        else if (m > 2) prix *= 0.5;
    } else if (periodicite.equalsIgnoreCase("trimestriel")) {
        long m = java.time.temporal.ChronoUnit.MONTHS.between(datePublication, dateCourante);
        long t = m / 3;
        if (t > 4) prix *= 0.25;
        else if (t > 2) prix *= 0.5;
    }

    return prix;
}

} 