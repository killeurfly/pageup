CREATE TABLE auteur (
  id  BIGINT AUTO_INCREMENT PRIMARY KEY,
  nom VARCHAR(150) NOT NULL UNIQUE
);

CREATE TABLE livre (
  id             BIGINT AUTO_INCREMENT PRIMARY KEY,
  titre          VARCHAR(255) NOT NULL,
  isbn           VARCHAR(13) UNIQUE,
  prix           DECIMAL(10,2) NOT NULL CHECK (prix >= 0),
  stock          INT NOT NULL DEFAULT 0 CHECK (stock >= 0),
  annee_parution INT,
  auteur_id      BIGINT,
  CONSTRAINT fk_livre_auteur FOREIGN KEY (auteur_id) REFERENCES auteur(id)
);