package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Model {

    private int id;
    private String nom;
    private int id_marque;

    public Model() {
    }

    public Model(int id, String nom, int id_marque) {
        this.id = id;
        this.nom = nom;
        this.id_marque = id_marque;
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

    public int getId_marque() {
        return id_marque;
    }

    public void setId_marque(int id_marque) {
        this.id_marque = id_marque;
    }



    public static List<Model> findAll() {

    List<Model> modeles = new ArrayList<>();

    String sql = "SELECT id, nom, id_marque FROM modele";

    Connection con = Database.getConnection();

    if (con == null) {
        return modeles;
    }

    try {

        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Model m = new Model();

            m.setId(rs.getInt("id"));
            m.setNom(rs.getString("nom"));
            m.setId_marque(rs.getInt("id_marque"));

            modeles.add(m);
        }

        rs.close();
        ps.close();

    } catch (SQLException e) {

        e.printStackTrace();

    } finally {

        try {
            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    return modeles;
    }
}