package tn.gestionprojets.backend.dto;

import java.time.LocalDate;

/** Champs acceptes du client. L'id sert uniquement a la modification, il est ignore a l'ajout. */
public record ProjetDetailleRequest(Long id, String description, String technologie,
                                    Double coutProvisoire, LocalDate dateDebut, ProjetRef projet) {

    /** Seul l'id du projet est lu : son sujet n'est pas modifiable ici. */
    public record ProjetRef(Long id) {
    }
}
