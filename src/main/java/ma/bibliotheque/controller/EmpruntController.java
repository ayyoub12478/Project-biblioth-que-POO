package ma.bibliotheque.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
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
    }

    @FXML
    private void handleEmprunter() {
        String isbn = isbnField.getText() == null ? "" : isbnField.getText().trim();
        String membreIdText = membreIdField.getText() == null ? "" : membreIdField.getText().trim();

            if (isbn.isEmpty() || membreIdText.isEmpty()) {
                return;
            }

        try {
            int membreId = Integer.parseInt(membreIdText);
            Livre livre = livreDAO.findById(isbn);
            if (livre == null) {
                return;
            }

            Membre membre = membreDAO.findById(membreId);
            if (membre == null) {
                return;
            }
            
            empruntService.emprunterLivre(livre, membre);
            refreshEmprunts();
        } catch (NumberFormatException e) {
        } catch (Exception e) {
        }
    }

    @FXML
    private void handleRetourner() {
        String empruntIdText = empruntIdField.getText() == null ? "" : empruntIdField.getText().trim();

            if (empruntIdText.isEmpty()) {
                return;
            }

        try {
            int empruntId = Integer.parseInt(empruntIdText);
            Emprunt emprunt = empruntDAO.findById(empruntId);
            if (emprunt == null) {
                return;
            }

            empruntService.retournerLivre(emprunt);
            refreshEmprunts();
        } catch (NumberFormatException e) {
        } catch (Exception e) {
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
}
