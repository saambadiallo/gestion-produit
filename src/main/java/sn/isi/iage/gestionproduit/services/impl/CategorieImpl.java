package sn.isi.iage.gestionproduit.services.impl;

import sn.isi.iage.gestionproduit.config.Db;
import sn.isi.iage.gestionproduit.entities.Categorie;
import sn.isi.iage.gestionproduit.entities.User;
import sn.isi.iage.gestionproduit.services.CategorieService;
import sn.isi.iage.gestionproduit.services.IUser;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CategorieImpl extends Categorie implements CategorieService {

    Db db = new Db();
    ResultSet rs;
    @Override
    public Categorie getCategorie(int id) {
        String sql = "select * from categories where id = ?";
        Categorie categorie = new Categorie();
        try {
            db.initPrepar(sql);
            db.getPstm().setInt(1, id);
            rs = db.executeSelect();
            if (rs.next()) {
                categorie.setId(rs.getInt("id"));
                categorie.setLibelle(rs.getString("name"));
                categorie.setDescription(rs.getString("description"));
            }
            //db.closeConnection();
            return categorie;
        }catch (Exception e){
            e.printStackTrace();
        }
        return categorie;
    }

    @Override
    public List<Categorie> getAllCategories() {
        List<Categorie> categories = new ArrayList<>();
        String sql = "SELECT * FROM categories";
        try {
            db.initPrepar(sql);
            rs = db.executeSelect();
            while (rs.next()) {
                Categorie categorie = new Categorie();
                categorie.setId(rs.getInt("id"));
                categorie.setLibelle(rs.getString("name"));
                categorie.setDescription(rs.getString("description"));
                categories.add(categorie);
            }
            db.closeConnection();
            return categories;
        }catch (Exception e){
            e.printStackTrace();
        }
        return categories;
    }

    @Override
    public boolean AjouterCategorie(Categorie categorie) {
        boolean ok = false;
        String sql = "insert into categories (name, description) values (?, ?)";
        try {
            db.initPrepar(sql);
            db.getPstm().setString(1,categorie.getLibelle());
            db.getPstm().setString(2,categorie.getDescription());
            db.executeMaj();
            ok = true;
        }catch (Exception e){
            e.printStackTrace();
        }
        return ok;
    }

    @Override
    public boolean supprimerCategorie(int id) {
        boolean ok = false;
        Categorie categorie = getCategorie(id);
        if (categorie != null) {
            String sql = "delete from categories where id = ?";
            try {
                db.initPrepar(sql);
                db.getPstm().setInt(1,id);
                db.executeMaj();
                ok = true;

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return ok;
    }

    @Override
    public boolean modifierCategorie(Categorie categorie) {
        boolean ok = false;
        Categorie categorie2 = getCategorie(categorie.getId());
        if (categorie2 != null) {
            String sql = "UPDATE categories SET name = ?, description = ? WHERE id = ?";
            try {
                db.initPrepar(sql);
                db.getPstm().setString(1,categorie.getLibelle());
                db.getPstm().setString(2,categorie.getDescription());
                db.getPstm().setInt(3,categorie.getId());
                db.executeMaj();
                ok = true;
                db.closeConnection();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
        return ok;
    }
}
