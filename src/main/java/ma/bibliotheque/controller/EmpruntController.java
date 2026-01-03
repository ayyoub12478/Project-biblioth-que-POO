package ma.bibliotheque.controller;

import javafx.fxml.FXML;
import ma.bibliotheque.model.Livre;
import ma.bibliotheque.model.Membre;
import ma.bibliotheque.service.EmpruntService;

public class EmpruntController {

    private EmpruntService empruntService = new EmpruntService();

    private Livre livre;
    private Membre membre;

    @FXML
    void handleEmprunter() {

        if (livre == null || membre == null) {
            showError("Veuillez sélectionner un livre et un membre.");
            return;
        }

        try {
            empruntService.emprunterLivre(livre, membre);
            showSuccess("Emprunt enregistré");
        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    private void showSuccess(String message) {
        System.out.println(message);
    }

    private void showError(String message) {
        System.err.println(message);
    }
}
