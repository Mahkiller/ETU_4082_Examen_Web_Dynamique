<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.Map" %>
<%@ page import="java.util.List" %>
<%@ page import="model.VoirEtatjour" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Etat des ordinateurs par date</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 30px; }
        .form-date { margin-bottom: 20px; }
        .etat-boxes { display: flex; gap: 15px; margin: 20px 0; flex-wrap: wrap; }
        .etat-box { padding: 15px 25px; border: 2px solid #ddd; border-radius: 8px; text-decoration: none; color: #333; background: #f9f9f9; min-width: 140px; text-align: center; }
        .etat-box:hover { background: #e8f4fd; border-color: #2196F3; }
        .etat-box .count { font-size: 22px; font-weight: bold; color: #2196F3; display: block; }
        .etat-box .label { font-size: 14px; }
        .back-link { display: inline-block; margin-top: 15px; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }
        th { background-color: #f4f4f4; }
        tr:nth-child(even) { background-color: #f9f9f9; }
        .no-data { color: red; }
        .section { margin-top: 25px; }
        .section h3 { margin-bottom: 10px; }
    </style>
</head>
<body>
<h1>ETU 4082</h1>
<h2>Etat des ordinateurs par date</h2>

<div class="form-date">
    <form method="get" action="voirEtat">
        <label for="date">Date (jj/mm/aa) :</label>
        <input type="text" id="date" name="date" value="<%= request.getAttribute("date") != null ? request.getAttribute("date") : "" %>" placeholder="Ex: 06/07/26" required>
        <button type="submit">Filtrer</button>
    </form>
</div>

<%
    Map<String, Integer> etatCounts = (Map<String, Integer>) request.getAttribute("etatCounts");
    Integer selectedEtatId = (Integer) request.getAttribute("selectedEtatId");
    Map<String, Integer> panneCounts = (Map<String, Integer>) request.getAttribute("panneCounts");
    String date = (String) request.getAttribute("date");
    List<VoirEtatjour> etats = (List<VoirEtatjour>) request.getAttribute("etats");
%>

<%
    if (etatCounts != null && !etatCounts.isEmpty()) {
        String[] etatIds = {"1", "2", "3"};
        String[] etatKeys = {"Fonctionnel", "Non fonctionnel", "En reparation"};
%>
<div class="section">
    <h3>Nombre d'ordinateurs par etat au <%= date != null ? date : "" %>:</h3>
    <div class="etat-boxes">
        <%
            for (int i = 0; i < etatKeys.length; i++) {
                String key = etatKeys[i];
                Integer count = etatCounts.get(key);
                if (count == null) count = 0;
                String etatIdParam = etatIds[i];
                if (selectedEtatId != null && String.valueOf(selectedEtatId).equals(etatIdParam)) {
        %>
            <div class="etat-box" style="border-color: #2196F3; background: #e3f2fd;">
                <span class="count"><%= count %></span>
                <span class="label"><a href="voirEtat?date=<%= date %>" class="back-link" style="color:#333">[x]</a> <%= key %></span>
            </div>
        <%
                } else {
        %>
            <a href="voirEtat?date=<%= date %>&etatId=<%= etatIdParam %>" class="etat-box">
                <span class="count"><%= count %></span>
                <span class="label"><%= key %></span>
            </a>
        <%
                }
            }
        %>
    </div>
</div>

        <%
            if (selectedEtatId != null) {
                String etatNom = etatKeys[selectedEtatId - 1];
%>
<div class="section">
    <h3>Detail des problemes pour l'etat "<%= etatNom %>" au <%= date %>:</h3>
    <table>
        <thead>
            <tr>
                <th>Probleme</th>
                <th>Nombre</th>
            </tr>
        </thead>
        <tbody>
            <%
                if (!panneCounts.isEmpty()) {
                    for (Map.Entry<String, Integer> entry : panneCounts.entrySet()) {
            %>
                <tr>
                    <td><%= entry.getKey() != null ? entry.getKey() : "-" %></td>
                    <td><%= entry.getValue() %></td>
                </tr>
            <%
                    }
                } else {
            %>
                <tr>
                    <td colspan="2" class="no-data">Aucun probleme enregistre pour cet etat a cette date.</td>
                </tr>
            <%
                }
            %>
        </tbody>
    </table>
</div>
<%
    }
%>
<%
    } else {
%>
    <table>
        <tr>
            <td colspan="5" class="no-data">Aucun etat trouve pour cette date.</td>
        </tr>
    </table>
<%
    }
%>

<p><a href="ordinateur">Voir la liste des ordinateurs</a></p>
<p><a href="login">Se connecter</a></p>

<%
    if (etats != null && !etats.isEmpty()) {
%>
<div class="section">
    <h3>Liste des ordinateurs au <%= date != null ? date : "" %>:</h3>
    <table>
        <thead>
            <tr>
                <th>Ordinateur</th>
                <th>Etat</th>
                <th>Probleme</th>
                <th>Observation</th>
                <th>Date changement</th>
            </tr>
        </thead>
        <tbody>
            <%
                for (VoirEtatjour etat : etats) {
            %>
                    <tr>
                        <td><%= etat.getOrdinateurNom() != null ? etat.getOrdinateurNom() : "-" %></td>
                        <td><%= etat.getEtatNom() != null ? etat.getEtatNom() : "-" %></td>
                        <td><%= etat.getPanneNom() != null && !etat.getPanneNom().isEmpty() ? etat.getPanneNom() : "-" %></td>
                        <td><%= etat.getObservation() != null ? etat.getObservation() : "-" %></td>
                        <td><%= etat.getDateChangement() != null ? etat.getDateChangement() : "-" %></td>
                    </tr>
            <%
                }
            %>
        </tbody>
    </table>
</div>
<%
    }
%>

</body>
</html>
