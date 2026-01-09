package com.example.demo.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.Entities.Employe;
import com.example.demo.Entities.Formation;
import com.example.demo.Repositories.FormationRepositories;

@Controller
public class FormationController {

	@Autowired
    private FormationRepositories FormationRepository;

    @GetMapping("/ajouFormation")
	public String ajouterModule(Model model) {
    	Formation newFormation= new Formation();
    	List<Formation> form=FormationRepository.findAll();
		model.addAttribute("newFormation", newFormation);
		model.addAttribute("formations", form);
		return "TrainingsPage";
	}
    
    @PostMapping("/saveFormation")
    public String sauvegarderMed(@ModelAttribute Formation newFormation) {
    	FormationRepository.save(newFormation);
		
		return "redirect:/ajouFormation";
	}
    
    @GetMapping("/formations")
    public String rechercherFormations(@RequestParam(name = "keyword", required = false) String keyword,
                                       @RequestParam(name = "type", required = false) String type,
                                       Model model) {
        
        List<Formation> formations;

        if ((keyword != null && !keyword.isEmpty()) || (type != null && !type.isEmpty())) {
            formations = FormationRepository.findByTitreContainingIgnoreCaseOrDescriptionContainingIgnoreCaseAndType(
                    keyword, keyword, type);
        } else {
            formations = FormationRepository.findAll();
        }
        Formation newFormation= new Formation();
        model.addAttribute("formations", formations);
        model.addAttribute("newFormation", newFormation);
        return "TrainingsPage"; // ton template HTML
    }
    
    @GetMapping("/formations/modifier")
    public String modifierFormation(@RequestParam("id") Long id, Model model) {
        Formation formation = FormationRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Formation introuvable"));
        model.addAttribute("formations", formation);
        return "modifier-formation"; // la vue HTML correspondante
    }
    
    @PostMapping("/formations/update")
    public String updateFormation(@ModelAttribute Formation formations) {
    	FormationRepository.save(formations);
        return "redirect:/ajouFormation"; // retour à la liste
    }

    @GetMapping("/formations/toggle-status")
    public String toggleStatus(@RequestParam("id") Long id) {
        Formation formation = FormationRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("ID invalide : " + id));

        if ("Active".equalsIgnoreCase(formation.getStatus())) {
            formation.setStatus("Inactive");
            FormationRepository.save(formation);
        }

        return "redirect:/ajouFormation"; // ou toute autre vue de redirection
    }
    
    @GetMapping("/formation/{id}/participants")
    public String voirParticipants(@PathVariable Long id, Model model) {
        Formation formation = FormationRepository.findById(id).orElse(null);
        
        if (formation == null) {
            return "redirect:/formations"; // ou une page d'erreur
        }

        List<Employe> participants = formation.getEmploye();
        model.addAttribute("participants", participants);
        model.addAttribute("formation", formation);
        return "participants"; // nom du fichier HTML (participants.html)
    }

    @GetMapping("/afficherFormation")
	public String AfficherFormation(Model model) {
    	List<Formation> form=FormationRepository.findAll();
		model.addAttribute("formations", form);
		return "formationEmp";
	}
    /*@GetMapping("/offre/delete/{id}")
    public String deleteOffre(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
    	FormationRepository.deleteById(id);
        return "redirect:/ajouFormation"; 
    }*/
    
    /*
    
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
    }*/
}
