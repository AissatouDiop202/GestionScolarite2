package sn.edu.isepat.tic.dbe.p6.GestionScolarite2.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import sn.edu.isepat.tic.dbe.p6.GestionScolarite2.entities.Genre;

import java.time.LocalDate;
@Getter
@Setter
@Builder

public class InscriptionRequestDto {
    private String prenom ;

    private String nom ;

    private Boolean etranger ;

    private Genre genre ;

    private String adresse ;

    private String telephone ;

    private Integer promo ;

    private LocalDate dateInscription ;

    private Double montant ;

    private String adresseRecupBus ;

    private String email ;
}
