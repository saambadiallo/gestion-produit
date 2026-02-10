package sn.isi.iage.gestionproduit.controllers;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.fxml.FXML;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.util.StringConverter;
import sn.isi.iage.gestionproduit.entities.Categorie;
import sn.isi.iage.gestionproduit.entities.Produit;
import sn.isi.iage.gestionproduit.outils.Notification;
import sn.isi.iage.gestionproduit.outils.Outils;
import sn.isi.iage.gestionproduit.services.CategorieService;
import sn.isi.iage.gestionproduit.services.ProduitService;
import sn.isi.iage.gestionproduit.services.impl.CategorieImpl;
import sn.isi.iage.gestionproduit.services.impl.ProduitImpl;
import tray.notification.NotificationType;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ProduitController {

    @FXML
    private TableColumn<Produit, String> ColPu;

    @FXML
    private Button btnEffacer;

    @FXML
    private Button btnEnregister;

    @FXML
    private Button btnModifier;

    @FXML
    private Button btnSupprimer;

    @FXML
    private ComboBox<Categorie> cbbCategories;

    @FXML
    private TableColumn<Produit, String> colCategorie;

    @FXML
    private TableColumn<Produit, String> colDescription;

    @FXML
    private TableColumn<Produit, String> colId;

    @FXML
    private TableColumn<Produit, String> colLib;

    @FXML
    private TableColumn<Produit, String> colMontant;

    @FXML
    private TableColumn<Produit, Integer> colQte;

    @FXML
    private TableView<Produit> tblProduits;

    @FXML
    private Button btnCategories;

    @FXML
    private TextField txtDescrption;

    @FXML
    private TextField txtPrix;

    @FXML
    private TextField txtQte;

    @FXML
    private TextField txtlib;

    @FXML
    private TextField txtRecherche;

    CategorieService cs = new CategorieImpl();
    ProduitService ps = new ProduitImpl();

    @FXML
    void selectionner(MouseEvent event) {
        Produit p = (Produit) tblProduits.getSelectionModel().getSelectedItem();
        txtlib.setText(p.getNom());
        txtDescrption.setText(p.getDescription());
        txtPrix.setText(String.valueOf(p.getPrix()));
        txtQte.setText(String.valueOf(p.getQuantite()));
        cbbCategories.getSelectionModel().select(p.getCategorie());
        btnEnregister.setDisable(true);

    }

    @FXML
    void effacer(ActionEvent event) {
        AfficherProduit();
        clearFields();
        btnEnregister.setDisable(false);
        clearPlaceHolders();
    }

    @FXML
    void enregistrer(ActionEvent event) {
        if((verifSaisieProduit())) {
            Produit p = new Produit();
            p.setNom(txtlib.getText());
            p.setDescription(txtDescrption.getText());
            p.setPrix(Double.parseDouble(txtPrix.getText()));
            p.setQuantite(Integer.parseInt(txtQte.getText()));
            Categorie c = cbbCategories.getValue();
            p.setCategorie(c);
            if (ps.addProduit(p)) {
                Notification.showNotification(NotificationType.SUCCESS, "Ajout de produit", "Ajout reussi");
            } else {
                Notification.showNotification(NotificationType.ERROR, "Erreur", "Erreur");
            }
            AfficherProduit();
            clearFields();
        }else {
            Notification.showNotification(NotificationType.ERROR, "Erreur", "Veillez remplir tous les champs");
        }
    }

    @FXML
    void modifier(ActionEvent event) {
        if (!(verifSaisieProduit())) {


            Produit p = tblProduits.getSelectionModel().getSelectedItem();
            p.setNom(txtlib.getText());
            p.setDescription(txtDescrption.getText());
            p.setPrix(Double.parseDouble(txtPrix.getText()));
            p.setQuantite(Integer.parseInt(txtQte.getText()));
            Categorie c = cbbCategories.getValue();
            p.setCategorie(c);
            if (ps.updateProduit(p)) {
                Notification.showNotification(NotificationType.SUCCESS, "Modification de produit", "Modification reussi");
                AfficherProduit();
                clearFields();
                btnEnregister.setDisable(false);
            } else Notification.showNotification(NotificationType.ERROR, "Erreur", "Erreur");
        }
        else Notification.showNotification(NotificationType.ERROR, "Erreur", "Veillez remplir tous les champs");
    }

    @FXML
    void supprimer(ActionEvent event) {

        Produit p = tblProduits.getSelectionModel().getSelectedItem();
        if (ps.deleteProduit(p.getId())) {
            Notification.showNotification(NotificationType.SUCCESS, " Success", "Suspression reussi");
            AfficherProduit();
            clearFields();
        }
        else Notification.showNotification(NotificationType.ERROR, "Erreur", "Suspression echouée");
    }

    @FXML
    private void initialize() throws IOException {
        chargementCbb();
        AfficherProduit();
        cbbCategories.setButtonCell(new ListCell<>(){
            @Override
            protected void updateItem(Categorie categorie, boolean empty) {
                super.updateItem(categorie, empty);
                if(categorie == null || empty){
                    setText("Selectionner une categorie");
                }else setText(categorie.getLibelle());
            }
        });

        //Recherche
        FilteredList<Produit> filteredData =
                new FilteredList<>(tblProduits.getItems(), p -> true);

        txtRecherche.textProperty().addListener((obs, oldValue, newValue) -> {
            filteredData.setPredicate(produit -> {

                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }

                String filter = newValue.toLowerCase();

                return produit.getNom().toLowerCase().contains(filter);
            });
        });

        SortedList<Produit> sortedData = new SortedList<>(filteredData);
        sortedData.comparatorProperty().bind(tblProduits.comparatorProperty());
        tblProduits.setItems(sortedData);

    }
    @FXML
    void gererCategories(ActionEvent event) throws IOException {
        Outils.load(event,"Gestion des Categories","/pages/categories.fxml");

    }

    private void chargementCbb() {

            List<Categorie> categories = new ArrayList<>();
            categories = cs.getAllCategories();
            cbbCategories.setPromptText("selectionner une categorie");
        ObservableList<Categorie> items = FXCollections.observableArrayList(categories);
            cbbCategories.setItems(items);
            cbbCategories.setConverter(new StringConverter<Categorie>() {
                @Override
                public String toString(Categorie categorie) {
                    return categorie == null ? "" : categorie.getLibelle();
                }

                @Override
                public Categorie fromString(String string) {
                    return null;
                }
            });
    }

    private void AfficherProduit() {
        List<Produit> produits = new ArrayList<>();
        produits = ps.getAllProduits();
        ObservableList<Produit> items = FXCollections.observableArrayList(produits);
        tblProduits.setItems(items);

        colId.setCellValueFactory(new PropertyValueFactory<Produit,String>("id"));
        colLib.setCellValueFactory(new PropertyValueFactory<Produit,String>("nom"));
        colDescription.setCellValueFactory(new PropertyValueFactory<Produit,String>("description"));
        colCategorie.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getCategorie().getLibelle()));
        colQte.setCellValueFactory(new PropertyValueFactory<Produit, Integer>("quantite"));
        ColPu.setCellValueFactory(new PropertyValueFactory<Produit,String>("prix"));
        colMontant.setCellValueFactory(cellData -> {
            Produit p = cellData.getValue();
            double montants = p.getPrix() * p.getQuantite();
            return new ReadOnlyObjectWrapper<>(montants).asString();
        });
    }

    private void clearFields() {
        txtPrix.clear();
        txtQte.clear();
        txtlib.clear();
        txtDescrption.clear();
        cbbCategories.getSelectionModel().clearSelection();
    }

    public boolean verifSaisieProduit() {
        boolean valide = true;
        if (txtlib.getText().trim().isEmpty()) {
            txtlib.getStyleClass().add("error");
            txtlib.setPromptText("Champ obligatoire");
            valide = false;
        } else {
            txtlib.setStyle(null);
        }

        if (txtDescrption.getText().trim().isEmpty()) {
            txtDescrption.getStyleClass().add("error");
            txtDescrption.setPromptText("Champ obligatoire");
            valide = false;
        } else {
            txtDescrption.setStyle(null);
        }
        if(txtPrix.getText().trim().isEmpty()){
            txtPrix.getStyleClass().add("error");
            txtPrix.setPromptText("Champ obligatoire");
            valide = false;
        }else {
            txtPrix.setStyle(null);
        }
        if(txtQte.getText().trim().isEmpty()){
            txtQte.getStyleClass().add("error");
            txtQte.setPromptText("Champ obligatoire");
            valide = false;
        }else{
            txtQte.setStyle(null);
        }
        if(cbbCategories.getSelectionModel().getSelectedItem() == null){
            valide = false;
        }

        return valide;
       /* return txtlib.getText().isEmpty()
                || txtDescrption.getText().isEmpty()
                || txtPrix.getText().isEmpty()
                || txtQte.getText().isEmpty()
                || cbbCategories.getSelectionModel().getSelectedItem() == null;*/
    }

    public void clearPlaceHolders(){
        txtlib.setPromptText(null);
        txtDescrption.setPromptText(null);
        txtPrix.setPromptText(null);
        txtQte.setPromptText(null);
        cbbCategories.getSelectionModel().clearSelection();
    }
}
