package com.example.demo.Controllers;

import com.example.demo.Entities.Offre;
import com.example.demo.Entities.Stagiaire;
import com.example.demo.Repositories.StagiaireRepositories;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Controller
public class StagiaireController {

    @Autowired
    private StagiaireRepositories stagiaireRepository;

    @GetMapping("/stagiaire")
    public String loge(Model model) {
    	Stagiaire newStagiaire= new Stagiaire();
    	List<Stagiaire> str= stagiaireRepository.findAll();
		model.addAttribute("newStagiaire", newStagiaire);
		model.addAttribute("str", str);
        return "StagiairesPage";
    }
    
    @PostMapping("/saveStagiaire")
    public String sauvegarderMed(@ModelAttribute Stagiaire newStagiaire) {
    	stagiaireRepository.save(newStagiaire);
		
		return "redirect:/stagiaire";
	}
    
    @GetMapping("/stagiaire/search")
    public String searchStagiaire(@RequestParam("keyword") String keyword, Model model) {
        List<Stagiaire> str = stagiaireRepository.findByNomOrPrenomContainingIgnoreCase(keyword);
        model.addAttribute("str", str);
        Stagiaire newStagiaire= new Stagiaire();
        model.addAttribute("newStagiaire", newStagiaire);
        return "StagiairesPage";
    }

    /*// ➕ Ajouter un stagiaire
    @PostMapping("/add")
    public ResponseEntity<Stagiaire> addStagiaire(@RequestBody Stagiaire stagiaire) {
        return ResponseEntity.ok(stagiaireRepository.save(stagiaire));
    }

    // ✏️ Modifier un stagiaire via POST
    @PostMapping("/update/{id}")
    public ResponseEntity<Stagiaire> updateStagiaire(@PathVariable Long id, @RequestBody Stagiaire updated) {
        Optional<Stagiaire> stagiaireOpt = stagiaireRepository.findById(id);
        if (stagiaireOpt.isPresent()) {
            Stagiaire stagiaire = stagiaireOpt.get();
            stagiaire.setNom_Stagiaire(updated.getNom_Stagiaire());
            stagiaire.setPrenom_Stagiaire(updated.getPrenom_Stagiaire());
            stagiaire.setMail_Stagiaire(updated.getMail_Stagiaire());
            stagiaire.setTelephone(updated.getTelephone());
            stagiaire.setDate_debut(updated.getDate_debut());
            stagiaire.setDate_fin(updated.getDate_fin());
            stagiaire.setDuree(updated.getDuree());
            stagiaire.setType(updated.getType());
            stagiaire.setDepartement(updated.getDepartement());
            return ResponseEntity.ok(stagiaireRepository.save(stagiaire));
        }
        return ResponseEntity.notFound().build();
    }

    // ❌ Supprimer un stagiaire via POST
    @PostMapping("/delete/{id}")
    public ResponseEntity<String> deleteStagiaire(@PathVariable Long id) {
        if (stagiaireRepository.existsById(id)) {
            stagiaireRepository.deleteById(id);
            return ResponseEntity.ok("Stagiaire supprimé avec succès.");
        }
        return ResponseEntity.notFound().build();
    }

    // 📄 Afficher tous les stagiaires
    @GetMapping("/all")
    public List<Stagiaire> getAllStagiaires() {
        return stagiaireRepository.findAll();
    }

    // 📄 Afficher les présences d’un stagiaire
    @GetMapping("/{id}/presences")
    public ResponseEntity<?> getPresencesByStagiaire(@PathVariable Long id) {
        Optional<Stagiaire> stagiaireOpt = stagiaireRepository.findById(id);
        if (stagiaireOpt.isPresent()) {
            return ResponseEntity.ok(stagiaireOpt.get().getPresences());
        }
        return ResponseEntity.notFound().build();
    }
    
    @GetMapping("/searchByDepartement")
    public ResponseEntity<List<Stagiaire>> searchByDepartement(@RequestParam("departement") String departement) {
        List<Stagiaire> results = stagiaireRepository.findByDepartementIgnoreCase(departement);
        return ResponseEntity.ok(results);
    }
    
    /*@GetMapping("/searchByKeyword")
    public ResponseEntity<List<Stagiaire>> searchByKeyword(@RequestParam("keyword") String keyword) {
        List<Stagiaire> results = stagiaireRepository.stagiaireKeyword(keyword);
        return ResponseEntity.ok(results);
    }*/

}
