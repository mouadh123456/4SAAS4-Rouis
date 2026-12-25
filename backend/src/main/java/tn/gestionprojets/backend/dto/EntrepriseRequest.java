package tn.gestionprojets.backend.dto;

/** Champs acceptes du client. L'id sert uniquement a la modification, il est ignore a l'ajout. */
public record EntrepriseRequest(Long id, String nom, String adresse) {
}
