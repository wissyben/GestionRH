package com.example.demo.Controllers;

import com.example.demo.Entities.Employe;
import com.example.demo.Entities.Evaluation;
import com.example.demo.Repositories.EmployeRepositories;
import com.example.demo.Repositories.EvaluationRepositories;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
public class EvaluationController {

    /*@Autowired
    private EvaluationRepositories evaluationRepository;

    @Autowired
    private EmployeRepositories employeRepository;

    // ✅ Ajouter une évaluation
    @PostMapping("/add")
    public Evaluation addEvaluation(@RequestBody Evaluation evaluation) {
        return evaluationRepository.save(evaluation);
    }

    // ✅ Modifier une évaluation
    @PutMapping("/update/{id}")
    public ResponseEntity<Evaluation> updateEvaluation(@PathVariable Long id, @RequestBody Evaluation updatedEvaluation) {
        Optional<Evaluation> optionalEvaluation = evaluationRepository.findById(id);
        if (optionalEvaluation.isPresent()) {
            Evaluation evaluation = optionalEvaluation.get();
            evaluation.setDate(updatedEvaluation.getDate());
            evaluation.setNote(updatedEvaluation.getNote());
            evaluation.setCommantaire(updatedEvaluation.getCommantaire());
            return ResponseEntity.ok(evaluationRepository.save(evaluation));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // ✅ Supprimer une évaluation
    @PostMapping("/delete")
    public String deleteEvaluation(@RequestParam Long id) {
        if (evaluationRepository.existsById(id)) {
            evaluationRepository.deleteById(id);
            return "Évaluation supprimée avec succès.";
        }
        return "Évaluation non trouvée.";
    }

    // ✅ Lister toutes les évaluations
    @GetMapping("/all")
    public List<Evaluation> getAllEvaluations() {
        return evaluationRepository.findAll();
    }

    // ✅ Affecter un employé à une évaluation
    @PostMapping("/{evaluationId}/affecter-employe/{employeId}")
    public ResponseEntity<Evaluation> affecterEmploye(
            @PathVariable Long evaluationId,
            @PathVariable Long employeId) {

        Optional<Evaluation> optionalEvaluation = evaluationRepository.findById(evaluationId);
        Optional<Employe> optionalEmploye = employeRepository.findById(employeId);

        if (optionalEvaluation.isPresent() && optionalEmploye.isPresent()) {
            Evaluation evaluation = optionalEvaluation.get();
            Employe employe = optionalEmploye.get();

            List<Employe> employes = evaluation.getEmploye();
            if (employes == null) {
                employes = new ArrayList<>();
            }

            if (!employes.contains(employe)) {
                employes.add(employe);
                evaluation.setEmploye(employes);
                evaluationRepository.save(evaluation);
            }

            return ResponseEntity.ok(evaluation);
        } else {
            return ResponseEntity.notFound().build();
        }
    }*/
}
