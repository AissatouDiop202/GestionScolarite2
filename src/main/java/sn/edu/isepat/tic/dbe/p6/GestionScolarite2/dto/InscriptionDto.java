  package sn.edu.isepat.tic.dbe.p6.GestionEtudiant.dto;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import sn.edu.isepat.tic.dbe.p6.GestionEtudiant.entities.Genre;

import java.time.LocalDate;

@Getter
@Setter
@Builder
public class InscriptionDto {




    private String prenom;

    private String nom;

    private Boolean etranger ;

    private Genre genre ;

    private Integer promo;

    private String adresse ;

    private String email ;

    private String telephone ;

    private int montant ;

    private LocalDate dateInscription ;

    private String adresseRecupBus ;

}