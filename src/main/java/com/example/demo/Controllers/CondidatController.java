package com.example.demo.Controllers;

import com.example.demo.Entities.Condidat;
import com.example.demo.Entities.Offre;
import com.example.demo.Repositories.CondidatRepositories;
import com.example.demo.Repositories.OffreRepositories;
import com.example.demo.Services.CVAnalyzerService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Controller
public class CondidatController {

	@Autowired
	private CVAnalyzerService cvAnalyzerService;
	
	@Autowired
    private OffreRepositories offreRepository;
	
	@Autowired
    private CondidatRepositories condidatRepository;
	
	@PostMapping("/candidature/submit")
	public String soumettreCandidature(
	        @RequestParam("nom") String nom,
	        @RequestParam("mail") String mail,
	        @RequestParam("cv") MultipartFile cvFile,
	        @RequestParam("lettre_mot") String lettreMot,
	        @RequestParam("offreId") Long offreId
	) throws IOException {

	    Offre offre = offreRepository.findById(offreId).orElseThrow();

	    // 🔸 Déterminer le chemin vers src/main/resources/cv
	    String directory = "src/main/resources/cv";
	    File dir = new File(directory);
	    if (!dir.exists()) {
	        dir.mkdirs(); // Crée le dossier s’il n’existe pas
	    }

	    // 🔸 Sauvegarder le fichier
	    String fileName = UUID.randomUUID() + "_" + cvFile.getOriginalFilename(); // Pour éviter les conflits
	    Path filePath = Paths.get(directory, fileName);
	    Files.write(filePath, cvFile.getBytes());

	    // 🔸 Créer le candidat et enregistrer les infos
	    Condidat condidat = new Condidat();
	    condidat.setNom(nom);
	    condidat.setMail(mail);
	    condidat.setLettre_mot(lettreMot);
	    condidat.setCv(fileName); // On stocke juste le nom du fichier
	    condidat.setOffre(offre);
	    condidat.setStatus("En attente");
	    condidatRepository.save(condidat);

	    return "redirect:/offre";
	}
	
	@GetMapping("/candidatures")
	public String showApplications(Model model) {
	    // Récupérer tous les candidats
	    List<Condidat> candidatsList = condidatRepository.findAll();
	    
	    // Préparer les statistiques
	    int totalCandidats = candidatsList.size();
	    int pendingCandidats = 0;
	    int approvedCandidats = 0;
	    int rejectedCandidats = 0;
	    
	    // Préparation des données pour le template
	    Map<Long, Map<String, Object>> candidates = new HashMap<>();
	    
	    for (Condidat condidat : candidatsList) {
	        // Compter les statuts
	        String status = condidat.getStatus();
	        if (status == null || status.isEmpty() || status.equals("En attente")) {
	            pendingCandidats++;
	            status = "En attente";
	        } else if (status.equals("Approuvée")) {
	            approvedCandidats++;
	        } else if (status.equals("Rejetée")) {
	            rejectedCandidats++;
	        }
	        
	        // Construire les données du candidat
	        Map<String, Object> candidateInfo = new HashMap<>();
	        candidateInfo.put("name", condidat.getNom());
	        candidateInfo.put("email", condidat.getMail());
	        
	        // Récupérer le titre du poste
	        String jobPosition = "Non spécifié";
	        if (condidat.getOffre() != null) {
	            jobPosition = condidat.getOffre().getTitre();
	        }
	        candidateInfo.put("job_position", jobPosition);
	        candidateInfo.put("status", status);
	        
	        // Score par défaut (0 = non analysé)
	        // Si un score existe, on le récupère
	        Integer score = condidat.getScore();
	        candidateInfo.put("score", score != null ? score : 0);
	        
	        // Ajouter à la map
	        candidates.put(condidat.getId_Condidat(), candidateInfo);
	    }
	    
	    // Préparation des stats
	    Map<String, Integer> stats = new HashMap<>();
	    stats.put("total", totalCandidats);
	    stats.put("pending", pendingCandidats);
	    stats.put("approved", approvedCandidats);
	    stats.put("rejected", rejectedCandidats);
	    
	    // Ajouter à la vue
	    model.addAttribute("candidates", candidates);
	    model.addAttribute("stats", stats);
	    
	    // Récupérer la liste des offres pour le filtre
	    List<Offre> jobsList = offreRepository.findAll();
	    model.addAttribute("job_requirements", jobsList);
	    
	    return "ApplicationsPage";
	}
	
	@PostMapping("/candidat/analyze") // Changé de "/condidat/quick-analyze" à "/candidat/analyze"
	public String analyzeCandidate(@RequestParam("id") Long candidatId, Model model) {
	    Optional<Condidat> optionalCondidat = condidatRepository.findById(candidatId);
	    if (optionalCondidat.isPresent()) {
	        Condidat condidat = optionalCondidat.get();
	        
	        // Utiliser le service d'analyse de CV
	        Map<String, Object> analysisResult = cvAnalyzerService.analyzeCV(candidatId);
	        
	        // Mettre à jour le score du candidat dans la base de données
	        if (analysisResult.containsKey("match_score")) {
	            Integer matchScore = (Integer) analysisResult.get("match_score");
	            condidat.setScore(matchScore);
	            
	            // Mettre à jour le statut en fonction du score
	            String status = (String) analysisResult.get("status");
	            condidat.setStatus(status);
	            
	            // Sauvegarder les modifications
	            condidatRepository.save(condidat);
	        }
	        
	        return "redirect:/candidatures";
	    } else {
	        // Gérer le cas où le candidat n'existe pas
	        return "redirect:/candidatures";
	    }
	}
	
