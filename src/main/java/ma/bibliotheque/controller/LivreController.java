package ma.bibliotheque.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import ma.bibliotheque.model.Livre;
import ma.bibliotheque.service.BibliothequeService;

public class LivreController {
    @FXML private TableView<Livre> tableLivres;
    @FXML private TableColumn<Livre, String> colId;
    @FXML private TableColumn<Livre, String> colTitre;
    @FXML private TableColumn<Livre, String> colAuteur;
    @FXML private TableColumn<Livre, Boolean> colDisponible;
    @FXML private TextField txtId;
    @FXML private TextField txtTitre;
    @FXML private TextField txtAuteur;
    @FXML private TextField txtAnnee;
    @FXML private TextField txtRecherche;

    private final BibliothequeService service = new BibliothequeService();
    private final ObservableList<Livre> data = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(c ->
                new javafx.beans.property.SimpleStringProperty(c.getValue().getId()));
        colTitre.setCellValueFactory(c ->
                new javafx.beans.property.SimpleStringProperty(c.getValue().getTitre()));
        colAuteur.setCellValueFactory(c ->
                new javafx.beans.property.SimpleStringProperty(c.getValue().getAuteur()));
        colDisponible.setCellValueFactory(c ->
                new javafx.beans.property.SimpleBooleanProperty(c.getValue().isDisponible()));

        tableLivres.setItems(data);
        data.addAll(service.getTousLesLivres());
    }
    @FXML
    private void rechercherLivre() {
        String mot = txtRecherche.getText();
        if (mot == null || mot.trim().isEmpty()) {
            data.setAll(service.getTousLesLivres());
        } else {
            data.setAll(service.rechercherLivre(mot));
        }
    }


    @FXML
    private void ajouterLivre() {
        String id = txtId.getText().trim();
        String titre = txtTitre.getText().trim();
        String auteur = txtAuteur.getText().trim();
        String anneeText = txtAnnee.getText().trim();
        
        if (id.isEmpty() || titre.isEmpty() || auteur.isEmpty() || anneeText.isEmpty()) {
            return;
        }
        
        try {
            int annee = Integer.parseInt(anneeText);
            Livre livre = new Livre(id, titre, auteur, annee);
            service.ajouterLivre(livre);
            data.setAll(service.getTousLesLivres());
        } catch (NumberFormatException e) {
        } catch (Exception e) {
        }
    }

    @FXML
    private void modifierLivre() {
        Livre selected = tableLivres.getSelectionModel().getSelectedItem();
        if (selected == null) {
            return;
        }
        
        String titre = txtTitre.getText().trim();
        String auteur = txtAuteur.getText().trim();
        String anneeText = txtAnnee.getText().trim();
        
        if (titre.isEmpty() || auteur.isEmpty() || anneeText.isEmpty()) {
            return;
        }
        
        try {
            int annee = Integer.parseInt(anneeText);
            Livre livre = new Livre(selected.getId(), titre, auteur, annee);
            livre.setDisponible(selected.isDisponible());
            service.modifierLivre(livre);
            data.setAll(service.getTousLesLivres());
        } catch (NumberFormatException e) {
        } catch (Exception e) {
        }
    }

    @FXML
    private void supprimerLivre() {
        Livre selected = tableLivres.getSelectionModel().getSelectedItem();
        if (selected == null) {
            return;
        }
        
        try {
            service.supprimerLivre(selected.getId());
            data.setAll(service.getTousLesLivres());
        } catch (Exception e) {
        }
    }


}

