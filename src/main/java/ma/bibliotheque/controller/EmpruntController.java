package ma.bibliotheque.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import java.text.SimpleDateFormat;
import java.util.List;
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
    @FXML private TableView<Emprunt> empruntsTable;
    @FXML private TableColumn<Emprunt, String> idColumn;
    @FXML private TableColumn<Emprunt, String> livreColumn;
    @FXML private TableColumn<Emprunt, String> membreColumn;
    @FXML private TableColumn<Emprunt, String> dateEmpruntColumn;
    @FXML private TableColumn<Emprunt, String> dateRetourPrevueColumn;
    @FXML private TableColumn<Emprunt, String> dateRetourEffectiveColumn;

    private final EmpruntService empruntService = new EmpruntService();
    private final LivreDAO livreDAO = new LivreDAOImpl();
    private final EmpruntDAO empruntDAO = new EmpruntDAOImpl();
    private final MembreDAO membreDAO = new MembreDAOImpl();
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

    @FXML
    private void initialize() {
        if (empruntsTable == null) {
            return;
        }
        idColumn.setCellValueFactory(data -> new SimpleStringProperty(String.valueOf(data.getValue().getId())));
        livreColumn.setCellValueFactory(data -> new SimpleStringProperty(getLivreId(data.getValue())));
        membreColumn.setCellValueFactory(data -> new SimpleStringProperty(getMembreId(data.getValue())));
        dateEmpruntColumn.setCellValueFactory(data -> new SimpleStringProperty(formatDate(data.getValue().getDateEmprunt())));
        dateRetourPrevueColumn.setCellValueFactory(data -> new SimpleStringProperty(formatDate(data.getValue().getDateRetourPrevue())));
        dateRetourEffectiveColumn.setCellValueFactory(data -> new SimpleStringProperty(formatDate(data.getValue().getDateRetourEffective())));
        empruntsTable.setPlaceholder(new Label("Aucun emprunt a afficher."));
        refreshEmprunts();
    }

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
            refreshEmprunts();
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
            refreshEmprunts();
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

    private void refreshEmprunts() {
        if (empruntsTable == null) {
            return;
        }
        List<Emprunt> emprunts = empruntDAO.findAll();
        ObservableList<Emprunt> items = FXCollections.observableArrayList(emprunts);
        empruntsTable.setItems(items);
    }

    private String formatDate(java.util.Date date) {
        if (date == null) {
            return "-";
        }
        return dateFormat.format(date);
    }

    private String getLivreId(Emprunt emprunt) {
        Livre livre = emprunt.getLivre();
        if (livre == null || livre.getId() == null) {
            return "-";
        }
        return livre.getId();
    }

    private String getMembreId(Emprunt emprunt) {
        Membre membre = emprunt.getMembre();
        if (membre == null) {
            return "-";
        }
        return String.valueOf(membre.getId());
    }
}
