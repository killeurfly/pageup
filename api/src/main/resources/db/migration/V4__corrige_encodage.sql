-- Les données reprises de l'ancienne base ont été chargées en latin1 puis
-- réencodées en UTF-8 (mojibake : « Ã© » au lieu de « é »).
-- On réinterprète les octets : texte → latin1 → octets bruts → UTF-8.
UPDATE livre
SET titre = CONVERT(CAST(CONVERT(titre USING latin1) AS BINARY) USING utf8mb4)
WHERE titre COLLATE utf8mb4_bin LIKE '%Ã%';

UPDATE auteur
SET nom = CONVERT(CAST(CONVERT(nom USING latin1) AS BINARY) USING utf8mb4)
WHERE nom COLLATE utf8mb4_bin LIKE '%Ã%';