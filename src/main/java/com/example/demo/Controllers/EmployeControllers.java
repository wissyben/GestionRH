package com.example.demo.Controllers;

import com.example.demo.Entities.Employe;
import com.example.demo.Repositories.CondidatRepositories;
import com.example.demo.Repositories.CongeRepositories;
import com.example.demo.Repositories.EmployeRepositories;
import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
public class EmployeControllers {

    @Autowired
    private EmployeRepositories employeRepository;
    
    @Autowired
    private CondidatRepositories condidatRepository;
    
    @Autowired
    private CongeRepositories congeRepository;
    
    @GetMapping("/dashboard")
    public String afficherDashboard(Model model) {
        long totalEmployes = employeRepository.count();

        long condidatsApprouves = condidatRepository.countByStatus("approuver");
        long congesAttente = congeRepository.countByStatut("En attente");
        long congesNonApprouves = congeRepository.countByStatut("Rejeté");
        List<Employe> derniersEmployes = employeRepository.findSixRandomEmployes();
        model.addAttribute("totalEmployes", totalEmployes);
        model.addAttribute("condidatsApprouves", condidatsApprouves);
        model.addAttribute("congesAttente", congesAttente);
        model.addAttribute("congesNonApprouves", congesNonApprouves);
        model.addAttribute("derniersEmployes", derniersEmployes);
        return "dashboard"; 
    }
    @GetMapping("/loge")
    public String loge() {
        return "LoginPage";
    }
    
    // Traitement de la soumission du formulaire de login
    @PostMapping("/login")
    public String authenticate(@RequestParam("email") String email,
                               @RequestParam("motDePasse") String motDePasse,
                               Model model,HttpSession session) {

        // Utilisation de la méthode login du repository pour rechercher l'employé
        Optional<Employe> optionalEmploye = employeRepository.login(email, motDePasse);

        if (optionalEmploye.isPresent()) {
            Employe employe = optionalEmploye.get();
            // Stocker l'id dans la session
            session.setAttribute("idEmploye", employe.getId_Employe());
            // Authentification réussie
            // Tester si l'employé appartient à un département ou a un statut spécifique
            if ("Manager".equals(employe.getPost())) {
                // Si l'employé est un administrateur, rediriger vers une page spécifique
                return "redirect:/ajouofrre";  // Page pour l'administrateur
            } else if ("Responsable RH".equals(employe.getPost())) {
                // Si l'employé est un manager, rediriger vers une autre page
                return "redirect:/dashboard";  // Page pour le manager
            } else { 
                // Si l'employé est dans un autre rôle, rediriger vers la page par défaut
                return "redirect:/afficherFormation";  // Page par défaut
            }
        } else {
            // Authentification échouée, renvoyer à la page de login avec un message d'erreur
            
            return "LoginPage";  // Rediriger vers la page de login avec un message d'erreur
        }
    }
    
    @GetMapping("/profil")
    public String afficherProfil(HttpSession session, Model model) {
        Long idEmploye = (Long) session.getAttribute("idEmploye");

        if (idEmploye == null) {
            return "redirect:/loge"; // rediriger vers la page de login
        }

        Optional<Employe> employeOpt = employeRepository.findById(idEmploye);
        if (employeOpt.isPresent()) {
            model.addAttribute("employe", employeOpt.get());
            return "profil"; // page du profil (profil.html)
        } else {
            // Employé non trouvé malgré un ID en session
            session.invalidate(); // sécuriser : on vide la session
            return "redirect:/loge";
        }
    }
    
    @GetMapping("/Déconnexion")
    public String Déconnexion(HttpSession session){
    	session.invalidate(); // sécuriser : on vide la session
    	return "redirect:/loge";
    }
    @GetMapping("/employes")
    public String afficherTousLesEmployes(Model model) {
    	Employe newemploye= new Employe();
		model.addAttribute("newemploye", newemploye);
        List<Employe> employes = employeRepository.findAll();
        model.addAttribute("employes", employes);
        return "listeEmployes"; // nom de la page HTML (listeEmployes.html)
    }

    @GetMapping("/employes/supprimer/{id}")
    public String supprimerEmploye(@PathVariable("id") Long id) {
        employeRepository.deleteById(id);
        return "redirect:/employes"; // redirige vers la liste des employés après suppression
    }

    @PostMapping("/employes/ajouter")
    public String ajouterEmploye(@ModelAttribute Employe employe,@RequestParam("post") String post,@RequestParam("typeContrat") String typeContrat) {
    	
    	employe.setType(typeContrat);
    	employe.setMotDePasse("pass12345");
    	employeRepository.save(employe);
        return "redirect:/employes"; // redirige vers la liste après ajout
    }

    @GetMapping("/modifier/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        System.out.println("Modifier employe id = " + id);
        Employe employe = employeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Employé invalide Id:" + id));
        model.addAttribute("employe", employe);
        return "employesEdit";
    }

