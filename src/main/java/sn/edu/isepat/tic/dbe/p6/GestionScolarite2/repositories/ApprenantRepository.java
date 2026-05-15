package sn.edu.isepat.tic.dbe.p6.GestionScolarite2.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import sn.edu.isepat.tic.dbe.p6.GestionScolarite2.entities.Apprenant;

import java.util.Optional;

public interface ApprenantRepository extends JpaRepository<Apprenant, Integer> {
    Optional<Apprenant> findByEmail(String email);
}