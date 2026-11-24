package fr.niastiik.AdventCalendar.Classes;

import java.io.InputStream;

import javafx.scene.image.Image;

public class Cadeau {
    
    private String nom;
    private String image;
    private String code;

    public Cadeau(String nom, String image, String code){
        this.nom = nom;
        this.image = image;
        this.code = code;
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

        InputStream is = getClass().getResourceAsStream("/img/" + this.image);
        if (is == null) {
            System.err.println("Image introuvable : /img/" + this.image);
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