package model;

import utils.Connectionbase;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Marque {

    private int id;
    private String nom;

    public Marque() {
    }

    public Marque(int id, String nom) {
        this.id = id;
        this.nom = nom;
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

    public static List<Marque> findAll() {
        List<Marque> marques = new ArrayList<>();
        String sql = "SELECT id, nom FROM marque ORDER BY nom";

        try (Connection conn = Connectionbase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                marques.add(new Marque(rs.getInt("id"), rs.getString("nom")));
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors du chargement des marques : " + e.getMessage());
        }
        return marques;
    }

    public static int save(String nom) {
        String sql = "INSERT INTO marque(nom) VALUES (?)";
        int id = 0;

        try (Connection conn = Connectionbase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, nom);
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    id = keys.getInt(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de l'ajout de la marque : " + e.getMessage());
        }
        return id;
    }
}
