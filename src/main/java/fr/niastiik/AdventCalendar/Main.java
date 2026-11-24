package fr.niastiik.AdventCalendar;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;

import fr.niastiik.AdventCalendar.BD.CreationBD;
import fr.niastiik.AdventCalendar.BD.GestionBD;
import fr.niastiik.AdventCalendar.Classes.Annee;
import fr.niastiik.AdventCalendar.Classes.Cadeau;
import fr.niastiik.AdventCalendar.Classes.Jour;
import fr.niastiik.AdventCalendar.Classes.Theme;

public class Main extends Application {

    public static GestionBD bd;

    public static List<Theme> themes;
    public static List<Cadeau> cadeaux;
    public static List<Annee> annees;
    public static  List<Jour> jours;

    public static int jourActuel = LocalDate.now().getDayOfMonth();
    public static Month moisActuel = LocalDate.now().getMonth();

    private Stage stage;
    private Scene scene;

    private static final Dimension SCREEN_SIZE = Toolkit.getDefaultToolkit().getScreenSize();

    public final int w = (int) SCREEN_SIZE.getWidth();
    public final int h = (int) SCREEN_SIZE.getHeight()-70;

    @Override
    public void init() {
        //
    }

    @Override
    public void start(Stage stage) {
        BorderPane root = new Accueil(this);
        this.scene = new Scene(root, w, h);
        stage.setTitle("AdventCalendar");
        stage.setFullScreen(false);
        this.stage = stage;
        this.stage.setScene(scene);
        this.stage.show();
    }

    public static void main(String[] args) {
        themes = new ArrayList<>();
        cadeaux = new ArrayList<>();
        annees = new ArrayList<>();
        jours = new ArrayList<>();

        bd = new GestionBD(new CreationBD().getConnection());
        bd.createThemes();
        bd.createCadeaux();
        bd.createAnnees();
        bd.createJours();

        launch(args);
    }
}
