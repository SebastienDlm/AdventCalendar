package fr.niastiik.AdventCalendar.views;

import fr.niastiik.AdventCalendar.Main;
import fr.niastiik.AdventCalendar.models.Jour;
import javafx.scene.layout.BorderPane;

public class Case extends BorderPane{

    private Main main;
    private Jour jour;

    public Case(Main main, Jour j){
        this.main = main;
        this.jour = j;
    } 
}