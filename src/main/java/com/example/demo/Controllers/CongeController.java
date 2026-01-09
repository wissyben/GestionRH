package com.example.demo.Controllers;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.Entities.Conge;
import com.example.demo.Entities.Employe;
import com.example.demo.Repositories.CongeRepositories;
import com.example.demo.Repositories.EmployeRepositories;

import jakarta.servlet.http.HttpSession;

import java.util.Optional;
import java.util.List;

@Controller
public class CongeController {

	@Autowired
    private CongeRepositories congeRepository;
	
	@Autowired
	private EmployeRepositories employeRepository;

    @GetMapping("/conges")
    public String afficherConges(@RequestParam(name = "filtre", required = false, defaultValue = "toutes") String filtre,
                                 Model model) {
        List<Conge> conges;

        switch (filtre) {
            case "en-attente":
                conges = congeRepository.findByStatut("En attente");
                break;
            case "approuvees":
                conges = congeRepository.findByStatut("Approuvé");
                break;
            case "rejetees":
                conges = congeRepository.findByStatut("Rejeté");
                break;
            default:
                conges = congeRepository.findAll();
        }

        model.addAttribute("conges", conges);
        model.addAttribute("filtre", filtre);
        return "listConges"; // fichier listeConges.html
    }
    
    @PostMapping("/conges/approuver/{id}")
    public String approuverConge(@PathVariable("id") long id, RedirectAttributes redirectAttributes) {
        Conge conge = congeRepository.findById(id).orElse(null);
        if (conge != null) {
            conge.setStatut("Approuvé");
            congeRepository.save(conge);
            redirectAttributes.addFlashAttribute("message", "Demande de congé approuvée avec succès.");
        }
        return "redirect:/conges"; // adapter l'URL selon ta route pour afficher la liste
    }

    @PostMapping("/conges/rejeter/{id}")
    public String rejeterConge(@PathVariable("id") long id, RedirectAttributes redirectAttributes) {
        Conge conge = congeRepository.findById(id).orElse(null);
        if (conge != null) {
            conge.setStatut("Rejeté");
            congeRepository.save(conge);
            redirectAttributes.addFlashAttribute("message", "Demande de congé rejetée avec succès.");
        }
        return "redirect:/conges"; 
    }
    
    @GetMapping("/conges/nouveau")
    public String formAjouterPresence(HttpSession session, Model model) {
        Long idEmploye = (Long) session.getAttribute("idEmploye");
        if (idEmploye == null) {
            return "redirect:/loge"; 
        }
        Optional<Employe> employeOpt = employeRepository.findById(idEmploye);
        if (employeOpt.isEmpty()) {
            return "error/404";
        }
        List<Conge> conges = employeOpt.get().getConges();
        model.addAttribute("conges", conges);
        model.addAttribute("conge", new Conge());
        return "AjoutConge"; 
    }
    
    @PostMapping("/conges/save")
    public String enregistrerConge(@ModelAttribute Conge conge, HttpSession session) {
        Long idEmploye = (Long) session.getAttribute("idEmploye");
        if (idEmploye == null) {
            return "redirect:/loge";
        }

        Optional<Employe> employeOpt = employeRepository.findById(idEmploye);
        if (employeOpt.isEmpty()) {
            return "error/404";
        }

        conge.setEmploye(employeOpt.get());
        conge.setStatut("En attente"); // statut par défaut
        congeRepository.save(conge);

        return "redirect:/conges/nouveau"; // ou vers une autre page de confirmation
    }


    /*@Autowired
    private CongeRepositories congeRepository;

    @Autowired
    private EmployeRepositories employeRepository;

    // ➕ Ajouter un congé pour un employé
    @PostMapping("/add/{employeId}")
    public ResponseEntity<Conge> addConge(@PathVariable Long employeId, @RequestBody Conge conge) {
        Optional<Employe> employeOpt = employeRepository.findById(employeId);
        if (employeOpt.isPresent()) {
            conge.setEmploye(employeOpt.get());
            return ResponseEntity.ok(congeRepository.save(conge));
        }
        return ResponseEntity.notFound().build();
    }

    // ✏️ Modifier un congé (statut, date, etc.) via POST
    @PostMapping("/update/{id}")
    public ResponseEntity<Conge> updateConge(@PathVariable Long id, @RequestBody Conge updatedConge) {
        Optional<Conge> congeOpt = congeRepository.findById(id);
        if (congeOpt.isPresent()) {
            Conge conge = congeOpt.get();
            conge.setDate_demande(updatedConge.getDate_demande());
            conge.setDate_debut(updatedConge.getDate_debut());
            conge.setDate_fin(updatedConge.getDate_fin());
            conge.setStatut(updatedConge.getStatut());
            return ResponseEntity.ok(congeRepository.save(conge));
        }
        return ResponseEntity.notFound().build();
    }

    // ❌ Supprimer un congé via POST
    @PostMapping("/delete/{id}")
    public ResponseEntity<String> deleteConge(@PathVariable Long id) {
        if (congeRepository.existsById(id)) {
            congeRepository.deleteById(id);
            return ResponseEntity.ok("Conge supprimé avec succès.");
        }
        return ResponseEntity.notFound().build();
    }

    // 📄 Afficher tous les congés
    @GetMapping("/all")
    public List<Conge> getAllConges() {
        return congeRepository.findAll();
    }

    // 📄 Afficher les congés d'un employé
    @GetMapping("/employe/{id}")
    public ResponseEntity<List<Conge>> getCongesByEmploye(@PathVariable Long id) {
        Optional<Employe> employeOpt = employeRepository.findById(id);
        return employeOpt.map(employe -> ResponseEntity.ok(employe.getConges()))
                         .orElseGet(() -> ResponseEntity.notFound().build());
    }*/
}
