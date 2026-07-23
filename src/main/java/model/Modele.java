package model;

import utils.Connectionbase;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Modele {

    private int id;
    private String nom;
    private int marqueId;
    private String marqueNom;

    public Modele() {
    }

    public Modele(int id, String nom, int marqueId, String marqueNom) {
        this.id = id;
        this.nom = nom;
        this.marqueId = marqueId;
        this.marqueNom = marqueNom;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getMarqueId() {
        return marqueId;
    }

    public void setMarqueId(int marqueId) {
        this.marqueId = marqueId;
    }

    public String getMarqueNom() {
        return marqueNom;
    }

    public void setMarqueNom(String marqueNom) {
        this.marqueNom = marqueNom;
    }

    public static List<Modele> findAll() {
        List<Modele> modeles = new ArrayList<>();
        String sql = "SELECT modele.id, modele.nom, marque.id AS marque_id, marque.nom AS marque_nom " +
                     "FROM modele JOIN marque ON modele.marque_id = marque.id " +
                     "ORDER BY modele.nom";

        try (Connection conn = Connectionbase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                modeles.add(new Modele(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getInt("marque_id"),
                        rs.getString("marque_nom")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors du chargement des modeles : " + e.getMessage());
        }
        return modeles;
    }

    public static int save(String nom, int marqueId) {
        String sql = "INSERT INTO modele(nom, marque_id) VALUES (?, ?)";
        int id = 0;

        try (Connection conn = Connectionbase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, nom);
            ps.setInt(2, marqueId);
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    id = keys.getInt(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de l'ajout du modele : " + e.getMessage());
        }
        return id;
    }
}
