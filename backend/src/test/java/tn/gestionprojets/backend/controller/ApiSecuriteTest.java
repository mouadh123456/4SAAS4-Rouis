package tn.gestionprojets.backend.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;
import tn.gestionprojets.backend.entity.Entreprise;
import tn.gestionprojets.backend.entity.Equipe;
import tn.gestionprojets.backend.entity.Projet;
import tn.gestionprojets.backend.entity.ProjetDetaille;
import tn.gestionprojets.backend.repository.EntrepriseRepository;
import tn.gestionprojets.backend.repository.EquipeRepository;
import tn.gestionprojets.backend.repository.ProjetDetailleRepository;
import tn.gestionprojets.backend.repository.ProjetRepository;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/** Verifie, avec de vraies requetes HTTP, que le client ne modifie que les champs prevus. */
@SpringBootTest
@Transactional
class ApiSecuriteTest {

    @Autowired
    WebApplicationContext context;
    @Autowired
    EntrepriseRepository entreprises;
    @Autowired
    EquipeRepository equipes;
    @Autowired
    ProjetRepository projets;
    @Autowired
    ProjetDetailleRepository details;

    MockMvc mvc;

    @BeforeEach
    void preparer() {
        mvc = MockMvcBuilders.webAppContextSetup(context).build();
    }

    private ResultActions ajouter(String url, String json) throws Exception {
        return mvc.perform(post(url).contentType(MediaType.APPLICATION_JSON).content(json));
    }

    private ResultActions modifier(String url, String json) throws Exception {
        return mvc.perform(put(url).contentType(MediaType.APPLICATION_JSON).content(json));
    }

    private Entreprise entreprise(String nom) {
        return entreprises.saveAndFlush(Entreprise.builder().nom(nom).adresse("Tunis").build());
    }

    @Test
    void unAjoutNePeutPasEcraserUneEntrepriseExistante() throws Exception {
        Entreprise existante = entreprise("Existante");

        ajouter("/entreprise/add", "{\"id\":" + existante.getId() + ",\"nom\":\"Pirate\",\"adresse\":\"X\"}")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nom").value("Pirate"));

        assertEquals("Existante", entreprises.findById(existante.getId()).orElseThrow().getNom());
        assertEquals(2, entreprises.count());
    }

    @Test
    void modifierUneEntreprise() throws Exception {
        Entreprise e = entreprise("Avant");

        modifier("/entreprise/update", "{\"id\":" + e.getId() + ",\"nom\":\"Apres\",\"adresse\":\"Sfax\"}")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(e.getId()))
                .andExpect(jsonPath("$.nom").value("Apres"))
                .andExpect(jsonPath("$.adresse").value("Sfax"));
    }

    @Test
    void modifierUneRessourceInconnueRepond404() throws Exception {
        modifier("/entreprise/update", "{\"id\":9999,\"nom\":\"X\"}").andExpect(status().isNotFound());
        modifier("/equipe/update", "{\"nom\":\"sans id\"}").andExpect(status().isNotFound());
        modifier("/projet/update", "{\"id\":9999}").andExpect(status().isNotFound());
        modifier("/projet-detaille/update", "{\"id\":9999}").andExpect(status().isNotFound());
        ajouter("/equipe/add", "{\"nom\":\"A\",\"entreprise\":{\"id\":9999}}").andExpect(status().isNotFound());
    }

    @Test
    void uneEquipeNePeutPasModifierSonEntreprise() throws Exception {
        Entreprise e = entreprise("Intacte");

        ajouter("/equipe/add", "{\"nom\":\"A\",\"specialite\":\"CI\",\"entreprise\":{\"id\":" + e.getId() + ",\"nom\":\"Pirate\"}}")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.entreprise.id").value(e.getId()))
                .andExpect(jsonPath("$.entreprise.nom").value("Intacte"));
    }

    @Test
    void modifierUneEquipeConserveSesProjetsEtPeutRetirerSonEntreprise() throws Exception {
        Projet projet = projets.save(Projet.builder().sujet("P").build());
        Equipe equipe = equipes.saveAndFlush(Equipe.builder().nom("A").entreprise(entreprise("E"))
                .projets(new ArrayList<>(List.of(projet))).build());

        modifier("/equipe/update", "{\"id\":" + equipe.getId() + ",\"nom\":\"B\",\"specialite\":\"CD\",\"projets\":[]}")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nom").value("B"));

        Equipe relue = equipes.findById(equipe.getId()).orElseThrow();
        assertEquals(1, relue.getProjets().size());
        assertNull(relue.getEntreprise());
    }

    @Test
    void ajouterEtModifierUnProjet() throws Exception {
        ajouter("/projet/add", "{\"sujet\":\"CI/CD\"}").andExpect(status().isOk()).andExpect(jsonPath("$.id").isNumber());
        Long id = projets.findAll().get(0).getId();

        modifier("/projet/update", "{\"id\":" + id + ",\"sujet\":\"DevOps\"}")
                .andExpect(status().isOk()).andExpect(jsonPath("$.sujet").value("DevOps"));
    }

    @Test
    void unProjetDetailleEnregistreSonProjetSansLeModifier() throws Exception {
        Projet projet = projets.saveAndFlush(Projet.builder().sujet("Intact").build());
        String lien = ",\"projet\":{\"id\":" + projet.getId() + ",\"sujet\":\"Pirate\"}}";

        ajouter("/projet-detaille/add", "{\"description\":\"D\",\"coutProvisoire\":10.5,\"dateDebut\":\"2026-12-25\"" + lien)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.coutProvisoire").value(10.5))
                .andExpect(jsonPath("$.dateDebut").value("2026-12-25"))
                .andExpect(jsonPath("$.projet.id").value(projet.getId()))
                .andExpect(jsonPath("$.projet.sujet").value("Intact"));
        ProjetDetaille detail = details.findAll().get(0);

        modifier("/projet-detaille/update", "{\"id\":" + detail.getId() + ",\"technologie\":\"Go\"" + lien)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.technologie").value("Go"))
                .andExpect(jsonPath("$.projet.id").value(projet.getId()));

        modifier("/projet-detaille/update", "{\"id\":" + detail.getId() + ",\"technologie\":\"Go\"}")
                .andExpect(status().isOk());
        assertNull(details.findById(detail.getId()).orElseThrow().getProjet());
    }
}
