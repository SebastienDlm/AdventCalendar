package fr.niastiik.AdventCalendar.Classes;

public class Theme {

    private int id;
    private String nom;

    public Theme(int id, String nom){
        this.id = id;
        this.nom = nom;
    }

    public int getId(){
        return this.id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    @Override
    public String toString(){
        return this.nom;
    }
}