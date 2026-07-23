Insert into marque(nom) values('DELL');
Insert into marque(nom) values('HP');
Insert into marque(nom) values('LENOVO');
Insert into marque(nom) values('ACER');
Insert into modele(nom, marque_id) values('Optiplex', 1);
Insert into modele(nom, marque_id) values('Prodesk', 2);
Insert into modele(nom, marque_id) values('ThinkCentre', 3);
Insert into modele(nom, marque_id) values('Probook', 2);
Insert into modele(nom, marque_id) values('Latitude', 1);
Insert into modele(nom, marque_id) values('Precision', 1);
Insert into modele(nom, marque_id) values('ThinkCentre', 3);
Insert into modele(nom, marque_id) values('Veriton', 4);

Insert into ordinateur(modele_id, ram, disque_dur, processeur) values(1, 16, 512, 'Intel Core i7');
Insert into ordinateur(modele_id, ram, disque_dur, processeur) values(2, 8, 256, 'Intel Core i7');
Insert into ordinateur(modele_id, ram, disque_dur, processeur) values(3, 8, 512, 'Intel Core i5');
Insert into ordinateur(modele_id, ram, disque_dur, processeur) values(4, 16, 512, 'Intel Core i9');
Insert into ordinateur(modele_id, ram, disque_dur, processeur) values(5, 16, 512, 'Intel Core i5');
Insert into ordinateur(modele_id, ram, disque_dur, processeur) values(6, 16, 256, 'Intel Core i7');
Insert into ordinateur(modele_id, ram, disque_dur, processeur) values(7, 8, 256, 'Intel Core i9');
Insert into ordinateur(modele_id, ram, disque_dur, processeur) values(8, 8, 256, 'Intel Core i7');

Insert into etat(nom) values('Fonctionnel');
Insert into etat(nom) values('Non fonctionnel');
Insert into etat(nom) values('En reparation');

Insert into etat_panne (nom) values('Alimentation');
INSERT INTO etat_panne(nom) values('Carte mere');
INSERT INTO etat_panne(nom) values('Disque dur');

INSERT INTO ordinateur_etat(ordinateur_id, etat_id, date_changement, observation, etat_panne_id) values(1, 1, '2026-07-21', 'Nety Tsara', NULL);
INSERT INTO ordinateur_etat(ordinateur_id, etat_id, date_changement, observation, etat_panne_id) values(1, 2, '2026-07-22', 'Tsy nandeha tampoka', 3);
INSERT INTO ordinateur_etat(ordinateur_id, etat_id, date_changement, observation, etat_panne_id) values(1, 1, '2026-07-23', 'zay vo nety', NULL);
INSERT INTO ordinateur_etat(ordinateur_id, etat_id, date_changement, observation, etat_panne_id) values(2, 1, '2026-07-22', 'milamina', NULL);
INSERT INTO ordinateur_etat(ordinateur_id, etat_id, date_changement, observation, etat_panne_id) values(2, 2, '2026-07-23', 'tsy milamina', 1);
INSERT INTO ordinateur_etat(ordinateur_id, etat_id, date_changement, observation, etat_panne_id) values(3, 2, '2026-07-21', 'tsy nandeha', 1);
INSERT INTO ordinateur_etat(ordinateur_id, etat_id, date_changement, observation, etat_panne_id) values(3, 1, '2026-07-22', 'nandeha', NULL);
INSERT INTO ordinateur_etat(ordinateur_id, etat_id, date_changement, observation, etat_panne_id) values(3, 2, '2026-07-23', 'tsy nandeha', 2);
INSERT INTO ordinateur_etat(ordinateur_id, etat_id, date_changement, observation, etat_panne_id) values(4, 1, '2026-07-23', 'tsy misy kianina', NULL);
INSERT INTO ordinateur_etat(ordinateur_id, etat_id, date_changement, observation, etat_panne_id) values(5, 1, '2026-07-21', 'mandeha tsara', NULL);
INSERT INTO ordinateur_etat(ordinateur_id, etat_id, date_changement, observation, etat_panne_id) values(5, 2, '2026-07-23', 'tsy hay hoe aona', 3);
INSERT INTO ordinateur_etat(ordinateur_id, etat_id, date_changement, observation, etat_panne_id) values(6, 2, '2026-07-23', 'tsy mety velona mihintsiny', 1);
INSERT INTO ordinateur_etat(ordinateur_id, etat_id, date_changement, observation, etat_panne_id) values(7, 1, '2026-07-21', 'mandeha', NULL);
INSERT INTO ordinateur_etat(ordinateur_id, etat_id, date_changement, observation, etat_panne_id) values(7, 2, '2026-07-23', 'maty tampoka', 2);
INSERT INTO ordinateur_etat(ordinateur_id, etat_id, date_changement, observation, etat_panne_id) values(8, 1, '2026-07-23', 'milamina tsara', 1);

