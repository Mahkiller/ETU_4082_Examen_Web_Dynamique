<?php
$RETOUR_TOMCAT = "http://localhost:8080/Info/ordinateur";

$hote = "localhost";
$utilisateur = "root";
$motDePasse = "";
$base = "Info";

$connexion = new mysqli($hote, $utilisateur, $motDePasse, $base);
if ($connexion->connect_error) {
    if ($_SERVER["REQUEST_METHOD"] === "POST") {
        header("Content-Type: application/json; charset=UTF-8");
        echo json_encode(["status" => "erreur", "message" => "Connexion base impossible"]);
        exit;
    }
    die("Erreur de connexion a la base : " . $connexion->connect_error);
}

if ($_SERVER["REQUEST_METHOD"] === "POST") {
    header("Content-Type: application/json; charset=UTF-8");

    $ordinateurId = $_POST["ordinateur_id"] ?? "";
    $etatId = $_POST["etat_id"] ?? "";
    $date = $_POST["date"] ?? "";
    $observation = $_POST["observation"] ?? "";
    $etatPanneId = $_POST["etat_panne_id"] ?? "";

    $stmt = $connexion->prepare(
        "INSERT INTO ordinateur_etat (ordinateur_id, etat_id, date_changement, observation, etat_panne_id) VALUES (?, ?, ?, ?, ?)"
    );
    if (!$stmt) {
        echo json_encode(["status" => "erreur", "message" => $connexion->error]);
        $connexion->close();
        exit;
    }

    $stmt->bind_param("iissi", $ordinateurId, $etatId, $date, $observation, $etatPanneId);

    if ($stmt->execute()) {
        echo json_encode(["status" => "ok"]);
    } else {
        echo json_encode(["status" => "erreur", "message" => $stmt->error]);
    }

    $stmt->close();
    $connexion->close();
    exit;
}

// ===== Affichage du formulaire (GET) =====
$ordinateurs = $connexion->query(
    "SELECT o.id, ma.nom AS marque, mo.nom AS modele
     FROM ordinateur o
     JOIN modele mo ON o.modele_id = mo.id
     JOIN marque ma ON mo.marque_id = ma.id
     ORDER BY o.id"
);

$etats = $connexion->query("SELECT id, nom FROM etat ORDER BY id");

$etatsPanne = $connexion->query("SELECT id, nom FROM etat_panne ORDER BY nom");
?>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Changer l'etat d'un ordinateur</title>
</head>
<body>
<h1>ETU 4082</h1>
<h2>Changer l'etat d'un ordinateur</h2>

<form id="formEtat">
    <p>
        <label for="ordinateur">Ordinateur :</label>
        <select name="ordinateur_id" id="ordinateur">
            <?php while ($o = $ordinateurs->fetch_assoc()) { ?>
                <option value="<?= $o['id'] ?>">
                    #<?= $o['id'] ?> - <?= htmlspecialchars($o['marque']) ?> <?= htmlspecialchars($o['modele']) ?>
                </option>
            <?php } ?>
        </select>
    </p>

    <p>
        <label for="etat">Etat :</label>
        <select name="etat_id" id="etat">
            <?php while ($e = $etats->fetch_assoc()) { ?>
                <option value="<?= $e['id'] ?>"><?= htmlspecialchars($e['nom']) ?></option>
            <?php } ?>
        </select>
    </p>

    <p>
        <label for="date">Date :</label>
        <input type="date" name="date" id="date" required>
    </p>

    <p>
        <label for="etat_panne">Panne :</label>
        <select name="etat_panne_id" id="etat_panne">
            <option value="">-- Aucune --</option>
            <?php while ($p = $etatsPanne->fetch_assoc()) { ?>
                <option value="<?= $p['id'] ?>"><?= htmlspecialchars($p['nom']) ?></option>
            <?php } ?>
        </select>
    </p>

    <p>
        <label for="observation">Observation :</label>
        <input type="text" name="observation" id="observation" placeholder="Ex: ecran casse, ne demarre plus...">
    </p>

    <p>
        <button type="submit">Enregistrer</button>
    </p>

    <p id="message"></p>
</form>

<hr>
<p><a href="<?= $RETOUR_TOMCAT ?>">Voir la liste des ordinateurs</a></p>

<script>
document.getElementById("formEtat").addEventListener("submit", function (event) {
    event.preventDefault();

    var messageEl = document.getElementById("message");
    messageEl.style.color = "black";
    messageEl.textContent = "Enregistrement...";

    fetch("./etat.php", {
        method: "POST",
        body: new FormData(this)
    })
        .then(function (reponse) {
            return reponse.text().then(function (texte) {
                if (!reponse.ok || texte.indexOf("{") !== 0) {
                    throw new Error("Reponse invalide (" + reponse.status + ") : " + texte);
                }
                return JSON.parse(texte);
            });
        })
        .then(function (resultat) {
            if (resultat.status === "ok") {
                messageEl.style.color = "green";
                messageEl.textContent = "Etat enregistre. Redirection...";
                setTimeout(function () {
                    window.location.href = "<?= $RETOUR_TOMCAT ?>";
                }, 800);
            } else {
                messageEl.style.color = "red";
                messageEl.textContent = "Erreur : " + resultat.message;
            }
        })
        .catch(function (erreur) {
            messageEl.style.color = "red";
            messageEl.textContent = "Erreur reseau : " + erreur;
        });
});
</script>

</body>
</html>
<?php $connexion->close(); ?>
