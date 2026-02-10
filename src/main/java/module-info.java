module sn.isi.iage.gestionproduit {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires jbcrypt;
    requires TrayNotification;
    requires static lombok;
    requires java.desktop;

    opens sn.isi.iage.gestionproduit to javafx.fxml;
    exports sn.isi.iage.gestionproduit;
    opens sn.isi.iage.gestionproduit.controllers;
    exports sn.isi.iage.gestionproduit.controllers;
    exports sn.isi.iage.gestionproduit.entities;
    opens sn.isi.iage.gestionproduit.entities;

}