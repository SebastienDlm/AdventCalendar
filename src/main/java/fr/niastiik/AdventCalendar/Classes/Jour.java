package fr.niastiik.AdventCalendar.Classes;

public class Jour {

    private int id;
    private int numero;
    private Annee annee;
    private Cadeau cadeau;
    private boolean ouverte;
    
    public Jour(int id, int num, Annee year, Cadeau kdo, boolean ouv){
        this.id = id;
        this.numero = num;
        this.annee = year;
        this.cadeau = kdo;
        this.ouverte = ouv;
    }

    public int getId() {
        return this.id;
    }

    public int getNumero() {
        return this.numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public Annee getAnnee() {
        return this.annee;
    }

    public void setAnnee(Annee annee) {
        this.annee = annee;
    }

    public Cadeau getCadeau() {
        return this.cadeau;
    }

    public void setCadeau(Cadeau cadeau) {
        this.cadeau = cadeau;
    }

    public boolean isOuverte() {
        return ouverte;
    }

    public void setOuverte(boolean ouverte) {
        this.ouverte = ouverte;
    }

    @Override
    public String toString(){
        return "[" + this.annee.getYear() + " - " + this.numero + "] " + this.cadeau;
    }
}