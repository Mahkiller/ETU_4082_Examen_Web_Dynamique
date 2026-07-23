<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Modele" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Parc Info - Ajouter un ordinateur</title>
</head>
<body>
<h1>ETU 4082</h1>
<%
    model.Ordinateur ordi = (model.Ordinateur) request.getAttribute("ordinateur");
    boolean editMode = ordi != null;
%>
<h2><%= editMode ? "Modifier l'ordinateur" : "Ajouter un nouvel ordinateur" %></h2>

<form method="post" action="ordinateur">
    <%
        if (editMode) {
    %>
    <input type="hidden" name="ordinateur_id" value="<%= ordi.getId() %>">
    <%
        }
    %>

    <p>
        <label for="modele">Modele :</label>
        <select name="modele_id" id="modele" required>
            <%
                List<Modele> modeles = (List<Modele>) request.getAttribute("modeles");
                if (modeles != null) {
                    for (Modele mo : modeles) {
            %>
                        <option value="<%= mo.getId() %>" <%= editMode && mo.getId() == ordi.getModeleId() ? "selected" : "" %>><%= mo.getNom() %> (<%= mo.getMarqueNom() %>)</option>
            <%
                    }
                }
            %>
        </select>
    </p>

    <p>
        <label for="ram">RAM (Go) :</label>
        <input type="number" name="ram" id="ram" value="<%= editMode ? ordi.getRam() : "" %>" required>
    </p>
    <p>
        <label for="disque">Disque dur (Go) :</label>
        <input type="number" name="disque_dur" id="disque" value="<%= editMode ? ordi.getDisqueDur() : "" %>" required>
    </p>
    <p>
        <label for="processeur">Processeur :</label>
        <input type="text" name="processeur" id="processeur" value="<%= editMode ? ordi.getProcesseur() : "" %>" placeholder="Ex: Intel i7, Ryzen 5..." required>
    </p>

    <p>
        <button type="submit"><%= editMode ? "Modifier" : "Ajouter" %></button>
    </p>
</form>

<hr>
<p><a href="ordinateur">Voir la liste des ordinateurs</a></p>
<p><a href="login">Se connecter</a></p>

</body>
</html>
