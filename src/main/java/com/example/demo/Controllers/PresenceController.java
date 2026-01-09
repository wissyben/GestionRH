package com.example.demo.Controllers;

import com.example.demo.Entities.Presence;
import com.example.demo.Repositories.EmployeRepositories;
import com.example.demo.Repositories.PresenceRepositories;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/*@RestController
@RequestMapping("/api/presences")*/
@Controller
public class PresenceController {

	@Autowired
    private PresenceRepositories presenceRepository;

    @Autowired
    private EmployeRepositories employeRepository;

    // Affichage de toutes les présences
    @GetMapping("/presences")
    public String afficherPresences(Model model,
                                   @RequestParam(name = "keyword", required = false) String keyword,
                                   @RequestParam(name = "date", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {

    	List<Presence> presences;

        if ((keyword != null && !keyword.isEmpty()) && date != null) {
            java.sql.Date sqlDate = java.sql.Date.valueOf(date);
            presences = presenceRepository.findByEmployeNomAndDate(keyword, sqlDate);
        } else if (keyword != null && !keyword.isEmpty()) {
            presences = presenceRepository.findByEmployeNom(keyword);
        } else if (date != null) {
            java.sql.Date sqlDate = java.sql.Date.valueOf(date);
            presences = presenceRepository.findByDatet(sqlDate);
        } else {
            presences = presenceRepository.findAll();
        }

        Map<Presence, LocalDate> presencesWithLocalDate = presences.stream()
            .collect(Collectors.toMap(
                p -> p,
                p -> p.getDate().toLocalDate()
            ));

        model.addAttribute("presences", presences);
        model.addAttribute("presenceDates", presencesWithLocalDate);

        return "AttendancePage";
    } 

    // Afficher formulaire d’ajout
    @GetMapping("/presences/nouveau")
    public String formAjouterPresence(Model model) {
        model.addAttribute("presence", new Presence());
        model.addAttribute("employes", employeRepository.findAll());
        return "ajout-presence"; // ton HTML pour le formulaire
    }

    // Sauvegarde de la présence
    @PostMapping("/presences/save")
    public String sauvegarderPresence(@ModelAttribute Presence presence) {
        presenceRepository.save(presence);
        return "redirect:/presences";
    }

    
    /*@Autowired
    private PresenceRepositories presenceRepo;

    @Autowired
    private EmployeRepositories employeRepo;

    @Autowired
    private StagiaireRepositories stagiaireRepo;

    // 🔹 Afficher toutes les présences
    @GetMapping("/all")
    public ResponseEntity<List<Presence>> getAllPresences() {
        return ResponseEntity.ok(presenceRepo.findAll());
    }

    // 🔹 Ajouter une présence
    @PostMapping("/add")
    public ResponseEntity<String> addPresence(@RequestBody Presence presence) {
        if ((presence.getEmploye() != null && presence.getStagiaire() != null) ||
            (presence.getEmploye() == null && presence.getStagiaire() == null)) {
            return ResponseEntity.badRequest().body("Erreur : Une présence doit être liée à un seul type (employé ou stagiaire).");
        }

        presenceRepo.save(presence);
        return ResponseEntity.ok("Présence ajoutée avec succès.");
    }

    // 🔹 Supprimer une présence
    @PostMapping("/delete/{id}")
    public ResponseEntity<String> deletePresence(@PathVariable Long id) {
        if (!presenceRepo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        presenceRepo.deleteById(id);
        return ResponseEntity.ok("Présence supprimée.");
    }*/
}
