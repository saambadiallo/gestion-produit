package sn.isi.iage.gestionproduit.controllers;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.mindrot.jbcrypt.BCrypt;
import sn.isi.iage.gestionproduit.entities.User;
import sn.isi.iage.gestionproduit.outils.HashPass;
import sn.isi.iage.gestionproduit.outils.Notification;
import sn.isi.iage.gestionproduit.outils.Outils;
import sn.isi.iage.gestionproduit.services.IUser;
import sn.isi.iage.gestionproduit.services.impl.UserImpl;
import tray.notification.NotificationType;
import tray.notification.TrayNotification;

import java.io.IOException;

public class LoginController {

    @FXML
    private Button btnLog;

    @FXML
    private Button btnQuitter;

    @FXML
    private TextField txtPassword;

    @FXML
    private TextField txtUsername;

    IUser iUser = new UserImpl();

    @FXML
    void quitter(ActionEvent event) {
        Platform.exit();
    }

    @FXML
    void soumettre(ActionEvent event) throws IOException {
        if (!(verifSaisie())){
            String username = txtUsername.getText();
            String password = txtPassword.getText();

            User user = verifLogin(username, password);
            if (user != null) {
                Notification.showNotification(NotificationType.SUCCESS,"Conexion","Connexion reussi !!!!");
                Outils.load(event,"Gestion des produits","/pages/produits.fxml");
            }
            else Notification.showNotification(NotificationType.ERROR,"Conexion","Identifiant ou mot de passe incorrect");

        }
        else {
            Notification.showNotification(NotificationType.WARNING,"Conexion","veillez remplir tout le formulaire !!!!");

        }
        clearFields();


    }

    private void clearFields() {
        txtUsername.clear();
        txtPassword.clear();
    }
    private boolean verifSaisie(){
        return  txtUsername.getText().isEmpty() || txtPassword.getText().isEmpty();
    }
    private User verifLogin(String username, String password){

        User user = iUser.getUserByUsername(username);
        if (user != null) {
            if(HashPass.checkPassword(password, user.getPassword())) {
                return user;
            }
        }
        return null;
    }

}
