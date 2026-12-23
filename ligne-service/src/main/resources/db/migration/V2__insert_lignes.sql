INSERT INTO ligne (numero, nom, depart, arrivee) VALUES
 ('12', 'Hay Riadh - Sahloul',      'Hay Riadh 5',   'Sahloul'),
 ('5',  'Sousse Centre - Kantaoui', 'Bab Jedid',     'Port El Kantaoui');

INSERT INTO station (nom, ordre, latitude, longitude, ligne_id) VALUES
 ('Hay Riadh 5',     1, 35.8040, 10.6160, 1),
 ('Cité Erriadh',    2, 35.8085, 10.6100, 1),
 ('Khezama',         3, 35.8330, 10.6050, 1),
 ('Sahloul',         4, 35.8390, 10.5930, 1),
 ('Bab Jedid',       1, 35.8270, 10.6380, 2),
 ('Boujaafar',       2, 35.8350, 10.6400, 2),
 ('Port El Kantaoui',3, 35.8920, 10.5960, 2);
