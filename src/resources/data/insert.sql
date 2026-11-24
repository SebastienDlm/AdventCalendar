--Thêmes
INSERT INTO Theme (nomTh) VALUES ('Moi, quand je me réincarne en Slime');
INSERT INTO Theme (nomTh) VALUES ('Naruto');
INSERT INTO Theme (nomTh) VALUES ('Jeux vidéo');


--Cadeaux
insert into Cadeau (nomC, image, code) VALUES ('Moi, quand je me réincarne en Slime - Tome 31 | Ed. Momie', 'Tome 31 Ed. Momie.png', '00000-00000-00000');


--Annees
insert into Annee (year, idTh) values (2026, 1);


--Jours
insert into Jour (numero, ouverte, year, idC) values (1, 'F', 2026, 1);