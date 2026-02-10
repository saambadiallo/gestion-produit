package sn.isi.iage.gestionproduit.entities;

import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Categorie {
    private int id;
    private String libelle;
    private String description;
}
