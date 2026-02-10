package sn.isi.iage.gestionproduit.services.impl;

import sn.isi.iage.gestionproduit.config.Db;
import sn.isi.iage.gestionproduit.entities.Categorie;
import sn.isi.iage.gestionproduit.entities.Produit;
import sn.isi.iage.gestionproduit.entities.User;
import sn.isi.iage.gestionproduit.services.CategorieService;
import sn.isi.iage.gestionproduit.services.IUser;
import sn.isi.iage.gestionproduit.services.ProduitService;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProduitImpl extends Produit implements ProduitService {

    int ok;
    ResultSet rs;
    Db db = new Db();

    @Override
    public boolean addProduit(Produit p) {
        ok = 0;
        String sql = "INSERT INTO produits(nom,description,prix,quantite,idCategorie) VALUES (?,?,?,?,?)";
        try {
            db.initPrepar(sql);
            db.getPstm().setString(1,p.getNom());
            db.getPstm().setString(2,p.getDescription());
            db.getPstm().setDouble(3,p.getPrix());
            db.getPstm().setInt(4,p.getQuantite());
            db.getPstm().setInt(5,p.getCategorie().getId());

            ok = db.executeMaj();
            return ok >0;

        }catch(Exception e){
            e.printStackTrace();
        }
        finally {
            db.closeConnection();
        }
        return false;
    }

    @Override
    public boolean updateProduit(Produit p) {
        ok = 0;
        String sql = "UPDATE  Produits SET nom = ?, description= ?, prix = ?, quantite = ?, idCategorie = ? WHERE id = ?";
        try {
            db.initPrepar(sql);
            db.getPstm().setString(1,p.getNom());
            db.getPstm().setString(2,p.getDescription());
            db.getPstm().setDouble(3,p.getPrix());
            db.getPstm().setInt(4,p.getQuantite());
            db.getPstm().setInt(5,p.getCategorie().getId());
            db.getPstm().setInt(6,p.getId());
            ok = db.executeMaj();
            db.closeConnection();
            return ok >0;
        }catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteProduit(int id) {
        ok = 0;
        try {
            String sql = "DELETE FROM produits WHERE id = ?";
            db.initPrepar(sql);
            db.getPstm().setInt(1, id);
            ok = db.executeMaj();
            db.closeConnection();
            return ok >0;
        }catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Produit getProduitById(int id) {
        Produit p = null;
        String sql = "SELECT * FROM produist WHERE id = ?";
        try {
            db.initPrepar(sql);
            db.getPstm().setInt(1, id);
            rs = db.executeSelect();
            db.closeConnection();
            if (rs.next()) {
                CategorieService cs = new CategorieImpl();
                Categorie c = new CategorieImpl();
                p = new Produit();
                p.setId(rs.getInt("id"));
                p.setNom(rs.getString("nom"));
                p.setDescription(rs.getString("description"));
                p.setPrix(rs.getDouble("prix"));
                p.setQuantite(rs.getInt("quantite"));
                c = cs.getCategorie(rs.getInt("idCategorie"));
                p.setCategorie(c);

            }
            db.closeConnection();
            return p;
        }catch(Exception e){
            e.printStackTrace();
        }
        return p;
    }

    @Override
    public List<Produit> getAllProduits() {
        List<Produit> produits = new ArrayList<>();
        String sql = "SELECT * FROM produits";
        try {
            db.initPrepar(sql);
            rs = db.executeSelect();
            while(rs.next()){
                Produit p = new Produit();
                p.setId(rs.getInt("id"));
                p.setNom(rs.getString("nom"));
                p.setDescription(rs.getString("description"));
                p.setPrix(rs.getDouble("prix"));
                p.setQuantite(rs.getInt("quantite"));
                CategorieService cs = new CategorieImpl();
                Categorie c = new Categorie();
                c = cs.getCategorie(rs.getInt("idCategorie"));
                p.setCategorie(c);
                produits.add(p);
            }
            db.closeConnection();
            return produits;
        }catch(Exception e){
            e.printStackTrace();
        }
        return produits;
    }
}
