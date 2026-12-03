package fr.niastiik.AdventCalendar.views;

import java.util.List;

import fr.niastiik.AdventCalendar.Main;
import fr.niastiik.AdventCalendar.controllers.GestionRetourAccueil;
import fr.niastiik.AdventCalendar.models.Jour;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

public class Case extends BorderPane {

    private static final Image FOND_IMAGE = new Image(Case.class.getResourceAsStream("/img/" + Main.theme + "/Fond.jpeg"));
    private static final Image RETOUR_IMAGE = new Image(Case.class.getResourceAsStream("/img/" + Main.theme + "/Retour.png"));

    private static final Image FOND_CADEAU = new Image(Case.class.getResourceAsStream("/img/" + Main.theme + "/Fond_Cadeau.jpeg"));

    private Main main;
    private Jour jour;

    public Case(Main main, Jour j) {
        super();
        this.main = main;
        this.jour = j;

        this.setTop(this.top());
        this.setCenter(this.center());
    }

    private VBox top() {
        VBox top = new VBox();
        top.setAlignment(Pos.CENTER_LEFT);

        BackgroundFill fill = new BackgroundFill(Color.web("#14254a"), CornerRadii.EMPTY, Insets.EMPTY);
        BackgroundImage backgroundImage = new BackgroundImage(FOND_IMAGE, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, 
            BackgroundPosition.CENTER, new BackgroundSize(1.0, 1.0, true, true, true, false));

        ImageView imgBtnView = new ImageView(RETOUR_IMAGE);
        imgBtnView.setFitWidth(160);
        imgBtnView.setFitHeight(60);
        imgBtnView.setPreserveRatio(true);

        Button back = new Button();
        back.setGraphic(imgBtnView);
        back.setStyle("-fx-background-color: transparent; -fx-cursor: hand;");
        back.setOnAction(new GestionRetourAccueil(this.main));

        top.getChildren().add(back);
        top.setBackground(new Background(List.of(fill), List.of(backgroundImage)));

        top.setPrefHeight(160);
        top.setMinHeight(120);
        top.setMaxHeight(160);
        top.setPadding(new Insets(20, 30, 20, 30));

        return top;
    }

    public GridPane center(){
        GridPane center = new GridPane();

        BackgroundFill fill = new BackgroundFill(Color.web("#14254a"), CornerRadii.EMPTY, Insets.EMPTY);
        BackgroundSize backgroundSize = new BackgroundSize(
            BackgroundSize.AUTO, BackgroundSize.AUTO,
            false, false,
            true, false
        );
        BackgroundImage backgroundImage = new BackgroundImage(
            FOND_CADEAU,
            BackgroundRepeat.NO_REPEAT,
            BackgroundRepeat.NO_REPEAT,
            BackgroundPosition.CENTER,
            backgroundSize
        );

        center.setBackground(new Background(List.of(fill), List.of(backgroundImage)));
        center.setAlignment(Pos.CENTER);

        ImageView cadeau = new ImageView(jour.getCadeau().getImage());
        cadeau.setFitWidth(350);
        cadeau.setFitHeight(350);
        cadeau.setPreserveRatio(true);

        GridPane.setMargin(cadeau, new Insets(200, 0, 0, 0));
        center.add(cadeau, 0, 0);
        GridPane.setHalignment(cadeau, HPos.CENTER);

        Label lab = new Label(jour.getCadeau().getNom());
        lab.setStyle(
            "-fx-font-size: 24px; " +
            "-fx-text-fill: black; " +
            "-fx-font-weight: bold; " +
            "-fx-background-color: white; " +
            "-fx-padding: 8px 16px; " +
            "-fx-background-radius: 8px;"
        );
        GridPane.setMargin(lab, new Insets(80, 0, 0, 0)); 
        center.add(lab, 0, 10);
        GridPane.setHalignment(lab, HPos.CENTER);

        return center;
    }
}