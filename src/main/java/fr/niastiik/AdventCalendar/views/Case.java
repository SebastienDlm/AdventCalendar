package fr.niastiik.AdventCalendar.views;

import fr.niastiik.AdventCalendar.Main;
import fr.niastiik.AdventCalendar.models.Jour;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

public class Case extends BorderPane{

    private Main main;
    private Jour jour;

    public Case(Main main, Jour j){
        super();
        this.main = main;
        this.jour = j;

        this.setTop(this.top());
    }

    private VBox top(){
        VBox top = new VBox();

        Image image = new Image(getClass().getResourceAsStream("/img/2026/Fond.jpeg"));
        BackgroundImage backgroundImage = new BackgroundImage(
            image, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER,
            new BackgroundSize(100, 100, true, true, false, true)
        );
        
        Button back = new Button("Back");

        top.getChildren().add(back);
        top.setBackground(new Background(backgroundImage));
        top.setPadding(new Insets(50));
        return top;
    }
}