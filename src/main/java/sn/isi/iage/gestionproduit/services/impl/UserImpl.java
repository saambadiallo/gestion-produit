package sn.isi.iage.gestionproduit.services.impl;

import sn.isi.iage.gestionproduit.config.Db;
import sn.isi.iage.gestionproduit.entities.User;
import sn.isi.iage.gestionproduit.services.IUser;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class UserImpl extends User implements IUser {
    String sql;
    Db db = new Db();
    ResultSet rs;
    int ok;
    @Override
    public boolean addUser(User user) {
        sql = "INSERT INTO users (username, password, firstname,lastname) VALUES (?,?, ?, ?)";
        try {
            db.initPrepar(sql);
            db.getPstm().setString(1, user.getUsername());
            db.getPstm().setString(2, user.getPassword());
            db.getPstm().setString(3, user.getFirstName());
            db.getPstm().setString(4, user.getLastName());
            ok = db.executeMaj();
            return ok >0;
        }catch (Exception e){
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean updateUser(User user) {
        sql = "UPDATE users SET username= ?, password = ?, firstname = ?, lastname = ? WHERE username = ?";
        try {
            db.initPrepar(sql);
            db.getPstm().setString(1,user.getUsername());
            db.getPstm().setString(2,user.getPassword());
            db.getPstm().setString(3,user.getFirstName());
            db.getPstm().setString(4,user.getLastName());
            db.getPstm().setInt(5,user.getId());
            ok = db.executeMaj();
            return ok >0;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteUser(int idUser) {
        sql = "DELETE FROM users WHERE id = ?";
        try {
            db.initPrepar(sql);
            db.getPstm().setInt(1, idUser);
            ok = db.executeMaj();
            return ok >0;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public User getUserById(int idUser) {
        return null;
    }

    @Override
    public User getUserByUsername(String username) {
        sql = "SELECT * FROM users WHERE username = ?";
        User user = null;
        try {
            db.initPrepar(sql);
            db.getPstm().setString(1, username);
            rs = db.executeSelect();
            if (rs.next()) {
                user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setFirstName(rs.getString("firstname"));
                user.setLastName(rs.getString("lastname"));
                return  user;
            }

        }catch (Exception e){
            e.printStackTrace();
        }
        return user;
    }

    @Override
    public List<User> getAllUsers() {
        sql = "SELECT * FROM users";
        List<User> users = new ArrayList<>();
        try {
            db.initPrepar(sql);
            rs = db.executeSelect();
            while (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setFirstName(rs.getString("firstname"));
                user.setLastName(rs.getString("lastname"));
                users.add(user);
            }
            return users;
        }catch (Exception e){
            e.printStackTrace();
        }
        return users;
    }
}
