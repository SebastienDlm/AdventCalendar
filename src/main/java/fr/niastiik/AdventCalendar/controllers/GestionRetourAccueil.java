package fr.niastiik.AdventCalendar.controllers;

import fr.niastiik.AdventCalendar.Main;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class GestionRetourAccueil implements EventHandler<ActionEvent> {

    private Main main;

    public GestionRetourAccueil(Main main){
        this.main = main;
    }

    @Override
    public void handle(ActionEvent e){
        this.main.retourAccueil();
    }
}