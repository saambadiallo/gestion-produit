package sn.isi.iage.gestionproduit;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.mindrot.jbcrypt.BCrypt;
import sn.isi.iage.gestionproduit.entities.User;
import sn.isi.iage.gestionproduit.services.IUser;
import sn.isi.iage.gestionproduit.services.impl.UserImpl;

import java.io.IOException;

public class App extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("/pages/login.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        //Parent parent = FXMLLoader.load(getClass().getResource("/pages/login.fxml"));
        //Scene scene = new Scene(parent);
        stage.setTitle("login!");
        stage.setScene(scene);
        stage.show();

    }



   /*public static void main(String[] args) {
       String password = BCrypt.hashpw("admin", BCrypt.gensalt());

        User user = new UserImpl();
        user.setUsername("admin2");
        user.setPassword(password);
        user.setFirstName("admin");
        user.setLastName("admin");

        IUser iUser = new UserImpl();

        //iUser.addUser(user);
        iUser.deleteUser(1);

       /*user = iUser.getUserByUsername("admin");
       // user = iUser.getUserById(1);
        System.out.println("user = " + user.getUsername());
        //launch(args);
    }*/
}
