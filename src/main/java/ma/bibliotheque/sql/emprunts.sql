CREATE TABLE emprunts (
    id INT AUTO_INCREMENT PRIMARY KEY,
    date_emprunt DATE NOT NULL,
    date_retour_prevue DATE NOT NULL,
    date_retour_effective DATE,
    livre_isbn VARCHAR(20) NOT NULL,
    membre_id INT NOT NULL
);

INSERT INTO emprunts (date_emprunt, date_retour_prevue, date_retour_effective, livre_isbn, membre_id) VALUES
('2024-01-10', '2024-01-24', NULL, '978-123456', 1),
('2024-01-05', '2024-01-19', '2024-01-20', '978-222222', 2),
('2024-02-01', '2024-02-15', NULL, '978-333333', 1);
