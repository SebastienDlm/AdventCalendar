package fr.niastiik.AdventCalendar.bd;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import fr.niastiik.AdventCalendar.Main;
import fr.niastiik.AdventCalendar.models.Annee;
import fr.niastiik.AdventCalendar.models.Cadeau;
import fr.niastiik.AdventCalendar.models.Jour;
import fr.niastiik.AdventCalendar.models.Theme;

public class GestionBD {

    private Connection co;

    public GestionBD(Connection co){
        this.co = co;
    }

    public void createThemes(){
        String sql = "select * from Theme";
        
        try (PreparedStatement ps = this.co.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("idTh");
                String nom = rs.getString("nomTh");

                Main.themes.add(new Theme(id, nom));
            }
        } catch (SQLException e) {
            System.err.println("Impossible de récupérer la table Theme : " + e.getMessage());
        }
    }

    public void createCadeaux(){
        String sql = "select * from Cadeau";
        
        try (PreparedStatement ps = this.co.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("idC");
                String nom = rs.getString("nomC");
                String image = rs.getString("image");
                String code = rs.getString("code");

                Main.cadeaux.add(new Cadeau(id, nom, image, code));
            }
        } catch (SQLException e) {
            System.err.println("Impossible de récupérer la table Theme : " + e.getMessage());
        }
    }

    public void createAnnees(){
        String sql = "select * from Annee";
        
        try (PreparedStatement ps = this.co.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int year = rs.getInt("year");
                int idTh = rs.getInt("idTh");
                Theme theme = null;

                for (Theme th : Main.themes) {
                    if(th.getId() == idTh){
                        theme = th;
                        break;
                    }
                }

                Main.annees.add(new Annee(year, theme));
            }
        } catch (SQLException e) {
            System.err.println("Impossible de récupérer la table Theme : " + e.getMessage());
        }
    }

    public void createJours(){
        String sql = "select * from Jour";
        
        try (PreparedStatement ps = this.co.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("idJ");
                int num = rs.getInt("numero");
                boolean ouverte = "T".equals(rs.getString("ouverte"));
                int year = rs.getInt("year");
                Annee annee = null;
                int idC = rs.getInt("idC");
                Cadeau cadeau = null;

                for (Annee a : Main.annees) {
                    if(a.getYear() == year){
                        annee = a;
                        break;
                    }
                }

                for (Cadeau kdo : Main.cadeaux){
                    if(kdo.getId() == idC){
                        cadeau = kdo;
                        break;
                    }
                }

                Main.jours.add(new Jour(id, num, annee, cadeau, ouverte));
            }
        } catch (SQLException e) {
            System.err.println("Impossible de récupérer la table Theme : " + e.getMessage());
        }
    }

    public void caseOuverte(Jour j){
        String sql = "UPDATE Jour SET ouverte = ? WHERE idJ = ?";

        try (PreparedStatement ps = this.co.prepareStatement(sql)) {
            ps.setString(1, "T");
            ps.setInt(2, j.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Impossible de récupérer la table Jour : " + e.getMessage());
        }
    }
}