package ma.bibliotheque.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import ma.bibliotheque.dao.EmpruntDAO;
import ma.bibliotheque.dao.impl.EmpruntDAOImpl;
import ma.bibliotheque.model.Emprunt;
import ma.bibliotheque.model.Membre;
import ma.bibliotheque.service.BibliothequeService;
import java.util.List;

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

        membreList = FXCollections.observableArrayList(service.rechercherMembres());
        membreTable.setItems(membreList);
    }

    @FXML
    private void handleAjouter() {
        String nom = nomField.getText() == null ? "" : nomField.getText().trim();
        String prenom = prenomField.getText() == null ? "" : prenomField.getText().trim();
        String email = emailField.getText() == null ? "" : emailField.getText().trim();

        if (nom.isEmpty() || prenom.isEmpty() || email.isEmpty()) {
            showAlert("Erreur", "Veuillez remplir tous les champs (nom, prénom, email).");
            return;
        }

        Membre nouveauMembre = new Membre(nom, prenom, email);
        try {
            service.ajouterMembre(nouveauMembre);
            membreList = FXCollections.observableArrayList(service.rechercherMembres());
            membreTable.setItems(membreList);
            showAlert("Succès", "Membre ajouté avec succès!");
        } catch (Exception e) {
            String message = e.getMessage();
            if (message != null && message.contains("base de données")) {
                message += "\n\nVeuillez:\n1. Démarrer MySQL\n2. Créer la base de données 'bibliotheque'\n3. Exécuter le script SQL: src/main/java/ma/bibliotheque/sql/bibliotheque.sql";
            }
            showErrorAlert("Erreur", message);
        }
    }

    @FXML
    private void handleModifier() {
        Membre selectedMembre = membreTable.getSelectionModel().getSelectedItem();
        if (selectedMembre != null) {
            Membre updatedMembre = new Membre(selectedMembre.getId(), nomField.getText(), prenomField.getText(), emailField.getText());
            updatedMembre.setActif(membreTable.getSelectionModel().getSelectedItem().isActif());
            
            service.modifierMembre(updatedMembre);
            membreList = FXCollections.observableArrayList(service.rechercherMembres());
            membreTable.setItems(membreList);
        } else {
            showAlert("Erreur", "Veuillez sélectionner un membre à modifier.");
        }
    }

    @FXML
    private void handleActiverDesactiver() {
        Membre selectedMembre = membreTable.getSelectionModel().getSelectedItem();
        if (selectedMembre != null) {
            service.activerDesactiverMembre(selectedMembre.getId());
            membreList = FXCollections.observableArrayList(service.rechercherMembres());
            membreTable.setItems(membreList);
        } else {
            showAlert("Erreur", "Veuillez sélectionner un membre.");
        }
    }

    @FXML
    private void handleAfficherHistorique() {
        Membre selectedMembre = membreTable.getSelectionModel().getSelectedItem();
        if (selectedMembre == null) {
            showAlert("Erreur", "Veuillez sélectionner un membre.");
            return;
        }
        EmpruntDAO empruntDAO = new EmpruntDAOImpl();
        List<Emprunt> historique = empruntDAO.findByMembre(selectedMembre.getId());
        StringBuilder sb = new StringBuilder();
        sb.append("Historique d'emprunts pour ").append(selectedMembre.getNom()).append(" ").append(selectedMembre.getPrenom()).append(":\n\n");
        if (historique.isEmpty()) {
            sb.append("Aucun emprunt.");
        } else {
            for (Emprunt e : historique) {
                sb.append("Livre: ").append(e.getLivre() != null ? e.getLivre().getTitre() : "N/A");
                sb.append(" | Date emprunt: ").append(e.getDateEmprunt() != null ? e.getDateEmprunt().toString() : "N/A");
                sb.append(" | Retour prévu: ").append(e.getDateRetourPrevue() != null ? e.getDateRetourPrevue().toString() : "N/A");
                sb.append(" | Retour effectif: ").append(e.getDateRetourEffective() != null ? e.getDateRetourEffective().toString() : "En cours");
                sb.append("\n");
            }
        }
        showAlert("Historique", sb.toString());
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
    
    private void showErrorAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
