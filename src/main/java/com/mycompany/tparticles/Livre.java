package com.mycompany.tparticles;


import java.time.LocalDate;

public class Livre extends Article {
    protected String ISBN; 
    protected int NbPages;

    public Livre (String description, double PrixInitial, int NbExamplaires, String ISBN, int NbPages) {
        super(description, PrixInitial, NbExamplaires); 
        this.ISBN = ISBN;
        this.NbPages = NbPages;
    }

    @Override 
    public String getNumero() {
        return ISBN;
    }
    
    
    @Override
    public String toString () {
        return super.toString() + " - ISBN : " + ISBN + " - " + NbPages + " pages";
 
   }
    
  @Override
public String versFichier() {
    return "LIVRE;" + super.versFichier() + ";" + getNumero() + ";" + NbPages;
}  
@Override
public double calculerPrix(LocalDate dateCourante) {
    if (dateCourante != null && dateCourante.getMonthValue() == 4) return PrixInitial * 0.5;
    return PrixInitial;
}

}

