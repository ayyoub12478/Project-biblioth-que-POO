package ma.bibliotheque.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ma.bibliotheque.dao.EmpruntDAO;
import ma.bibliotheque.dao.LivreDAO;
import ma.bibliotheque.dao.MembreDAO;
import ma.bibliotheque.dao.impl.EmpruntDAOImpl;
import ma.bibliotheque.dao.impl.LivreDAOImpl;
import ma.bibliotheque.dao.impl.MembreDAOImpl;
import ma.bibliotheque.model.Emprunt;
import ma.bibliotheque.model.Livre;
import ma.bibliotheque.model.Membre;
import ma.bibliotheque.service.EmpruntService;

public class EmpruntController {

    @FXML private TextField isbnField;
    @FXML private TextField membreIdField;
    @FXML private TextField empruntIdField;
    @FXML private Label messageLabel;

    private final EmpruntService empruntService = new EmpruntService();
    private final LivreDAO livreDAO = new LivreDAOImpl();
    private final EmpruntDAO empruntDAO = new EmpruntDAOImpl();
    private final MembreDAO membreDAO = new MembreDAOImpl();

    @FXML
    void handleEmprunter() {
        String isbn = isbnField.getText() == null ? "" : isbnField.getText().trim();
        String membreIdText = membreIdField.getText() == null ? "" : membreIdField.getText().trim();

        try {
            if (isbn.isEmpty() || membreIdText.isEmpty()) {
                showError("Livre ou membre manquant.");
                return;
            }

            int membreId = Integer.parseInt(membreIdText);
            Livre livre = livreDAO.findById(isbn);
            if (livre == null) {
                showError("Livre introuvable.");
                return;
            }

            Membre membre = membreDAO.findById(membreId);
            if (membre == null) {
                showError("Membre introuvable.");
                return;
            }
            empruntService.emprunterLivre(livre, membre);
            showSuccess("Emprunt enregistre.");
        } catch (NumberFormatException e) {
            showError("Id membre invalide.");
        } catch (Exception e) {
            showError(e.getMessage() == null ? "Erreur lors de l'emprunt." : e.getMessage());
        }
    }

    @FXML
    void handleRetourner() {
        String empruntIdText = empruntIdField.getText() == null ? "" : empruntIdField.getText().trim();

        try {
            if (empruntIdText.isEmpty()) {
                showError("Id emprunt manquant.");
                return;
            }

            int empruntId = Integer.parseInt(empruntIdText);
            Emprunt emprunt = empruntDAO.findById(empruntId);
            if (emprunt == null) {
                showError("Emprunt introuvable.");
                return;
            }

            double penalite = empruntService.retournerLivre(emprunt);
            if (penalite > 0) {
                showSuccess("Retour enregistre. Penalite: " + penalite + " DH");
            } else {
                showSuccess("Retour enregistre. Aucune penalite.");
            }
        } catch (NumberFormatException e) {
            showError("Id emprunt invalide.");
        } catch (Exception e) {
            showError(e.getMessage() == null ? "Erreur lors du retour." : e.getMessage());
        }
    }

    private void showSuccess(String message) {
        if (messageLabel != null) {
            messageLabel.setText(message);
        }
        System.out.println(message);
    }

    private void showError(String message) {
        if (messageLabel != null) {
            messageLabel.setText(message);
        }
        System.err.println(message);
    }
}
