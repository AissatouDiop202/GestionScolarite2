package sn.edu.isepat.tic.dbe.p6.GestionScolarite2;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import sn.edu.isepat.tic.dbe.p6.GestionScolarite2.dto.InscriptionRequestDto;
import sn.edu.isepat.tic.dbe.p6.GestionScolarite2.entities.Apprenant;
import sn.edu.isepat.tic.dbe.p6.GestionScolarite2.entities.Inscription;
import sn.edu.isepat.tic.dbe.p6.GestionScolarite2.repositories.ApprenantRepository;
import sn.edu.isepat.tic.dbe.p6.GestionScolarite2.repositories.InscriptionRepository;

import org.springframework.stereotype.Service;

import java.util.Optional;
@Slf4j
@Service
public class InscriptionService {

    private  ApprenantRepository apprenantRepository;

    private InscriptionRepository inscriptionRepository ;

    public InscriptionService(ApprenantRepository apprenantRepository , InscriptionRepository inscriptionRepository ) {
        this.apprenantRepository = apprenantRepository;
        this.inscriptionRepository = inscriptionRepository ;
    }
    @Transactional
    public void inscrire(InscriptionRequestDto inscriptionDto) {

        // --- Vérification email ---
        String email = inscriptionDto.getEmail();
        if (email == null || email.isBlank()) {
            throw new ApiException(ErrorCodes.EMAIL_OBLIGATOIRE, "L'email est obligatoire");
        }
        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            throw new ApiException(ErrorCodes.EMAIL_INVALIDE, "L'email est invalide");
        }

        // --- Vérification champs apprenant ---
        if (inscriptionDto.getPrenom() == null || inscriptionDto.getPrenom().isBlank()) {
            throw new ApiException(ErrorCodes.PRENOM_OBLIGATOIRE, "Le prénom est obligatoire");
        }
        if (inscriptionDto.getNom() == null || inscriptionDto.getNom().isBlank()) {
            throw new ApiException(ErrorCodes.NOM_OBLIGATOIRE, "Le nom est obligatoire");
        }
        if (inscriptionDto.getGenre() == null) {
            throw new ApiException(ErrorCodes.GENRE_OBLIGATOIRE, "Le genre est obligatoire");
        }
        if (inscriptionDto.getEtranger() == null) {
            throw new ApiException(ErrorCodes.ETRANGER_OBLIGATOIRE, "Le champ étranger est obligatoire");
        }
        if (inscriptionDto.getPromo() == null) {
            throw new ApiException(ErrorCodes.PROMO_OBLIGATOIRE, "La promo est obligatoire");
        }

        // --- Vérification champs inscription ---
        if (inscriptionDto.getDateInscription() == null) {
            throw new ApiException(ErrorCodes.DATE_INSCRIPTION_OBLIGATOIRE, "La date d'inscription est obligatoire");
        }
        if (inscriptionDto.getMontant() == null || inscriptionDto.getMontant() <= 0) {
            throw new ApiException(ErrorCodes.MONTANT_OBLIGATOIRE, "Le montant est obligatoire");
        }

        // --- Logique métier (ton code existant) ---
        Optional<Apprenant> apprenantDb = apprenantRepository.findByEmail(email);
        Apprenant apprenant;

        if (apprenantDb.isPresent()) {
            log.info("Apprenant avec email '{}' existe déjà", email);
            apprenant = apprenantDb.get();
        } else {
            log.info("Apprenant avec email '{}' n'existe pas, création...", email);
            apprenant = Apprenant.builder()
                    .prenom(inscriptionDto.getPrenom())
                    .nom(inscriptionDto.getNom())
                    .etranger(inscriptionDto.getEtranger())
                    .adresse(inscriptionDto.getAdresse())
                    .email(inscriptionDto.getEmail())
                    .promo(inscriptionDto.getPromo())
                    .genre(inscriptionDto.getGenre())
                    .telephone(inscriptionDto.getTelephone())
                    .build();
            apprenantRepository.save(apprenant);
        }

        Inscription inscription = Inscription.builder()
                .dateInscription(inscriptionDto.getDateInscription())
                .montant((double) inscriptionDto.getMontant())
                .addresseRecupBus(inscriptionDto.getAdresseRecupBus())
                .apprenant(apprenant)
                .build();
        inscriptionRepository.save(inscription);
    }

}
