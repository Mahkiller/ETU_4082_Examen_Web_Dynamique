<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Ordinateur" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Liste des Ordinateurs</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 30px; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }
        th { background-color: #f4f4f4; }
        tr:nth-child(even) { background-color: #f9f9f9; }
    </style>
</head>
<body>
<h1>ETU 4082</h1>
<h2>Liste des Ordinateurs</h2>
<p>
    <a href="ordinateur?action=form">Ajouter un ordinateur</a>
    &nbsp;|&nbsp;
    <a href="http://localhost/ParcInfo/php/etat.php">Changer l'etat d'un ordinateur</a>
</p>

<table>
    <thead>
        <tr>
            <th>ID</th>
            <th>Marque</th>
            <th>Modele</th>
            <th>RAM (Go)</th>
            <th>Disque dur (Go)</th>
            <th>Processeur</th>
            <th>Etat</th>
            <th>Observation</th>
            <th>Actions</th>
        </tr>
    </thead>
    <tbody>
        <%
            List<Ordinateur> liste = (List<Ordinateur>) request.getAttribute("ordinateurs");
            if (liste != null && !liste.isEmpty()) {
                for (Ordinateur o : liste) {
        %>
                <tr>
                    <td><%= o.getId() %></td>
                    <td><%= o.getMarque() %></td>
                    <td><%= o.getModele() %></td>
                    <td><%= o.getRam() %></td>
                    <td><%= o.getDisqueDur() %></td>
                    <td><%= o.getProcesseur() %></td>
                    <td><%= o.getEtat() != null ? o.getEtat() : "-" %></td>
                    <td><%= o.getObservation() != null ? o.getObservation() : "-" %></td>
                    <td><a href="showFormOrdi?id=<%= o.getId() %>">Modifier</a></td>
                    <td><a href="ordinateur?action=delete&id=<%= o.getId() %>">Supprimer</a><td>
                </tr>
        <%
                }
            } else {
        %>
                <tr>
                    <td colspan="9" style="text-align: center; color: red;">Aucun ordinateur trouve.</td>
                </tr>
        <%
            }
        %>
    </tbody>
</table>

</body>
</html>
