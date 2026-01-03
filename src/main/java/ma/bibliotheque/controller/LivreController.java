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
        data.setAll(service.rechercherLivre(mot));
    }


    @FXML
    private void ajouterLivre() {
        Livre livre = new Livre(
                txtId.getText(),
                txtTitre.getText(),
                txtAuteur.getText(),
                Integer.parseInt(txtAnnee.getText())
        );
        service.ajouterLivre(livre);
        data.add(livre);
    }

    @FXML
    private void supprimerLivre() {
        Livre selected = tableLivres.getSelectionModel().getSelectedItem();
        if (selected != null) {
            service.supprimerLivre(selected.getId());
            data.remove(selected);
        }
    }
    
    @FXML
    private void afficherDisponibles() {
        data.setAll(service.getLivresDisponibles());
    }

    @FXML
    private void refreshDisponibles() {
        data.setAll(service.getLivresDisponibles());
    }

}
