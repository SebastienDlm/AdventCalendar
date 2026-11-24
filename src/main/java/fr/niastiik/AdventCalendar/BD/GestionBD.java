package fr.niastiik.AdventCalendar.BD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import fr.niastiik.AdventCalendar.Main;
import fr.niastiik.AdventCalendar.Classes.Theme;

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
}