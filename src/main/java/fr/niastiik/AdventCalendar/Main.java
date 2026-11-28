package fr.niastiik.AdventCalendar;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;

import fr.niastiik.AdventCalendar.bd.CreationBD;
import fr.niastiik.AdventCalendar.bd.GestionBD;
import fr.niastiik.AdventCalendar.models.Annee;
import fr.niastiik.AdventCalendar.models.Cadeau;
import fr.niastiik.AdventCalendar.models.Jour;
import fr.niastiik.AdventCalendar.views.Case;
import fr.niastiik.AdventCalendar.models.Theme;
import fr.niastiik.AdventCalendar.views.Accueil;

public class Main extends Application {

    public static GestionBD bd;
    private Accueil accueil;
    public static String theme;

    public static List<Theme> themes;
    public static List<Cadeau> cadeaux;
    public static List<Annee> annees;
    public static List<Jour> jours;

    public static int jourActuel = LocalDate.now().getDayOfMonth();
    public static Month moisActuel = LocalDate.now().getMonth();
    public static int anneeActuel = LocalDate.now().getYear();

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
        this.accueil = new Accueil(this);
        if(theme != null)
        this.scene = new Scene(this.accueil, w, h);
        stage.setTitle("AdventCalendar");
        stage.setFullScreen(false);
        this.stage = stage;
        this.stage.setScene(scene);
        this.stage.show();
    }

    public void openCase(Jour j) {
    this.scene.setRoot(new Case(this, j));
}

    public void retourAccueil() {
        if (this.accueil == null) {
            this.accueil = new Accueil(this);
        }
        this.accueil.update();
        this.scene.setRoot(this.accueil);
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

        for(Annee a : annees){
            if(a.getYear() == anneeActuel){
                theme = a.getTheme().getNom();
                break;
            }
        }
        launch(args);
    }
}