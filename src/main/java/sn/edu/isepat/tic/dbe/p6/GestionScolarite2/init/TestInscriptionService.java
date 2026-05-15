package sn.edu.isepat.tic.dbe.p6.GestionScolarite2.init;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import sn.edu.isepat.tic.dbe.p6.GestionScolarite2.ApiException;
import sn.edu.isepat.tic.dbe.p6.GestionScolarite2.InscriptionService;
import sn.edu.isepat.tic.dbe.p6.GestionScolarite2.dto.InscriptionRequestDto;
import sn.edu.isepat.tic.dbe.p6.GestionScolarite2.entities.Genre;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
@Slf4j
@RequiredArgsConstructor

@Component
public class TestInscriptionService implements CommandLineRunner {

    private final InscriptionService inscriptionService;

    @Override
    public void run(String... args) throws Exception {
        log.info("Test Inscription service started");

        InscriptionRequestDto inscriptionAbdou = InscriptionRequestDto.builder()


                //.prenom("Abdou")
                //.nom("DIOP")
                .etranger(false)
                .telephone("T56DF")
                .genre(Genre.MASCULIN)
                .promo(6)
                .montant(75000.0)
                .dateInscription(LocalDate.now())
                .adresseRecupBus("Medina")
                 .email("abdou.diop@isep.sn")
                .build();

        try {
            inscriptionService.inscrire(inscriptionAbdou);
            log.info("Test Inscription service finished");
        } catch (ApiException e) {
            log.error("Erreur : {}", e.getMessage());
        }

    }
}

