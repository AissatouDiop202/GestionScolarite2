package sn.edu.isepat.tic.dbe.p6.GestionScolarite2.entities;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Builder
@Table
public class Apprenant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 100 , nullable = false)
    private String prenom;

    @Column(length = 50 , nullable = false)
    private String nom;


    private String email ;

    @Column(nullable = false)
    private Boolean etranger ;


    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Genre genre ;

    @Column(nullable = false)
    private Integer promo;

    @Column(nullable = true)
    private String adresse ;

    @Column(nullable = true)
    private String telephone ;
}