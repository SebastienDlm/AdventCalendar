package fr.niastiik.AdventCalendar.Classes;

public class Annee {

    private int year;
    private Theme theme;

    public Annee(int year, Theme th){
        this.year = year;
        this.theme = th;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public Theme getTheme() {
        return theme;
    }

    public void setTheme(Theme theme) {
        this.theme = theme;
    }

    @Override 
    public String toString(){
        return "[" + this.year + "] " + this.theme;
    }
}