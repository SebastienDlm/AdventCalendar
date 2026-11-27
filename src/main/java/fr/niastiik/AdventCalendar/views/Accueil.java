package fr.niastiik.AdventCalendar.views;

import fr.niastiik.AdventCalendar.Main;
import fr.niastiik.AdventCalendar.controllers.GestionJours;
import fr.niastiik.AdventCalendar.models.Jour;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;

public class Accueil extends BorderPane{

    private final Main main;

    public Accueil(Main main){
        super();
        this.main = main;

        this.setCenter(this.center());
    }

    private GridPane center(){
        GridPane center = new GridPane();

        Image image = new Image(getClass().getResourceAsStream("/img/2026/Background.jpeg"));
        BackgroundImage backgroundImage = new BackgroundImage(
            image, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER,
            new BackgroundSize(100, 100, true, true, false, true)
        );

        center.setAlignment(Pos.CENTER);
        center.setHgap(this.main.w/48);
        center.setVgap(this.main.h/32);
        center.setBackground(new Background(backgroundImage));

        for (int i = 0; i < 24; i++){
            int num = i + 1;

            Jour jour = null;
            for (Jour j : Main.jours) {
                if(j.getNumero() == num){
                    jour = j;
                    break;
                }
            }

            Image img = null;
            if(jour.isOuverte() == false){
                img = new Image(getClass().getResourceAsStream("/img/2026/cases/" + num + ".jpeg"));
            } else {
                img = new Image(getClass().getResourceAsStream("/img/2026/cases/Ouverte.jpeg"));
            }
            ImageView imgView = new ImageView(img);
            imgView.setFitWidth(180);
            imgView.setFitHeight(180);
            imgView.setPreserveRatio(true);

            Button btn = new Button();
            btn.setGraphic(imgView);
            btn.setStyle("-fx-background-color: transparent;");
            btn.setOnAction(new GestionJours(this.main, jour));

            // if(Main.moisActuel == Month.DECEMBER && Main.jourActuel < jourActuel){
            //     btn.setDisable(true);
            // }

            int colonne = i % 6;
            int ligne = i / 6;
            center.add(btn, colonne, ligne);
        }
        return center;
    }
}