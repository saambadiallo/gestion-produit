package sn.isi.iage.gestionproduit.outils;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.util.Duration;
import tray.notification.NotificationType;
import tray.notification.TrayNotification;

public class Notification {

    public static void showNotification(NotificationType notificationType, String titre, String message){
        NotificationType type = notificationType;
        TrayNotification tray = new TrayNotification();
        tray.setTitle(titre);
        tray.setMessage(message);
        tray.setNotificationType(type);
        tray.showAndDismiss(Duration.seconds(2));
    }

    public static void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
    public static boolean getConfirmation(String title, String message) {
        ButtonType OUI = new ButtonType("OUI");
        ButtonType NON = new ButtonType("NON");
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(title);
        alert.setHeaderText(title);
        alert.setContentText(message);
        alert.getButtonTypes().setAll(OUI, NON);
        alert.showAndWait();
        return alert.getResult() == OUI;
    }
}
