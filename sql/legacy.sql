-- Base de l'ancienne version du site (avant le stagiaire) : une seule table, des données à reprendre
CREATE TABLE livres (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(255),
    auteur VARCHAR(255),
    prix DOUBLE,
    stock INT
);
INSERT INTO livres (nom, auteur, prix, stock) VALUES
 ('Dune', 'Frank Herbert', 12.5, 4),
 ('Fondation', 'Isaac Asimov', 9.9, 0),
 ('Hypérion', 'Dan Simmons', 11.0, 2),
 ('Le Problème à trois corps', 'Liu Cixin', 10.5, 7),
 ('dune ', 'F. Herbert', 12.5, 1);
