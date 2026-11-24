package fr.niastiik.AdventCalendar;

import java.time.Month;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;

public class Accueil extends BorderPane{

    private final Main main;

    public Accueil(Main main){
        super();
        this.main = main;

        this.setCenter(this.center());
    }

    public GridPane center(){
        GridPane center = new GridPane();
        center.setAlignment(Pos.CENTER);
        center.setHgap(this.main.w/12);
        center.setVgap(this.main.h/8);
        center.setPadding(new Insets(20));

        for (int i = 0; i < 24; i++){
            int jourActuel = i + 1;

            String j = String.format("Jour %02d", jourActuel);
            Button btn = new Button(j);
            btn.setPrefSize(60, 60);

            // if(Main.moisActuel != Month.DECEMBER || Main.jourActuel != jourActuel){
            //     btn.setDisable(true);
            // }

            int colonne = i % 6;
            int ligne = i / 6;
            center.add(btn, colonne, ligne);
        }
        return center;
    }
}