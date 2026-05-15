package sn.edu.isepat.tic.dbe.p6.GestionScolarite2.init;

import lombok.RequiredArgsConstructor;
import sn.edu.isepat.tic.dbe.p6.GestionScolarite2.entities.Apprenant;
import sn.edu.isepat.tic.dbe.p6.GestionScolarite2.entities.Genre;
import sn.edu.isepat.tic.dbe.p6.GestionScolarite2.repositories.ApprenantRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.Random;


@RequiredArgsConstructor
@Profile({"dev" , "test"})
@Component
public class InitApparent implements CommandLineRunner {
    private final ApprenantRepository apprenantRepository;
    private Logger log = LoggerFactory.getLogger(InitApparent.class);

    @Value("${isep.taux.fille}")
    private Double tauxFille;

    @Value("${isep.taux.etranger}")
    private Double tauxEtrangers;

    @Value("${isep.dbe.nbApprenants}")
    private Double nbApprenants;

    @Override
    public void run(String... args) throws Exception {
        generateApprenants(50, 1);
        generateApprenants(40, 2);
        generateApprenants(43, 3);
        generateApprenants(38, 4);
        generateApprenants(25, 5);
        generateApprenants(34, 6);
        generateApprenants(41, 7);


        //trace < debug < info < warn < error


    }

    public void generateApprenants(int nbre, int promo) {
        for (int i = 0; i < nbre; i++) {
            String nom;
            String prenom;
            Genre genre;
            boolean etranger;
            double aleaEtranger;

            aleaEtranger = Math.random();
            double aleaFille = Math.random();
            log.info("aleaEtranger: {}", aleaEtranger);
            log.info("aleaFille: {}", aleaFille);

            if (aleaFille < tauxFille) {
                genre = Genre.FEMININ;
            } else {
                genre = Genre.MASCULIN;
            }

            if (aleaEtranger < tauxEtrangers) {
                etranger = true;
            } else {
                etranger = false;
            }
            if (aleaEtranger < tauxEtrangers) {
                log.info("on va genere un etranger");
                nom = getRandom(DataUtils.nomsAfricains);
                if (aleaFille < tauxFille) prenom = getRandom(DataUtils.NOMS_FILLES_AFRICAINES);
                else prenom = getRandom(DataUtils.prenomsAfricains);
            } else {
                log.info("on va generer un senegalais");
                nom = getRandom(DataUtils.nomsSenegalais);
                if (aleaFille < tauxFille) prenom = getRandom(DataUtils.NOMS_FILLES_SN);
                else prenom = getRandom(DataUtils.prenomsGarcons);
            }
            String email = prenom+nom+promo+ "_"+i+"@isepat.edu.sn" ;
            log.info("nom: {}", nom);
            log.info("prenom: {}", prenom);
            log.info("etranger: {}", etranger);
            log.info("genre: {}", genre);

            Apprenant apprenant = Apprenant.builder().build();
            apprenant.setNom(nom);
            apprenant.setPrenom(prenom);
            apprenant.setEtranger(etranger);
            apprenant.setGenre(genre);
            apprenant.setPromo(promo);
            apprenant.setAdresse("Dakar");
            apprenant.setEmail(email);
            apprenantRepository.save(apprenant);

        }
    }


    private String getRandom(String[] tableau) {
        Random rand = new Random();
        int indice = rand.nextInt(tableau.length);
        return tableau[indice];
    }

}


