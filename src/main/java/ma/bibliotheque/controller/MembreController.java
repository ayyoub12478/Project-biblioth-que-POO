package ma.bibliotheque.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import ma.bibliotheque.model.Membre;
import ma.bibliotheque.service.BibliothequeService;

public class MembreController {

    @FXML
    private TextField nomField;
    @FXML
    private TextField prenomField;
    @FXML
    private TextField emailField;
    @FXML
    private TableView<Membre> membreTable;
    @FXML
    private TableColumn<Membre, Integer> idColumn;
    @FXML
    private TableColumn<Membre, String> nomColumn;
    @FXML
    private TableColumn<Membre, String> prenomColumn;
    @FXML
    private TableColumn<Membre, String> emailColumn;
    @FXML
    private TableColumn<Membre, Boolean> actifColumn;

    private BibliothequeService service;
    private ObservableList<Membre> membreList;

    public MembreController() {
        this.service = new BibliothequeService();
    }

    @FXML
    public void initialize() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nomColumn.setCellValueFactory(new PropertyValueFactory<>("nom"));
        prenomColumn.setCellValueFactory(new PropertyValueFactory<>("prenom"));
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        actifColumn.setCellValueFactory(new PropertyValueFactory<>("actif"));

        chargerMembres();
    }

    private void chargerMembres() {
        membreList = FXCollections.observableArrayList(service.rechercherMembres());
        membreTable.setItems(membreList);
    }

    @FXML
    private void handleAjouter() {
        String nom = nomField.getText();
        String prenom = prenomField.getText();
        String email = emailField.getText();

        Membre nouveauMembre = new Membre(nom, prenom, email);
        try {
            service.ajouterMembre(nouveauMembre);
            chargerMembres();
            clearFields();
        } catch (Exception e) {
            showAlert("Erreur", e.getMessage());
        }
    }

    @FXML
    private void handleModifier() {
        Membre selectedMembre = membreTable.getSelectionModel().getSelectedItem();
        if (selectedMembre != null) {
            Membre updatedMembre = new Membre(selectedMembre.getId(), nomField.getText(), prenomField.getText(), emailField.getText());
            updatedMembre.setActif(membreTable.getSelectionModel().getSelectedItem().isActif());
            
            service.modifierMembre(updatedMembre);
            chargerMembres();
            clearFields();
        } else {
            showAlert("Erreur", "Veuillez sélectionner un membre à modifier.");
        }
    }

    @FXML
    private void handleActiverDesactiver() {
        Membre selectedMembre = membreTable.getSelectionModel().getSelectedItem();
        if (selectedMembre != null) {
            service.activerDesactiverMembre(selectedMembre.getId());
            chargerMembres();
        } else {
            showAlert("Erreur", "Veuillez sélectionner un membre.");
        }
    }

    @FXML
    private void handleTableClick() {
        Membre selectedMembre = membreTable.getSelectionModel().getSelectedItem();
        if (selectedMembre != null) {
            nomField.setText(selectedMembre.getNom());
            prenomField.setText(selectedMembre.getPrenom());
            emailField.setText(selectedMembre.getEmail());
        }
    }

    private void clearFields() {
        nomField.clear();
        prenomField.clear();
        emailField.clear();
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
