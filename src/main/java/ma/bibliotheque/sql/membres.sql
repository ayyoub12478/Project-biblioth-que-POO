CREATE TABLE membres (
    id INT PRIMARY KEY,
    nom VARCHAR(100),
    prenom VARCHAR(100),
    email VARCHAR(150),
    actif BOOLEAN
);

INSERT INTO membres (id, nom, prenom, email, actif) VALUES
(1, 'Ali', 'Hassan', 'ali@example.com', true),
(2, 'Sara', 'El Idrissi', 'sara@example.com', true),
(3, 'Youssef', 'Kamal', 'youssef@example.com', false);
