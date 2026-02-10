package sn.isi.iage.gestionproduit.controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import sn.isi.iage.gestionproduit.entities.Categorie;
import sn.isi.iage.gestionproduit.outils.Notification;
import sn.isi.iage.gestionproduit.outils.Outils;
import sn.isi.iage.gestionproduit.services.CategorieService;
import sn.isi.iage.gestionproduit.services.impl.CategorieImpl;
import tray.notification.NotificationType;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CategorieController {

    @FXML
    private Button btnAjouter;

    @FXML
    private Button btnModifier;

    @FXML
    private Button btnSup;

    @FXML
    private Button btnProduit;

    @FXML
    private TableColumn<Categorie, String> colDesc;

    @FXML
    private TableColumn<Categorie, String> colId;

    @FXML
    private TableColumn<Categorie, String> colLib;

    @FXML
    private TableView<Categorie> tblCategorie;

    @FXML
    private TextField txtDesc;

    @FXML
    private TextField txtLib;

    @FXML
    private TextField txtRecherche;

    @FXML
    private void initialize() {
        affichage();

        // Gestion de la recherche instantanne
            FilteredList<Categorie> filteredData =
                    new FilteredList<>(tblCategorie.getItems(), p -> true);

            txtRecherche.textProperty().addListener((obs, oldValue, newValue) -> {
                filteredData.setPredicate(categorie -> {

                    if (newValue == null || newValue.isEmpty()) {
                        return true;
                    }

                    String filter = newValue.toLowerCase();

                    return categorie.getLibelle().toLowerCase().contains(filter)
                            || categorie.getDescription().toLowerCase().contains(filter);
                });
            });

            SortedList<Categorie> sortedData = new SortedList<>(filteredData);
            sortedData.comparatorProperty().bind(tblCategorie.comparatorProperty());
            tblCategorie.setItems(sortedData);
        //Fin de la recherche
    }
    CategorieService cs = new CategorieImpl();


    @FXML
    void ModifierCategorie(ActionEvent event) {
        Categorie categorie = tblCategorie.getSelectionModel().getSelectedItem();
        if (categorie != null) {
            categorie.setLibelle(txtLib.getText());
            categorie.setDescription(txtDesc.getText());
            cs.modifierCategorie(categorie);
            affichage();
            clearFields();
            btnAjouter.setDisable(false);
        }else {
            Notification.showNotification(NotificationType.ERROR,"erreur","error");
        }


    }


    @FXML
    void SuprimerCategorie(ActionEvent event) {
        Categorie categorie = tblCategorie.getSelectionModel().getSelectedItem();
        if (categorie != null) {

            boolean ok = Notification.getConfirmation("supression","Voulez vous vraiment supprimer cette categorie");
            if(ok){
                cs.supprimerCategorie(categorie.getId());
                affichage();
                clearFields();
                btnAjouter.setDisable(false);
            }

        }

    }

    @FXML
    void ajouterCategorie(ActionEvent event) {
        if(verifSaisie()) {
            Categorie categorie = new Categorie();
            categorie.setLibelle(txtLib.getText());
            categorie.setDescription(txtDesc.getText());
            if(cs.AjouterCategorie(categorie)) {
                Notification.showNotification(NotificationType.SUCCESS,"Ajout","Ajout reussi");
                clearFields();
                clearPlaceHolders();
                affichage();
            }else  {
                Notification.showNotification(NotificationType.ERROR,"Erreur","Erreur");
            }

        }

    }
    @FXML
    void selectionner(MouseEvent event) {
        Categorie categorie = (Categorie) tblCategorie.getSelectionModel().getSelectedItem();
        if(categorie != null) {
            txtLib.setText(categorie.getLibelle());
            txtDesc.setText(categorie.getDescription());
            btnAjouter.setDisable(true);
            btnSup.setDisable(false);
            btnModifier.setDisable(false);

        }else{
            Notification.showNotification(NotificationType.ERROR,"Erreur","Erreur");
        }

    }

    @FXML
    void effacer(ActionEvent event) {
        clearFields();
        btnAjouter.setDisable(false);
    }

    @FXML
    void retourAuxProduits(ActionEvent event) throws IOException {

        Outils.load(event,"Gestion des produits","/pages/produits.fxml");

    }

    private void affichage(){
        List<Categorie> categories = new ArrayList<>();
        categories = cs.getAllCategories();
        ObservableList<Categorie> items = FXCollections.observableArrayList(categories);
        tblCategorie.setItems(items);

        colId.setCellValueFactory(new PropertyValueFactory<Categorie,String>("id"));
        colLib.setCellValueFactory(new PropertyValueFactory<Categorie,String>("libelle"));
        colDesc.setCellValueFactory(new PropertyValueFactory<Categorie,String>("description"));
        btnSup.setDisable(true);
        btnModifier.setDisable(true);
    }


    private boolean verifSaisie(){
        boolean valide = true;
        if (txtLib.getText().trim().isEmpty()) {
            txtLib.getStyleClass().add("error");
            txtLib.setPromptText("Champ obligatoire");
            valide = false;
        } else {
            txtLib.setStyle(null);
        }

        if (txtDesc.getText().trim().isEmpty()) {
            txtDesc.getStyleClass().add("error");
            txtDesc.setPromptText("Champ obligatoire");
            valide = false;
        } else {
            txtDesc.setStyle(null);
        }

        return valide;
    }

    private void clearFields() {
        tblCategorie.getSelectionModel().clearSelection();
        txtLib.setText("");
        txtDesc.setText("");
    }
    private void clearPlaceHolders(){
        txtLib.setPromptText(null);
        txtDesc.setPromptText(null);
    }


}
