package sn.isi.iage.gestionproduit.services;

import sn.isi.iage.gestionproduit.entities.Categorie;

import java.util.List;

public interface CategorieService {
    Categorie getCategorie(int id);
    List<Categorie> getAllCategories();
    boolean AjouterCategorie(Categorie categorie);
    boolean supprimerCategorie(int id);
    boolean modifierCategorie(Categorie categorie);

}
