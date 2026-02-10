package sn.isi.iage.gestionproduit.outils;

import org.mindrot.jbcrypt.BCrypt;

public class HashPass {

    public static String hashPassword(String passwordTextPlain) {
        return BCrypt.hashpw(passwordTextPlain, BCrypt.gensalt());
    }

    public static boolean checkPassword(String passwordTextPlain, String passwordHashed) {
        return BCrypt.checkpw(passwordTextPlain, passwordHashed);
    }
}

