package model;

import utils.Connectionbase;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class VoirEtatjour {
    private int id;
    private int ordinateurId;
    private String dateChangement;
    private String etatNom;
    private String observation;
    private String panneNom;
    private String ordinateurNom;

    public VoirEtatjour() {
    }

    public VoirEtatjour(int id, int ordinateurId, String dateChangement, String etatNom, String observation, String panneNom, String ordinateurNom) {
        this.id = id;
        this.ordinateurId = ordinateurId;
        this.dateChangement = dateChangement;
        this.etatNom = etatNom;
        this.observation = observation;
        this.panneNom = panneNom;
        this.ordinateurNom = ordinateurNom;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getOrdinateurId() {
        return ordinateurId;
    }

    public void setOrdinateurId(int ordinateurId) {
        this.ordinateurId = ordinateurId;
    }

    public String getDateChangement() {
        return dateChangement;
    }

    public void setDateChangement(String dateChangement) {
        this.dateChangement = dateChangement;
    }

    public String getEtatNom() {
        return etatNom;
    }

    public void setEtatNom(String etatNom) {
        this.etatNom = etatNom;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }

    public String getPanneNom() {
        return panneNom;
    }

    public void setPanneNom(String panneNom) {
        this.panneNom = panneNom;
    }

    public String getOrdinateurNom() {
        return ordinateurNom;
    }

    public void setOrdinateurNom(String ordinateurNom) {
        this.ordinateurNom = ordinateurNom;
    }

    public static List<VoirEtatjour> findByOrdinateurId(int ordinateurId) {
        List<VoirEtatjour> etats = new ArrayList<>();
        String sql = "SELECT oe.id, oe.ordinateur_id, oe.date_changement, e.nom AS etat_nom, oe.observation, ep.nom AS panne_nom " +
                     "FROM ordinateur_etat oe JOIN etat e ON oe.etat_id = e.id " +
                     "LEFT JOIN etat_panne ep ON oe.etat_panne_id = ep.id " +
                     "WHERE oe.ordinateur_id = ? ORDER BY oe.date_changement DESC";

        try (Connection conn = Connectionbase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, ordinateurId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    VoirEtatjour etat = new VoirEtatjour();
                    etat.setId(rs.getInt("id"));
                    etat.setOrdinateurId(rs.getInt("ordinateur_id"));
                    etat.setDateChangement(rs.getString("date_changement"));
                    etat.setEtatNom(rs.getString("etat_nom"));
                    etat.setObservation(rs.getString("observation"));
                    etat.setPanneNom(rs.getString("panne_nom"));
                    etats.add(etat);
                }
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors du chargement des etats : " + e.getMessage());
        }
        return etats;
    }

    public static List<VoirEtatjour> findByDate(String date) {
        List<VoirEtatjour> etats = new ArrayList<>();
        String sql = "SELECT o.id as ordinateur_id, " +
                     "CONCAT(ma.nom, ' ', mo.nom) as ordinateur_nom, " +
                     "e.nom as etat_nom, " +
                     "oe.observation, " +
                     "ep.nom as panne_nom, " +
                     "oe.date_changement " +
                     "FROM ordinateur o " +
                     "JOIN modele mo ON o.modele_id = mo.id " +
                     "JOIN marque ma ON mo.marque_id = ma.id " +
                     "LEFT JOIN (" +
                     "    SELECT oe1.*" +
                     "    FROM ordinateur_etat oe1" +
                     "    INNER JOIN (" +
                     "        SELECT ordinateur_id, MAX(date_changement) as max_date" +
                     "        FROM ordinateur_etat" +
                     "        WHERE date_changement <= ?" +
                     "        GROUP BY ordinateur_id" +
                     "    ) latest ON oe1.ordinateur_id = latest.ordinateur_id " +
                     "        AND oe1.date_changement = latest.max_date" +
                     ") oe ON o.id = oe.ordinateur_id " +
                     "LEFT JOIN etat e ON oe.etat_id = e.id " +
                     "LEFT JOIN etat_panne ep ON oe.etat_panne_id = ep.id " +
                     "ORDER BY o.id";

        try (Connection conn = Connectionbase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, date);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    VoirEtatjour etat = new VoirEtatjour();
                    etat.setOrdinateurId(rs.getInt("ordinateur_id"));
                    etat.setOrdinateurNom(rs.getString("ordinateur_nom"));
                    etat.setEtatNom(rs.getString("etat_nom"));
                    etat.setObservation(rs.getString("observation"));
                    etat.setPanneNom(rs.getString("panne_nom"));
                    etat.setDateChangement(rs.getString("date_changement"));
                    etats.add(etat);
                }
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors du chargement des etats par date : " + e.getMessage());
        }
        return etats;
    }

    public static Map<String, Integer> countByEtat(String date) {
        Map<String, Integer> counts = new HashMap<>();
        String sql = "SELECT e.nom as etat_nom, COUNT(DISTINCT o.id) as cnt " +
                     "FROM ordinateur o " +
                     "JOIN modele mo ON o.modele_id = mo.id " +
                     "JOIN marque ma ON mo.marque_id = ma.id " +
                     "LEFT JOIN (" +
                     "    SELECT oe1.ordinateur_id, oe1.etat_id" +
                     "    FROM ordinateur_etat oe1" +
                     "    INNER JOIN (" +
                     "        SELECT ordinateur_id, MAX(date_changement) as max_date" +
                     "        FROM ordinateur_etat" +
                     "        WHERE date_changement <= ?" +
                     "        GROUP BY ordinateur_id" +
                     "    ) latest ON oe1.ordinateur_id = latest.ordinateur_id " +
                     "        AND oe1.date_changement = latest.max_date" +
                     ") oe ON o.id = oe.ordinateur_id " +
                     "LEFT JOIN etat e ON oe.etat_id = e.id " +
                     "GROUP BY e.nom " +
                     "ORDER BY e.nom";

        try (Connection conn = Connectionbase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, date);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    counts.put(rs.getString("etat_nom"), rs.getInt("cnt"));
                }
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors du comptage par etat : " + e.getMessage());
        }
        return counts;
    }

    public static Map<String, Integer> countPanneByEtat(String date, int etatId) {
        Map<String, Integer> counts = new HashMap<>();
        String sql = "SELECT ep.nom as panne_nom, COUNT(DISTINCT o.id) as cnt " +
                     "FROM ordinateur o " +
                     "JOIN modele mo ON o.modele_id = mo.id " +
                     "JOIN marque ma ON mo.marque_id = ma.id " +
                     "LEFT JOIN (" +
                     "    SELECT oe1.ordinateur_id, oe1.etat_id, oe1.etat_panne_id" +
                     "    FROM ordinateur_etat oe1" +
                     "    INNER JOIN (" +
                     "        SELECT ordinateur_id, MAX(date_changement) as max_date" +
                     "        FROM ordinateur_etat" +
                     "        WHERE date_changement <= ?" +
                     "        GROUP BY ordinateur_id" +
                     "    ) latest ON oe1.ordinateur_id = latest.ordinateur_id " +
                     "        AND oe1.date_changement = latest.max_date" +
                     ") oe ON o.id = oe.ordinateur_id " +
                     "LEFT JOIN etat_panne ep ON oe.etat_panne_id = ep.id " +
                     "WHERE oe.etat_id = ? " +
                     "GROUP BY ep.nom " +
                     "ORDER BY ep.nom";

        try (Connection conn = Connectionbase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, date);
            ps.setInt(2, etatId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    counts.put(rs.getString("panne_nom"), rs.getInt("cnt"));
                }
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors du comptage des pannes par etat : " + e.getMessage());
        }
        return counts;
    }
}
