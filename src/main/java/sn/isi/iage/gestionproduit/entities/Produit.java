package sn.isi.iage.gestionproduit.entities;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Produit {
    private int id;
    private String nom;
    private String description;
    private double prix;
    private int quantite;
    private  Categorie categorie;


}