	@GetMapping("/applications/{id}/analyse")
	public String afficherAnalyseCv(@PathVariable("id") Long candidatId, Model model) {
	    // Récupérer le candidat par ID
	    Condidat condidat = condidatRepository.findById(candidatId)
	        .orElseThrow(() -> new IllegalArgumentException("Candidat introuvable avec l'ID : " + candidatId));

	    // Construction des données fictives d'analyse IA pour l'exemple
	    Map<String, Object> result = new HashMap<>();

	    // Infos du candidat
	    Map<String, Object> candidate = new HashMap<>();
	    candidate.put("name", condidat.getNom());
	    candidate.put("email", condidat.getMail());
	    candidate.put("job_position", condidat.getOffre() != null ? condidat.getOffre().getTitre() : "Non spécifié");
	    result.put("candidate", candidate);

	    // Score de correspondance (par exemple)
	    result.put("match_score", condidat.getScore() != null ? condidat.getScore() : 0);

	    // Profil (exemple simplifié)
	    Map<String, Object> profile = new HashMap<>();
	    profile.put("skills", Arrays.asList("Java", "Spring Boot", "SQL")); // à extraire d’un champ texte si tu veux faire mieux
	    profile.put("education", "Bac +5 en Informatique");
	    profile.put("experience", 3); // en années
	    result.put("profile", profile);

	    // Analyse IA (exemple)
	    Map<String, Object> aiAnalysis = new HashMap<>();
	    aiAnalysis.put("strengths", Arrays.asList("Autonomie", "Communication", "Résolution de problèmes"));
	    aiAnalysis.put("improvements", Arrays.asList("Améliorer l’anglais", "Développer les compétences en cloud"));
	    aiAnalysis.put("recommendation", "approuver"); // ou "entretien approfondi", "rejeter"
	    result.put("ai_analysis", aiAnalysis);

	    // Ajouter au modèle
	    model.addAttribute("result", result);

	    // Retourner la page HTML
	    return "cv-analysis-result"; // fichier cv-analysis-result.html dans templates/
	}

    /*@Autowired
    private CondidatRepositories condidatRepository;

    @Autowired
    private OffreRepositories offreRepository;

    // ✅ Ajouter un candidat et l'affecter à l'offre
    @PostMapping("/add")
    public ResponseEntity<String> ajouterCondidat(@RequestBody Condidat newCondidat) {
        if (newCondidat.getOffre() != null) {
            Optional<Offre> optionalOffre = offreRepository.findById(newCondidat.getOffre().getId_Offre());
            if (optionalOffre.isPresent()) {
                Offre offre = optionalOffre.get();

                // Ajouter le candidat à la liste de l'offre
                newCondidat.setOffre(offre);
                condidatRepository.save(newCondidat); // Sauvegarde d'abord pour générer l'ID

                offre.getCondidats().add(newCondidat);
                offreRepository.save(offre);

                return ResponseEntity.ok("Condidat ajouté et affecté à l'offre avec succès.");
            } else {
                return ResponseEntity.status(404).body("Offre non trouvée.");
            }
        } else {
            return ResponseEntity.status(400).body("Offre non spécifiée.");
        }
    }

    // ✅ Supprimer un candidat via GET (ex: /api/condidats/delete?id=1)
    @GetMapping("/delete")
    public ResponseEntity<String> supprimerCondidat(@RequestParam long id) {
        Optional<Condidat> condidatOpt = condidatRepository.findById(id);
        if (condidatOpt.isPresent()) {
            Condidat condidat = condidatOpt.get();

            // Retirer le candidat de l'offre associée (si nécessaire)
            Offre offre = condidat.getOffre();
            if (offre != null) {
                offre.getCondidats().remove(condidat);
                offreRepository.save(offre);
            }

            condidatRepository.deleteById(id);
            return ResponseEntity.ok("Condidat supprimé avec succès.");
        } else {
            return ResponseEntity.status(404).body("Condidat non trouvé.");
        }
    }

    // Reste des fonctions inchangées
    @PostMapping("/update")
    public ResponseEntity<String> modifierCondidat(@RequestBody Condidat updatedCondidat) {
        return condidatRepository.findById(updatedCondidat.getId_Condidat()).map(condidat -> {
            condidat.setCv(updatedCondidat.getCv());
            condidat.setLettre_mot(updatedCondidat.getLettre_mot());
            condidat.setStatut(updatedCondidat.getStatut());
            if (updatedCondidat.getOffre() != null) {
                Optional<Offre> offre = offreRepository.findById(updatedCondidat.getOffre().getId_Offre());
                offre.ifPresent(condidat::setOffre);
            }
            condidatRepository.save(condidat);
            return ResponseEntity.ok("Condidat modifié avec succès.");
        }).orElse(ResponseEntity.status(404).body("Condidat introuvable."));
    }

    @GetMapping
    public List<Condidat> getAllCondidats() {
        return condidatRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Condidat> getCondidatById(@PathVariable long id) {
        return condidatRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }*/
}
