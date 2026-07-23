DROP DATABASE info;
CREATE DATABASE IF NOT EXISTS Info;
USE Info;

SET FOREIGN_KEY_CHECKS = 0;

TRUNCATE TABLE ordinateur_etat;
TRUNCATE TABLE ordinateur;
TRUNCATE TABLE modele;
TRUNCATE TABLE marque;
TRUNCATE TABLE etat_panne;
TRUNCATE TABLE etat;
TRUNCATE TABLE user;

SET FOREIGN_KEY_CHECKS = 1;

CREATE TABLE IF NOT EXISTS marque(
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(50) NOT NULL
);

CREATE TABLE IF NOT EXISTS modele(
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(50) NOT NULL,
    marque_id INT NOT NULL,
    FOREIGN KEY (marque_id) REFERENCES marque(id)
);

CREATE TABLE IF NOT EXISTS ordinateur(
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    modele_id INT NOT NULL,
    ram INT NOT NULL,
    disque_dur INT NOT NULL,
    processeur VARCHAR(50) NOT NULL,
    FOREIGN KEY (modele_id) REFERENCES modele(id)
);

CREATE TABLE IF NOT EXISTS etat(
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(50) NOT NULL
);

CREATE TABLE IF NOT EXISTS etat_panne(
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS ordinateur_etat(
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    ordinateur_id INT NOT NULL,
    etat_id INT NOT NULL,
    date_changement DATE NOT NULL,
    observation VARCHAR(255),
    etat_panne_id INT,
    FOREIGN KEY (ordinateur_id) REFERENCES ordinateur(id),
    FOREIGN KEY (etat_id) REFERENCES etat(id),
    FOREIGN KEY (etat_panne_id) REFERENCES etat_panne(id)
);

CREATE TABLE IF NOT EXISTS user(
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(50) NOT NULL,
    login VARCHAR(50) NOT NULL UNIQUE,
    mot_de_passe VARCHAR(255) NOT NULL,
    role ENUM('admin', 'user') NOT NULL DEFAULT 'user'
);

Insert into marque(nom) values('HP');
Insert into marque(nom) values('DELL');
Insert into marque(nom) values('ASUS');
Insert into marque(nom) values('LENOVO');
Insert into marque(nom) values('ACER');

Insert into modele(nom, marque_id) values('Pavilion', 1);
Insert into modele(nom, marque_id) values('Latitude', 1);
Insert into modele(nom, marque_id) values('Inspiron', 2);
Insert into modele(nom, marque_id) values('Vostro', 2);
Insert into modele(nom, marque_id) values('VivoBook', 3);

Insert into ordinateur(modele_id, ram, disque_dur, processeur) values(1, 16, 500, 'Intel i7');
Insert into ordinateur(modele_id, ram, disque_dur, processeur) values(2, 8, 256, 'Intel i5');
Insert into ordinateur(modele_id, ram, disque_dur, processeur) values(3, 32, 1000, 'AMD Ryzen 9');
Insert into ordinateur(modele_id, ram, disque_dur, processeur) values(4, 16, 500, 'Intel i7');
Insert into ordinateur(modele_id, ram, disque_dur, processeur) values(5, 8, 256, 'Intel i5');

Insert into etat(nom) values('Fonctionnel');
Insert into etat(nom) values('Non fonctionnel');
Insert into etat(nom) values('En reparation');

INSERT INTO user (nom, login, mot_de_passe, role) VALUES ('Admin', 'admin', 'admin123', 'admin');
INSERT INTO user (nom, login, mot_de_passe, role) VALUES ('User', 'user', 'user123', 'user');

INSERT INTO etat_panne(nom) values('Alimentation');
INSERT INTO etat_panne(nom) values('Disque dur');
INSERT INTO etat_panne(nom) values('Carte mere');
INSERT INTO etat_panne(nom) values('Ecran');
INSERT INTO etat_panne(nom) values('RAM');
INSERT INTO etat_panne(nom) values('Carte graphique');
INSERT INTO etat_panne(nom) values('Processeur');
INSERT INTO etat_panne(nom) values('Clavier');
INSERT INTO etat_panne(nom) values('Souris');
INSERT INTO etat_panne(nom) values('Batterie');

INSERT INTO ordinateur_etat(ordinateur_id, etat_id, date_changement, observation, etat_panne_id) values(1, 1, '2026-01-10', 'Ordinateur neuf, pret a etre utilise', NULL);
INSERT INTO ordinateur_etat(ordinateur_id, etat_id, date_changement, observation, etat_panne_id) values(2, 1, '2026-01-10', 'Fonctionnel', NULL);
INSERT INTO ordinateur_etat(ordinateur_id, etat_id, date_changement, observation, etat_panne_id) values(2, 2, '2026-02-05', 'Ne demarre plus', 1);
INSERT INTO ordinateur_etat(ordinateur_id, etat_id, date_changement, observation, etat_panne_id) values(3, 1, '2026-01-10', 'Livraison initiale', NULL);
INSERT INTO ordinateur_etat(ordinateur_id, etat_id, date_changement, observation, etat_panne_id) values(3, 3, '2026-02-18', 'Remplacement de la carte mere', 3);
INSERT INTO ordinateur_etat(ordinateur_id, etat_id, date_changement, observation, etat_panne_id) values(4, 1, '2026-03-12', 'Aucun probleme detecte', NULL);
INSERT INTO ordinateur_etat(ordinateur_id, etat_id, date_changement, observation, etat_panne_id) values(5, 1, '2026-01-10', 'Preparation finie', NULL);
INSERT INTO ordinateur_etat(ordinateur_id, etat_id, date_changement, observation, etat_panne_id) values(1, 3, '2026-06-06', 'En reparation suite a une chute', 4);
INSERT INTO ordinateur_etat(ordinateur_id, etat_id, date_changement, observation, etat_panne_id) values(2, 2, '2026-06-20', 'Defaillance disque dur', 2);
INSERT INTO ordinateur_etat(ordinateur_id, etat_id, date_changement, observation, etat_panne_id) values(3, 3, '2026-05-15', 'Probleme carte mere', 3);
INSERT INTO ordinateur_etat(ordinateur_id, etat_id, date_changement, observation, etat_panne_id) values(4, 2, '2026-06-30', 'Ecran casse', 4);
INSERT INTO ordinateur_etat(ordinateur_id, etat_id, date_changement, observation, etat_panne_id) values(5, 2, '2026-07-06', 'En panne le 06/07', 1);
