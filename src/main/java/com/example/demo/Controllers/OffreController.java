package com.example.demo.Controllers;


import com.example.demo.Entities.Offre;
import com.example.demo.Repositories.OffreRepositories;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.sql.Date;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Controller
public class OffreController {

    @Autowired
    private OffreRepositories offreRepository;
    
    @GetMapping("/home")
    public String Home() {
        return "Home";
    }

    @GetMapping("/ajouofrre")
	public String ajouterModule(Model model) {
    	Offre newOffre= new Offre();
    	List<Offre> ofr=offreRepository.findAll();
		model.addAttribute("newOffre", newOffre);
		model.addAttribute("ofr", ofr);
		return "JobsPage";
	}
    
    @PostMapping("/saveOffre")
    public String sauvegarderMed(@ModelAttribute Offre newOffre) {
    	newOffre.setDate(Date.valueOf(LocalDate.now()));
    	offreRepository.save(newOffre);
		return "redirect:/ajouofrre";
	}
    
    @GetMapping("/offre/delete/{id}")
    public String deleteOffre(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        offreRepository.deleteById(id);
        return "redirect:/ajouofrre"; 
    }
    
    @GetMapping("/offres")
    public String rechercherOffres(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String type,
            Model model) {

        if (keyword != null && !keyword.isEmpty() && type != null && !type.isEmpty()) {
            model.addAttribute("ofr", offreRepository.searchByKeywordAndType(keyword, type));
        } else if (keyword != null && !keyword.isEmpty()) {
            model.addAttribute("ofr", offreRepository.searchByKeyword(keyword));
        } else if (type != null && !type.isEmpty()) {
            model.addAttribute("ofr", offreRepository.findByType(type));
        } else {
            model.addAttribute("ofr", offreRepository.findAll());
        }
        Offre newOffre= new Offre();
        model.addAttribute("newOffre", newOffre);
        return "JobsPage";  // Nom de la page où afficher les résultats
    }
    
 // Afficher le formulaire de modification
    @GetMapping("/offre/edit/{id}")
    public String editOffre(@PathVariable Long id, Model model) {
        Offre offre = offreRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("ID invalide : " + id));
        model.addAttribute("offre", offre);
        return "EditOffrePage"; // Nom de la page HTML
    }

    // Sauvegarder les modifications
    @PostMapping("/offre/update")
    public String updateOffre(@ModelAttribute("offre") Offre updatedOffre) {
        offreRepository.save(updatedOffre);
        return "redirect:/offres"; // Retour à la liste des offres
    }
    
    @GetMapping("/offre")
    public String AfficherOffre( Model model) {
    	List<Offre> ofr=offreRepository.findAll();
		model.addAttribute("ofr", ofr);
        return "JobOffres"; // Nom de la page HTML
    }
    
    @GetMapping("/offerEmp")
    public String AfficherOffreEmp( Model model) {
    	List<String> types = Arrays.asList("CDI", "CDD", "Freelance");
        List<Offre> ofr = offreRepository.findByTypeIn(types);
		model.addAttribute("ofr", ofr);
        return "JobOffres"; // Nom de la page HTML
    }
    
    @GetMapping("/offerStage")
    public String AfficherOffreStage( Model model) {
        List<Offre> ofr = offreRepository.findByType("Stage");
		model.addAttribute("ofr", ofr);
        return "JobOffres"; // Nom de la page HTML
    }
    /*// Ajouter une offre
    @PostMapping("/add")
    public ResponseEntity<String> ajouterOffre(@RequestBody Offre newOffre) {
        offreRepository.save(newOffre);
        return ResponseEntity.ok("Offre ajoutée avec succès.");
    }

    // Modifier une offre
    @PostMapping("/update")
    public ResponseEntity<String> modifierOffre(@RequestBody Offre updatedOffre) {
        Optional<Offre> offreOpt = offreRepository.findById(updatedOffre.getId_Offre());
        if (offreOpt.isPresent()) {
            Offre offre = offreOpt.get();
            offre.setTitre(updatedOffre.getTitre());
            offre.setDescription(updatedOffre.getDescription());
            offre.setDate(updatedOffre.getDate());
            offre.setType(updatedOffre.getType());
            offreRepository.save(offre);
            return ResponseEntity.ok("Offre modifiée avec succès.");
        } else {
            return ResponseEntity.status(404).body("Offre non trouvée.");
        }
    }

    // Supprimer une offre
    @GetMapping("/delete")
    public ResponseEntity<String> supprimerOffre(@RequestParam long id) {
        Optional<Offre> offreOpt = offreRepository.findById(id);
        if (offreOpt.isPresent()) {
            offreRepository.deleteById(id);
            return ResponseEntity.ok("Offre supprimée avec succès.");
        } else {
            return ResponseEntity.status(404).body("Offre non trouvée.");
        }
    }

    // Afficher toutes les offres
    @GetMapping
    public List<Offre> getAllOffres() {
        return offreRepository.findAll();
    }

    // Afficher les offres selon le titre
    @GetMapping("/search-by-title")
    public ResponseEntity<List<Offre>> getOffresByTitle(@RequestParam String titre) {
        List<Offre> offres = offreRepository.findByTitreIgnoreCaseContaining(titre);
        return ResponseEntity.ok(offres);
    }

    // Afficher les offres selon le type
    @GetMapping("/by-type")
    public ResponseEntity<List<Offre>> getOffresByType(@RequestParam String type) {
        List<Offre> offres = offreRepository.findByTypeIgnoreCaseContaining(type);
        return ResponseEntity.ok(offres);
    }
    
 // Afficher tous les candidats associés à une offre
    @GetMapping("/{id}/condidats")
    public ResponseEntity<?> getCondidatsByOffre(@PathVariable("id") long id) {
        Optional<Offre> optionalOffre = offreRepository.findById(id);

        if (optionalOffre.isPresent()) {
            Offre offre = optionalOffre.get();
            return ResponseEntity.ok(offre.getCondidats());
        } else {
            return ResponseEntity.status(404).body("Offre non trouvée.");
        }
    }*/

}

