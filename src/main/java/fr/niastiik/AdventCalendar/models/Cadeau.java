package fr.niastiik.AdventCalendar.models;

import java.io.InputStream;

import fr.niastiik.AdventCalendar.Main;
import javafx.scene.image.Image;

public class Cadeau {
    
    private int id;
    private String nom;
    private String image;
    private String code;

    public Cadeau(int id, String nom, String image, String code){
        this.id = id;
        this.nom = nom;
        this.image = image;
        this.code = code;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Image getImage() {
        if (this.image == null || this.image.isEmpty()) {
            return null;
        }

        InputStream is = getClass().getResourceAsStream("/img/Cadeau/" + Main.anneeActuel + "/" + this.image);
        if (is == null) {
            System.err.println("Image introuvable : /img/Cadeau/" + Main.anneeActuel + "/" + this.image);
            return null;
        }
        return new Image(is);
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    @Override
    public String toString(){
        return this.nom;
    }
}