    // Traiter la modification (après submit)
    @PostMapping("/modifier/{id}")
    public String updateEmploye(@PathVariable("id") Long id, @ModelAttribute("employe") Employe employe) {
        Employe existingEmploye = employeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Employé invalide Id:" + id));

        // Met à jour les champs (tu peux adapter selon tes champs)
        existingEmploye.setNom_Employe(employe.getNom_Employe());
        existingEmploye.setPrenom_Employe(employe.getPrenom_Employe());
        existingEmploye.setEmail_Employe(employe.getEmail_Employe());
        existingEmploye.setMotDePasse(employe.getMotDePasse());
        existingEmploye.setTelphone(employe.getTelphone());
        existingEmploye.setDate_embauche(employe.getDate_embauche());
        existingEmploye.setPost(employe.getPost());
        existingEmploye.setRole(employe.getRole());
        existingEmploye.setSalaire(employe.getSalaire());
        existingEmploye.setStatut(employe.getStatut());
        existingEmploye.setDepartement(employe.getDepartement());

        employeRepository.save(existingEmploye);
        return "redirect:/employes"; // redirige vers la liste des employés (à adapter)
    }
    
    
    /*@PostMapping("/add")
    public ResponseEntity<String> saveEmploye(@RequestBody Employe newEmploye) {
        EmpR.save(newEmploye);
        return ResponseEntity.ok("Employé enregistré avec succès !");
    }

    @GetMapping
    public List<Employe> getAllEmployes() {
        return EmpR.findAll();
    }

    @GetMapping("/search")
    public ResponseEntity<List<Employe>> searchEmployes(@RequestParam("keyword") String keyword) {
        List<Employe> results = EmpR.searchByKeyword(keyword);
        return ResponseEntity.ok(results);
    }
    
    @GetMapping("/by-departement")
    public ResponseEntity<List<Employe>> getByDepartement(@RequestParam("departement") String departement) {
        List<Employe> results = EmpR.findByDepartementIgnoreCase(departement);
        return ResponseEntity.ok(results);
    }
    
    @PostMapping("/update")
    public ResponseEntity<String> modifierEmploye(@RequestBody Employe updatedEmploye) {
        return EmpR.findById(updatedEmploye.getId_Employe()).map(employe -> {
            employe.setNom_Employe(updatedEmploye.getNom_Employe());
            employe.setPrenom_Employe(updatedEmploye.getPrenom_Employe());
            employe.setEmail_Employe(updatedEmploye.getEmail_Employe());
            employe.setTelphone(updatedEmploye.getTelphone());
            employe.setDate_embauche(updatedEmploye.getDate_embauche());
            employe.setPost(updatedEmploye.getPost());
            employe.setSalaire(updatedEmploye.getSalaire());
            employe.setStatut(updatedEmploye.getStatut());
            employe.setDepartement(updatedEmploye.getDepartement());

            EmpR.save(employe);
            return ResponseEntity.ok("Employé modifié avec succès !");
        }).orElse(ResponseEntity.status(404).body("Employé introuvable."));
    }

 // ✅ Afficher toutes les notifications d’un employé
    @GetMapping("/{id}/notifications")
    public ResponseEntity<List<Notification>> getNotificationsByEmploye(@PathVariable long id) {
        Optional<Employe> employeOpt = EmpR.findById(id);
        if (employeOpt.isPresent()) {
            Employe employe = employeOpt.get();
            List<Notification> notifications = employe.getNotifications();
            return ResponseEntity.ok(notifications);
        } else {
            return ResponseEntity.status(404).body(null);
        }
    }

    @GetMapping("/{id}/paies")
    public ResponseEntity<List<Paie>> getPaiesByEmployeId(@PathVariable Long id) {
        Optional<Employe> employeOptional = EmpR.findById(id);
        if (employeOptional.isPresent()) {
            Employe employe = employeOptional.get();
            List<Paie> paies = employe.getPaies();
            return ResponseEntity.ok(paies);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestParam String email, @RequestParam String password) {
        Optional<Employe> employe = EmpR.login(email, password);

        if (employe.isPresent()) {
            Employe e = employe.get();

            // Vérification du champ post
            String post = e.getPost().toLowerCase();

            switch (post) {
                case "hr_manager":
                    return ResponseEntity.ok("Bienvenue HR Manager : " + e.getNom_Employe());

                case "employee":
                    return ResponseEntity.ok("Bienvenue Employé : " + e.getNom_Employe());

                case "intern":
                    return ResponseEntity.ok("Bienvenue Stagiaire : " + e.getNom_Employe());

                case "candidate":
                    return ResponseEntity.ok("Bienvenue Candidat : " + e.getNom_Employe());

                default:
                    return ResponseEntity.status(403).body("Poste non reconnu.");
            }

        } else {
            return ResponseEntity.status(401).body("Email ou mot de passe incorrect.");
        }
    }*/


}
