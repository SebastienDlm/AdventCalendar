package fr.niastiik.AdventCalendar.controllers;

import fr.niastiik.AdventCalendar.Main;
import fr.niastiik.AdventCalendar.models.Jour;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class GestionJours implements EventHandler<ActionEvent> {

    private Main main;
    private Jour jour;

    public GestionJours(Main main, Jour j){
        this.main = main;
        this.jour = j;
    }
    
    @Override
    public void handle(ActionEvent e){
        this.jour.setOuverte(true);
        this.main.openCase(jour);
    }
}