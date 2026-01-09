package com.example.demo.Controllers;

import com.example.demo.Entities.Notification;
import com.example.demo.Entities.Employe;
import com.example.demo.Repositories.EmployeRepositories;
import com.example.demo.Repositories.NotificationRepositories;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
public class NotificationController {

    /*@Autowired
    private NotificationRepositories notificationRepository;

    @Autowired
    private EmployeRepositories employeRepository;

    // ✅ Ajouter une notification avec affectation à un employé
    @PostMapping("/add")
    public ResponseEntity<String> ajouterNotification(@RequestBody Notification newNotification) {
        if (newNotification.getEmploye() != null) {
            Optional<Employe> optionalEmploye = employeRepository.findById(newNotification.getEmploye().getId_Employe());

            if (optionalEmploye.isPresent()) {
                Employe employe = optionalEmploye.get();

                // Associer l'employé à la notification
                newNotification.setEmploye(employe);
                notificationRepository.save(newNotification); // Sauvegarder d'abord pour générer l'ID

                // Ajouter la notification à la liste dans l'employé
                employe.getNotifications().add(newNotification);
                employeRepository.save(employe);

                return ResponseEntity.ok("Notification ajoutée et affectée à l'employé avec succès.");
            } else {
                return ResponseEntity.status(404).body("Employé non trouvé.");
            }
        } else {
            return ResponseEntity.status(400).body("Aucun employé spécifié pour la notification.");
        }
    }

    // ✅ Modifier une notification
    @PostMapping("/update")
    public ResponseEntity<String> modifierNotification(@RequestBody Notification updatedNotification) {
        Optional<Notification> optionalNotif = notificationRepository.findById(updatedNotification.getId_Notification());
        if (optionalNotif.isPresent()) {
            Notification notification = optionalNotif.get();

            notification.setMessage(updatedNotification.getMessage());
            notification.setDate(updatedNotification.getDate());
            notificationRepository.save(notification);

            return ResponseEntity.ok("Notification modifiée avec succès.");
        } else {
            return ResponseEntity.status(404).body("Notification non trouvée.");
        }
    }

    // ✅ Supprimer une notification
    @GetMapping("/delete")
    public ResponseEntity<String> supprimerNotification(@RequestParam long id) {
        Optional<Notification> optionalNotif = notificationRepository.findById(id);
        if (optionalNotif.isPresent()) {
            Notification notif = optionalNotif.get();

            // Retirer la notification de la liste de l'employé
            Employe employe = notif.getEmploye();
            if (employe != null) {
                employe.getNotifications().remove(notif);
                employeRepository.save(employe);
            }

            notificationRepository.deleteById(id);
            return ResponseEntity.ok("Notification supprimée avec succès.");
        } else {
            return ResponseEntity.status(404).body("Notification non trouvée.");
        }
    }*/
    
    
}
