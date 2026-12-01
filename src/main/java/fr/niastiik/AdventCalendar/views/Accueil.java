package fr.niastiik.AdventCalendar.views;

import java.time.Month;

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

    private static final Image BG_IMAGE = new Image(Accueil.class.getResourceAsStream("/img/" + Main.theme + "/Background.jpeg"));
    private static final Image OUVERTE_IMAGE = new Image(Accueil.class.getResourceAsStream("/img/" + Main.theme + "/cases/Ouverte.jpeg"));
    private static final Image[] CASE_IMAGES = new Image[24];
    static {
        for (int i = 0; i < 24; i++) {
            CASE_IMAGES[i] = new Image(
                Accueil.class.getResourceAsStream("/img/" + Main.theme + "/cases/" + (i + 1) + ".jpeg")
            );
        }
    }

    public Accueil(Main main){
        super();
        this.main = main;

        this.setCenter(this.center());
    }

    private GridPane center() {
        GridPane center = new GridPane();

        BackgroundImage backgroundImage = new BackgroundImage(
            BG_IMAGE, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER,
            new BackgroundSize(1.0, 1.0, true, true, false, true)
        );

        center.setAlignment(Pos.CENTER);
        center.setHgap(this.main.w / 48);
        center.setVgap(this.main.h / 32);
        center.setBackground(new Background(backgroundImage));

        for (int i = 0; i < 24; i++) {
            int num = i + 1;

            Jour jour = null;
            for (Jour j : Main.jours) {
                if (j.getNumero() == num && j.getAnnee().getYear() == Main.anneeActuel) {
                    jour = j;
                    break;
                }
            }

            Image img = jour.isOuverte() ? OUVERTE_IMAGE : CASE_IMAGES[i];

            ImageView imgView = new ImageView(img);
            imgView.setFitWidth(180);
            imgView.setFitHeight(180);
            imgView.setPreserveRatio(true);

            Button btn = new Button();
            btn.setGraphic(imgView);
            btn.setStyle("-fx-background-color: transparent; -fx-cursor: hand;");
            btn.setOnAction(new GestionJours(this.main, jour));

            if(Main.moisActuel != Month.DECEMBER || jour.getNumero() > Main.jourActuel){
                btn.setDisable(true);
            }

            int colonne = i % 6;
            int ligne = i / 6;
            center.add(btn, colonne, ligne);
        }
        return center;
    }

    public void update(){
        this.setCenter(this.center());
    }
}