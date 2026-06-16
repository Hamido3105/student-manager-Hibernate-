CREATE DATABASE IF NOT EXISTS studentdb;
USE studentdb;

CREATE TABLE IF NOT EXISTS students (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    nom      VARCHAR(100) NOT NULL,
    prenom   VARCHAR(100) NOT NULL,
    email    VARCHAR(150) NOT NULL UNIQUE,
    age      INT          NOT NULL,
    niveau   VARCHAR(50)  NOT NULL,
    filiere  VARCHAR(100) NOT NULL
);

INSERT INTO students (nom, prenom, email, age, niveau, filiere) VALUES
('Alami',   'Youssef',  'youssef.alami@est.ma',   20, 'DUT2', 'ISIL'),
('Benali',  'Fatima',   'fatima.benali@est.ma',   21, 'DUT1', 'GI'),
('Chraibi', 'Mohamed',  'mohamed.chraibi@est.ma', 22, 'DUT2', 'GC'),
('Daoudi',  'Khadija',  'khadija.daoudi@est.ma',  20, 'DUT1', 'ISIL'),
('Erraji',  'Hamid',    'hamid.erraji@est.ma',    23, 'DUT2', 'GE');