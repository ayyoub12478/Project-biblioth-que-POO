CREATE TABLE emprunts (
    id INT AUTO_INCREMENT PRIMARY KEY,
    date_emprunt DATE NOT NULL,
    date_retour_prevue DATE NOT NULL,
    date_retour_effective DATE,
    livre_isbn VARCHAR(20) NOT NULL,
    membre_id INT NOT NULL
);
