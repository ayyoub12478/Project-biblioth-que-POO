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
import ma.bibliotheque.exception.LimiteEmpruntDepasseeException;
import ma.bibliotheque.exception.LivreIndisponibleException;
import ma.bibliotheque.exception.MembreInactifException;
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
        refreshEmprunts();
        showMessage("");
    }

    @FXML
    private void handleEmprunter() {
        showMessage("");
        String isbn = isbnField.getText() == null ? "" : isbnField.getText().trim();
        String membreIdText = membreIdField.getText() == null ? "" : membreIdField.getText().trim();

        if (isbn.isEmpty() || membreIdText.isEmpty()) {
            showMessage("Veuillez remplir ISBN et ID membre.");
            return;
        }

        try {
            int membreId = Integer.parseInt(membreIdText);
            Livre livre = livreDAO.findById(isbn);
            if (livre == null) {
                showMessage("Livre introuvable.");
                return;
            }

            Membre membre = membreDAO.findById(membreId);
            if (membre == null) {
                showMessage("Membre introuvable.");
                return;
            }
            
            empruntService.emprunterLivre(livre, membre);
            refreshEmprunts();
            showMessage("Emprunt effectue.");
        } catch (NumberFormatException e) {
            showMessage("ID membre invalide.");
        } catch (LivreIndisponibleException | MembreInactifException | LimiteEmpruntDepasseeException e) {
            showMessage(e.getMessage());
        } catch (Exception e) {
            showMessage("Erreur lors de l'emprunt.");
        }
    }

    @FXML
    private void handleRetourner() {
        showMessage("");
        String empruntIdText = empruntIdField.getText() == null ? "" : empruntIdField.getText().trim();

        if (empruntIdText.isEmpty()) {
            showMessage("Veuillez saisir ID emprunt.");
            return;
        }

        try {
            int empruntId = Integer.parseInt(empruntIdText);
            Emprunt emprunt = empruntDAO.findById(empruntId);
            if (emprunt == null) {
                showMessage("Emprunt introuvable.");
                return;
            }

            double penalite = empruntService.retournerLivre(emprunt);
            refreshEmprunts();
            if (penalite > 0) {
                showMessage("Retour effectue. Penalite: " + penalite);
            } else {
                showMessage("Retour effectue.");
            }
        } catch (NumberFormatException e) {
            showMessage("ID emprunt invalide.");
        } catch (Exception e) {
            showMessage("Erreur lors du retour.");
        }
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

    private void showMessage(String message) {
        if (messageLabel != null) {
            messageLabel.setText(message);
        }
    }
}
