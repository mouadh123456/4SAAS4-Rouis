package tn.gestionprojets.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.gestionprojets.backend.entity.Projet;

public interface ProjetRepository extends JpaRepository<Projet, Long> {
}
