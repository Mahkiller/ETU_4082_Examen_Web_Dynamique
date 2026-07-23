package model;

import utils.Connectionbase;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Ordinateur {

    private int id;
    private int modeleId;
    private int marqueId;
    private String marque;
    private String modele;
    private int ram;
    private int disqueDur;
    private String processeur;
    private String etat;    
    private String observation; 

    public Ordinateur() {
    }

    public Ordinateur(int modeleId, int ram, int disqueDur, String processeur) {
        this.modeleId = modeleId;
        this.ram = ram;
        this.disqueDur = disqueDur;
        this.processeur = processeur;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getModeleId() {
        return modeleId;
    }

    public void setModeleId(int modeleId) {
        this.modeleId = modeleId;
    }

    public int getMarqueId() {
        return marqueId;
    }

    public void setMarqueId(int marqueId) {
        this.marqueId = marqueId;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getModele() {
        return modele;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public int getRam() {
        return ram;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }

    public int getDisqueDur() {
        return disqueDur;
    }

    public void setDisqueDur(int disqueDur) {
        this.disqueDur = disqueDur;
    }

    public String getProcesseur() {
        return processeur;
    }

    public void setProcesseur(String processeur) {
        this.processeur = processeur;
    }

    public String getEtat() {
        return etat;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }

    // Requete commune : ordinateur + marque/modele + dernier etat connu (sous-requetes)
    private static final String SQL_BASE =
            "SELECT o.id, o.modele_id, mo.marque_id AS marque_id, ma.nom AS marque, mo.nom AS modele, " +
            "o.ram, o.disque_dur, o.processeur, " +
            "(SELECT e.nom FROM ordinateur_etat oe JOIN etat e ON oe.etat_id = e.id " +
            " WHERE oe.ordinateur_id = o.id ORDER BY oe.date_changement DESC, oe.id DESC LIMIT 1) AS etat, " +
            "(SELECT oe.observation FROM ordinateur_etat oe " +
            " WHERE oe.ordinateur_id = o.id ORDER BY oe.date_changement DESC, oe.id DESC LIMIT 1) AS observation " +
            "FROM ordinateur o " +
            "JOIN modele mo ON o.modele_id = mo.id " +
            "JOIN marque ma ON mo.marque_id = ma.id ";

    private static Ordinateur mapper(ResultSet rs) throws SQLException {
        Ordinateur o = new Ordinateur();
        o.setId(rs.getInt("id"));
        o.setModeleId(rs.getInt("modele_id"));
        o.setMarqueId(rs.getInt("marque_id"));
        o.setMarque(rs.getString("marque"));
        o.setModele(rs.getString("modele"));
        o.setRam(rs.getInt("ram"));
        o.setDisqueDur(rs.getInt("disque_dur"));
        o.setProcesseur(rs.getString("processeur"));
        o.setEtat(rs.getString("etat"));
        o.setObservation(rs.getString("observation"));
        return o;
    }

    public static List<Ordinateur> findAll() {
        List<Ordinateur> ordinateurs = new ArrayList<>();
        String sql = SQL_BASE + "ORDER BY o.id";

        try (Connection conn = Connectionbase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                ordinateurs.add(mapper(rs));
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors du chargement des ordinateurs : " + e.getMessage());
        }
        return ordinateurs;
    }

    public static Ordinateur findById(int id) {
        String sql = SQL_BASE + "WHERE o.id = ?";

        try (Connection conn = Connectionbase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapper(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors du chargement de l'ordinateur : " + e.getMessage());
        }
        return null;
    }

    public static void save(Ordinateur ordi) {
        String sql = "INSERT INTO ordinateur(modele_id, ram, disque_dur, processeur) VALUES (?, ?, ?, ?)";

        try (Connection conn = Connectionbase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, ordi.getModeleId());
            ps.setInt(2, ordi.getRam());
            ps.setInt(3, ordi.getDisqueDur());
            ps.setString(4, ordi.getProcesseur());
            ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Erreur lors de l'ajout de l'ordinateur : " + e.getMessage());
        }
    }

    public static void update(Ordinateur ordi) {
        String sql = "UPDATE ordinateur SET modele_id = ?, ram = ?, disque_dur = ?, processeur = ? WHERE id = ?";

        try (Connection conn = Connectionbase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, ordi.getModeleId());
            ps.setInt(2, ordi.getRam());
            ps.setInt(3, ordi.getDisqueDur());
            ps.setString(4, ordi.getProcesseur());
            ps.setInt(5, ordi.getId());
            ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Erreur lors de la mise a jour de l'ordinateur : " + e.getMessage());
        }
    }

    public static void delete(int id) throws SQLException {
        String sqlEtat = "DELETE FROM ordinateur_etat WHERE ordinateur_id = ?";
        String sqlOrdinateur = "DELETE FROM ordinateur WHERE id = ?";
        
        try (Connection conn = Connectionbase.getConnection()) {
            try (PreparedStatement psEtat = conn.prepareStatement(sqlEtat)) {
                psEtat.setInt(1, id);
                psEtat.executeUpdate();
            }
            
            try (PreparedStatement psOrdinateur = conn.prepareStatement(sqlOrdinateur)) {
                psOrdinateur.setInt(1, id);
                int rowsAffected = psOrdinateur.executeUpdate();
                
                if (rowsAffected > 0) {
                    System.out.println("Ordinateur ID " + id + " supprime avec succes !");
                } else {
                    System.out.println("Aucun ordinateur trouvé avec l'ID " + id);
                }
            }
        }
    }
    
}
