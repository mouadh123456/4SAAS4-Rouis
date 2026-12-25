package tn.gestionprojets.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.gestionprojets.backend.entity.Entreprise;

public interface EntrepriseRepository extends JpaRepository<Entreprise, Long> {
}
