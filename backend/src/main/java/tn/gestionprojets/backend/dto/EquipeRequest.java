package tn.gestionprojets.backend.dto;

/** Champs acceptes du client. L'id sert uniquement a la modification, il est ignore a l'ajout. */
public record EquipeRequest(Long id, String nom, String specialite, EntrepriseRef entreprise) {

    /** Seul l'id de l'entreprise est lu : son nom et son adresse ne sont pas modifiables ici. */
    public record EntrepriseRef(Long id) {
    }
}
