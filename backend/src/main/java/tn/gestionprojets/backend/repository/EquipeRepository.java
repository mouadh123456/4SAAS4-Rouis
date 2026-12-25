package tn.gestionprojets.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.gestionprojets.backend.entity.Equipe;

import java.util.List;

public interface EquipeRepository extends JpaRepository<Equipe, Long> {
    List<Equipe> findByEntrepriseId(Long entrepriseId);
}
