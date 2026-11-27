-- 1. Les auteurs, sans espaces parasites
INSERT INTO auteur (nom)
SELECT DISTINCT TRIM(auteur)
FROM livres
WHERE auteur IS NOT NULL AND TRIM(auteur) <> '';

-- 2. Un livre par titre normalisé : on additionne les stocks des doublons,
--    on garde le prix le plus élevé, et le titre et l'auteur de la ligne la plus ancienne
INSERT INTO livre (titre, prix, stock, auteur_id)
SELECT TRIM(premier.nom), g.prix, g.stock, a.id
FROM (
  SELECT MIN(id) AS id, MAX(COALESCE(prix, 0)) AS prix, SUM(COALESCE(stock, 0)) AS stock
  FROM livres
  GROUP BY LOWER(TRIM(nom))
) g
JOIN livres premier ON premier.id = g.id
LEFT JOIN auteur a ON a.nom = TRIM(premier.auteur);

-- 3. On archive l'ancienne table au lieu de la supprimer
RENAME TABLE livres TO livres_legacy;