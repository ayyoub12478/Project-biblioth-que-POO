-- Création de la base de données (si elle n'existe pas)
CREATE DATABASE IF NOT EXISTS bibliotheque;
USE bibliotheque;

-- Création de la table membres
CREATE TABLE IF NOT EXISTS membres (
    id INT PRIMARY KEY,
    nom VARCHAR(100),
    prenom VARCHAR(100),
    email VARCHAR(150),
    actif BOOLEAN
);


-- Création de la table livres
CREATE TABLE IF NOT EXISTS livres (
    id VARCHAR(20) PRIMARY KEY,
    titre VARCHAR(100),
    auteur VARCHAR(100),
    annee INT,
    disponible BOOLEAN
);

-- Création de la table emprunts
CREATE TABLE IF NOT EXISTS emprunts (
    id INT AUTO_INCREMENT PRIMARY KEY,
    date_emprunt DATE NOT NULL,
    date_retour_prevue DATE NOT NULL,
    date_retour_effective DATE,
    livre_isbn VARCHAR(20) NOT NULL,
    membre_id INT NOT NULL
);

-- Insertion de données d'exemple pour les membres
INSERT INTO membres (id, nom, prenom, email, actif) VALUES
(1, 'Ali', 'Hassan', 'ali@example.com', true),
(2, 'Sara', 'El Idrissi', 'sara@example.com', true),
(3, 'Youssef', 'Kamal', 'youssef@example.com', false);

-- Insertion de données d'exemple pour les emprunts
INSERT INTO emprunts (date_emprunt, date_retour_prevue, date_retour_effective, livre_isbn, membre_id) VALUES
('2025-01-10', '2025-01-25', NULL, '978-123456', 1),
('2025-01-05', '2025-01-19', '2025-01-20', '978-222222', 2),
('2025-02-01', '2025-02-15', NULL, '978-333333', 1);

