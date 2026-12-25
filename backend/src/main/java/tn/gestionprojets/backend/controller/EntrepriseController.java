package tn.gestionprojets.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.gestionprojets.backend.dto.EntrepriseRequest;
import tn.gestionprojets.backend.entity.Entreprise;
import tn.gestionprojets.backend.service.IEntrepriseService;

import java.util.List;

@RestController
@RequestMapping("/entreprise")
@AllArgsConstructor
public class EntrepriseController {

    IEntrepriseService entrepriseService;

    @PostMapping("/add")
    public Entreprise addEntreprise(@RequestBody EntrepriseRequest request) {
        return entrepriseService.addEntreprise(request);
    }

    @PutMapping("/update")
    public Entreprise updateEntreprise(@RequestBody EntrepriseRequest request) {
        return entrepriseService.updateEntreprise(request);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEntreprise(@PathVariable Long id) {
        entrepriseService.deleteEntreprise(id);
    }

    @GetMapping("/get/{id}")
    public Entreprise getEntrepriseById(@PathVariable Long id) {
        return entrepriseService.getEntrepriseById(id);
    }

    @GetMapping("/all")
    public List<Entreprise> getAllEntreprises() {
        return entrepriseService.getAllEntreprises();
    }
}
