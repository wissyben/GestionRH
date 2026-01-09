package com.example.demo.Controllers;

import com.example.demo.Entities.Paie;
import com.example.demo.Repositories.EmployeRepositories;
import com.example.demo.Repositories.PaieRepositories;
import com.example.demo.Entities.Employe;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
public class PaieController {

    /*@Autowired
    private PaieRepositories paieRepository;

    @Autowired
    private EmployeRepositories employeRepository;

    // Ajouter une paie et l'affecter à un employé
    @PostMapping("/add")
    public ResponseEntity<String> ajouterPaie(@RequestBody Paie newPaie) {
        Optional<Employe> employeOpt = employeRepository.findById(newPaie.getEmploye().getId_Employe());
        if (employeOpt.isPresent()) {
            Employe employe = employeOpt.get();

            // Affecter la paie à l'employé
            newPaie.setEmploye(employe);
            paieRepository.save(newPaie);

            // Ajouter la paie dans la liste des paiements de l'employé
            employe.getPaies().add(newPaie);
            employeRepository.save(employe);

            return ResponseEntity.ok("Paie ajoutée et affectée à l'employé avec succès.");
        } else {
            return ResponseEntity.status(404).body("Employé non trouvé.");
        }
    }
    
 // Modifier le statut de la paie avec @GetMapping (non recommandé)
    @GetMapping("/update-status/{id}/{statut}")
    public ResponseEntity<String> modifierStatutPaie(@PathVariable long id, @PathVariable String statut) {
        Optional<Paie> paieOpt = paieRepository.findById(id);
        if (paieOpt.isPresent()) {
            Paie paie = paieOpt.get();
            paie.setStatut_paiement(statut);
            paieRepository.save(paie);
            return ResponseEntity.ok("Statut de la paie modifié avec succès.");
        } else {
            return ResponseEntity.status(404).body("Paie non trouvée.");
        }
    }*/
}
