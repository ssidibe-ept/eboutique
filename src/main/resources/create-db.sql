-- Création de la base de données (si ce n'est pas déjà fait)
CREATE DATABASE IF NOT EXISTS e_boutique;
USE e_boutique;

-- Création de la table categorie
CREATE TABLE IF NOT EXISTS categorie (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(255) NOT NULL
);

-- Insertion d'une catégorie avec ton nom/prénom
INSERT INTO categorie(nom) VALUES ('ELECTROMENAGER-SOW-BETTY');

-- Création de la table produit
CREATE TABLE IF NOT EXISTS produit (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(255) NOT NULL,
    prix DECIMAL(10,2) NOT NULL,
    id_categorie INT,
    FOREIGN KEY (id_categorie) REFERENCES categorie(id)
);

-- Insertion de quelques produits pour la catégorie
INSERT INTO produit(nom, prix, id_categorie) VALUES ('Mixeur', 25000.00, 1);
INSERT INTO produit(nom, prix, id_categorie) VALUES ('Réfrigérateur', 120000.00, 1);
INSERT INTO produit(nom, prix, id_categorie) VALUES ('Cafetière', 15000.00, 1);
