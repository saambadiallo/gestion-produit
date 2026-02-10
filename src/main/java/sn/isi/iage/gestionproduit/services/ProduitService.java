package sn.isi.iage.gestionproduit.services;

import sn.isi.iage.gestionproduit.entities.Produit;

import java.util.List;

public interface ProduitService {
    boolean addProduit(Produit p);
    boolean updateProduit(Produit p);
    boolean deleteProduit(int id);
    Produit getProduitById(int id);
    List<Produit> getAllProduits();

}
