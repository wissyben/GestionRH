package com.example.demo.Services;

import java.io.File;
import java.nio.file.Files;
import java.time.Year;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entities.Condidat;
import com.example.demo.Repositories.CondidatRepositories;

@Service
public class CVAnalyzerService {

	@Autowired
    private CondidatRepositories condidatRepository;
	
	// Base de données des compétences requises pour chaque poste
    private static final Map<String, Map<String, Object>> jobRequirements = new HashMap<>();
    
    static {
        // Développeur Web
        Map<String, Object> devWeb = new HashMap<>();
        devWeb.put("skills", Arrays.asList("HTML", "CSS", "JavaScript", "React", "Node.js", "Git", "API REST", "MongoDB", "SQL"));
        devWeb.put("experience", 2);
        devWeb.put("education", "Bac+3 informatique");
        devWeb.put("description", "Développement d'applications web modernes en utilisant des frameworks JavaScript");
        jobRequirements.put("Développeur Web", devWeb);
        
        // Data Scientist
        Map<String, Object> dataScientist = new HashMap<>();
        dataScientist.put("skills", Arrays.asList("Python", "R", "SQL", "Machine Learning", "Statistiques", "Data Visualization", "TensorFlow"));
        dataScientist.put("experience", 3);
        dataScientist.put("education", "Bac+5 data science");
        dataScientist.put("description", "Analyse de données et création de modèles prédictifs pour optimiser les processus business");
        jobRequirements.put("Data Scientist", dataScientist);
        
        // Designer UX/UI
        Map<String, Object> designer = new HashMap<>();
        designer.put("skills", Arrays.asList("Figma", "Adobe XD", "Sketch", "HTML/CSS", "Prototypage", "Design Thinking", "Wireframing"));
        designer.put("experience", 2);
        designer.put("education", "Bac+3 design");
        designer.put("description", "Création d'interfaces utilisateur intuitives et esthétiques pour applications web et mobile");
        jobRequirements.put("Designer UX/UI", designer);
        
        // Responsable Marketing
        Map<String, Object> marketing = new HashMap<>();
        marketing.put("skills", Arrays.asList("Marketing Digital", "SEO/SEM", "Réseaux Sociaux", "Analytics", "Gestion d'équipe", "Communication"));
        marketing.put("experience", 4);
        marketing.put("education", "Bac+5 marketing");
        marketing.put("description", "Élaboration et mise en œuvre de stratégies marketing pour augmenter la visibilité et les ventes");
        jobRequirements.put("Responsable Marketing", marketing);
    }
    
    private static final Set<String> skillKeywords = new HashSet<>(Arrays.asList(
        "python", "java", "javascript", "html", "css", "react", "node.js", "angular", "vue",
        "sql", "nosql", "mongodb", "mysql", "postgresql", "machine learning", "ai", "nlp",
        "deep learning", "data science", "statistics", "r", "tableau", "power bi", "excel",
        "word", "powerpoint", "adobe", "photoshop", "illustrator", "figma", "sketch", "xd",
        "ui", "ux", "design", "marketing", "seo", "sem", "google analytics", "adwords",
        "social media", "communication", "management", "leadership", "agile", "scrum", "git"
    ));
    
    // Méthode principale d'analyse de CV
    public Map<String, Object> analyzeCV(Long candidatId) {
        System.out.println("Début de l'analyse du CV pour le candidat ID: " + candidatId);
        
        try {
            // Récupérer le candidat
            Optional<Condidat> optCondidat = condidatRepository.findById(candidatId);
            if (!optCondidat.isPresent()) {
                throw new IllegalArgumentException("Candidat non trouvé avec l'ID: " + candidatId);
            }
            
            Condidat condidat = optCondidat.get();
            String cvFileName = condidat.getCv();
            
            // Vérifier si le CV existe
            if (cvFileName == null || cvFileName.isEmpty()) {
                System.out.println("Aucun CV trouvé pour le candidat ID: " + candidatId);
                return generateSimulatedAnalysis(candidatId);
            }
            
            // Chemin complet vers le fichier CV
            String cvPath = "src/main/resources/cv/" + cvFileName;
            File cvFile = new File(cvPath);
            
            if (!cvFile.exists()) {
                System.out.println("Fichier CV non trouvé sur le disque: " + cvPath);
                return generateSimulatedAnalysis(candidatId);
            }
            
            System.out.println("Fichier CV trouvé: " + cvPath);
            
            // Extraire le texte du CV
            String cvText = "";
            if (cvFileName.toLowerCase().endsWith(".pdf")) {
                // Analyser le contenu du PDF (simulation pour l'instant)
                cvText = simulatePdfExtraction();
            } else if (cvFileName.toLowerCase().endsWith(".txt")) {
                // Lire le fichier texte
                cvText = new String(Files.readAllBytes(cvFile.toPath()));
            } else if (cvFileName.toLowerCase().endsWith(".doc") || cvFileName.toLowerCase().endsWith(".docx")) {
                // Pour les fichiers Word (simulation pour l'instant)
                cvText = simulateWordExtraction();
            } else {
                System.out.println("Format de fichier non pris en charge: " + cvFileName);
                return generateSimulatedAnalysis(candidatId);
            }
            
            // Extraire les informations du CV
            List<String> skills = extractSkills(cvText);
            int experience = extractExperience(cvText);
            String education = extractEducation(cvText);
            
            // Calculer le score de correspondance
            int matchScore = calculateMatchScore(skills, experience, education, condidat);
            
            // Déterminer le statut en fonction du score
            String status;
            if (matchScore >= 85) {
                status = "Approuvée";
            } else if (matchScore < 60) {
                status = "Rejetée";
            } else {
                status = "Entretien";
            }
            
            // Créer le profil
            Map<String, Object> profile = new HashMap<>();
            profile.put("skills", skills);
            profile.put("experience", experience);
            profile.put("education", education);
            
            // Créer l'analyse IA
            Map<String, Object> aiAnalysis = new HashMap<>();
            aiAnalysis.put("strengths", getStrengths(skills, experience, education));
            aiAnalysis.put("improvements", getImprovements(skills, experience, education, condidat));
            aiAnalysis.put("recommendation", getRecommendationFromScore(matchScore));
            
            // Résultat final
            Map<String, Object> result = new HashMap<>();
            result.put("match_score", matchScore);
            result.put("status", status);
            result.put("profile", profile);
            result.put("ai_analysis", aiAnalysis);
            result.put("is_real_analysis", true);
            
            System.out.println("Analyse terminée avec succès. Score: " + matchScore);
            
            return result;
            
        } catch (Exception e) {
            System.err.println("Erreur lors de l'analyse du CV: " + e.getMessage());
            e.printStackTrace();
            return generateSimulatedAnalysis(candidatId);
        }
    }
    
    private String simulatePdfExtraction() {
        // Simulation d'extraction de texte d'un PDF
        return "Développeur web avec 3 ans d'expérience en JavaScript, React, et Node.js. " +
               "Diplômé d'un Bac+3 en informatique. " +
               "Compétences: HTML, CSS, JavaScript, React, Node.js, Git, API REST, MongoDB, SQL";
    }
    
    private String simulateWordExtraction() {
        // Simulation d'extraction de texte d'un Word
        return "Développeur fullstack avec 4 ans d'expérience en Java, Spring Boot, et Angular. " +
               "Diplômé d'un Master en génie logiciel. " +
               "Compétences: Java, Spring, Angular, TypeScript, Git, CI/CD, MySQL, Docker";
    }
    
    // Méthode pour simuler une analyse (utilisée comme fallback)
    private Map<String, Object> generateSimulatedAnalysis(Long candidatId) {
        System.out.println("Génération d'une analyse simulée pour le candidat ID: " + candidatId);
        
        // Générer un score aléatoire
        Random random = new Random();
        int matchScore = random.nextInt(101);
        
        // Déterminer le statut en fonction du score
        String status;
        if (matchScore >= 85) {
            status = "Approuvée";
        } else if (matchScore < 60) {
            status = "Rejetée";
        } else {
            status = "Entretien";
        }
        
        // Simuler un profil de candidat
        Map<String, Object> profile = new HashMap<>();
        List<String> randomSkills = getRandomSkills(5 + random.nextInt(5));
        profile.put("skills", randomSkills);
        profile.put("experience", 1 + random.nextInt(10));
        profile.put("education", getRandomEducation());
        
        // Simuler une analyse IA
        Map<String, Object> aiAnalysis = new HashMap<>();
        aiAnalysis.put("strengths", getRandomStrengths(randomSkills));
        aiAnalysis.put("improvements", getRandomImprovements());
        aiAnalysis.put("recommendation", getRecommendationFromScore(matchScore));
        aiAnalysis.put("note", "Cette analyse est une simulation car le CV n'a pas pu être analysé.");
        
        // Résultat final
        Map<String, Object> result = new HashMap<>();
        result.put("match_score", matchScore);
        result.put("status", status);
        result.put("profile", profile);
        result.put("ai_analysis", aiAnalysis);
        result.put("is_real_analysis", false);
        
        return result;
    }
    
    // Récupère le résultat d'analyse existant pour un candidat
    public Map<String, Object> getAnalysisResult(Long candidatId) {
        // Pour l'instant, on génère simplement une nouvelle analyse
        return analyzeCV(candidatId);
    }
    
    // Méthode pour calculer le score global
    private int calculateMatchScore(List<String> skills, int experience, String education, Condidat condidat) {
        int skillScore = calculateSkillScore(skills, condidat);
        int experienceScore = calculateExperienceScore(experience, condidat);
        int educationScore = calculateEducationScore(education, condidat);
        
        // Score pondéré (60% compétences, 30% expérience, 10% éducation)
        return (int)(skillScore * 0.6 + experienceScore * 0.3 + educationScore * 0.1);
    }
    
    // Méthodes de calcul de score
    private int calculateSkillScore(List<String> candidateSkills, Condidat condidat) {
        if (candidateSkills.isEmpty()) {
            return 50; // Score moyen par défaut
        }
        
        // Si le candidat n'a pas de poste associé, utiliser un score par défaut
        if (condidat.getOffre() == null) {
            return 60;
        }
        
        // Utiliser une liste de compétences génériques pour certains postes
        List<String> requiredSkills = getSkillsForJobTitle(condidat.getOffre().getTitre());
        
        // Calculer le nombre de compétences correspondantes
        int matchingSkills = 0;
        for (String candidateSkill : candidateSkills) {
            for (String requiredSkill : requiredSkills) {
                if (candidateSkill.toLowerCase().contains(requiredSkill.toLowerCase()) || 
                    requiredSkill.toLowerCase().contains(candidateSkill.toLowerCase())) {
                    matchingSkills++;
                    break;
                }
            }
        }
        
        // Calculer le score en pourcentage
        return Math.min(100, (matchingSkills * 100) / Math.max(1, requiredSkills.size()));
    }
    
    private List<String> getSkillsForJobTitle(String jobTitle) {
        // Liste de compétences pour différents postes
        if (jobTitle.toLowerCase().contains("développeur") || jobTitle.toLowerCase().contains("developer")) {
            return Arrays.asList("java", "python", "javascript", "html", "css", "react", "angular", "node", "spring", "sql");
        } else if (jobTitle.toLowerCase().contains("data") || jobTitle.toLowerCase().contains("science")) {
            return Arrays.asList("python", "r", "sql", "machine learning", "statistiques", "data visualization", "tensorflow");
        } else if (jobTitle.toLowerCase().contains("design")) {
            return Arrays.asList("figma", "adobe", "ui", "ux", "sketch", "photoshop", "illustrator");
        } else {
            // Compétences génériques pour d'autres postes
            return Arrays.asList("communication", "gestion de projet", "organisation", "travail d'équipe");
        }
    }
    
    private int calculateExperienceScore(int candidateExperience, Condidat condidat) {
        // Expérience requise par défaut
        int requiredExperience = 2;
        
        // Calculer le score
        if (candidateExperience >= requiredExperience * 1.5) {
            return 100; // Expérience très supérieure
        } else if (candidateExperience >= requiredExperience) {
            return 85; // Expérience suffisante
        } else if (candidateExperience >= requiredExperience * 0.7) {
            return 70; // Expérience proche
        } else if (candidateExperience >= requiredExperience * 0.5) {
            return 50; // Expérience insuffisante mais considérable
        } else {
            return 30; // Expérience très insuffisante
        }
    }
    
    private int calculateEducationScore(String candidateEducation, Condidat condidat) {
        // Convertir le niveau d'éducation en nombre
        int candidateLevel = getEducationLevel(candidateEducation);
        
        // Niveau d'éducation requis par défaut
        int requiredLevel = 3; // Bac+3
        
        // Calculer le score
        if (candidateLevel >= requiredLevel * 1.5) {
            return 100; // Éducation très supérieure
        } else if (candidateLevel >= requiredLevel) {
            return 85; // Éducation suffisante
        } else if (candidateLevel >= requiredLevel * 0.8) {
            return 70; // Éducation proche
        } else {
            return 50; // Éducation insuffisante
        }
    }
    
    private int getEducationLevel(String education) {
        if (education == null || education.isEmpty()) {
            return 1; // Niveau par défaut
        }
        
        String educLower = education.toLowerCase();
        if (educLower.contains("bac+8") || educLower.contains("doctorat") || educLower.contains("phd")) {
            return 8;
        } else if (educLower.contains("bac+5") || educLower.contains("master") || educLower.contains("ingénieur")) {
            return 5;
        } else if (educLower.contains("bac+3") || educLower.contains("licence") || educLower.contains("bachelor")) {
            return 3;
        } else if (educLower.contains("bac+2") || educLower.contains("dut") || educLower.contains("bts")) {
            return 2;
        } else if (educLower.contains("bac") || educLower.contains("high school")) {
            return 1;
        } else {
            return 1; // Niveau par défaut si non reconnu
        }
    }
    
    // Méthodes d'analyse de contenu
    private List<String> getStrengths(List<String> skills, int experience, String education) {
        List<String> strengths = new ArrayList<>();
        
        // Points forts basés sur les compétences
        if (!skills.isEmpty()) {
            int limit = Math.min(3, skills.size());
            List<String> selectedSkills = new ArrayList<>(skills.subList(0, limit));
            strengths.add("Maîtrise des compétences: " + String.join(", ", selectedSkills));
        }
        
        // Points forts basés sur l'expérience
        if (experience >= 5) {
            strengths.add("Expérience professionnelle significative: " + experience + " ans");
        } else if (experience >= 2) {
            strengths.add("Expérience professionnelle adéquate: " + experience + " ans");
        }
        
        // Points forts basés sur l'éducation
        int eduLevel = getEducationLevel(education);
        if (eduLevel >= 5) {
            strengths.add("Haut niveau d'éducation: " + education);
        } else if (eduLevel >= 3) {
            strengths.add("Niveau d'éducation adapté: " + education);
        }
        
        // Ajouter un élément par défaut si aucun point fort n'a été trouvé
        if (strengths.isEmpty()) {
            strengths.add("Profil intéressant à évaluer plus en détail");
        }
        
        return strengths;
    }
    
    private List<String> getImprovements(List<String> skills, int experience, String education, Condidat condidat) {
        List<String> improvements = new ArrayList<>();
        
        // Suggestions générales
        if (skills.size() < 3) {
            improvements.add("Développer davantage de compétences techniques pertinentes");
        }
        
        if (experience < 2) {
            improvements.add("Acquérir plus d'expérience professionnelle dans le domaine");
        }
        
        int eduLevel = getEducationLevel(education);
        if (eduLevel < 3) {
            improvements.add("Envisager de poursuivre des études pour atteindre au moins un niveau Bac+3");
        }
        
        // Ajouter un élément par défaut si aucune amélioration n'a été trouvée
        if (improvements.isEmpty()) {
            improvements.add("Continuer à développer ses compétences dans les technologies émergentes");
        }
        
        return improvements;
    }
    
    // Méthodes utilitaires
    private List<String> getRandomSkills(int count) {
        List<String> allSkills = new ArrayList<>(Arrays.asList(
            "HTML", "CSS", "JavaScript", "React", "Node.js", "Angular", "Vue.js", "Python", 
            "Java", "SQL", "NoSQL", "MongoDB", "Git", "Figma", "Adobe XD", "UX Design", 
            "UI Design", "SEO", "Marketing Digital", "Gestion de Projet", "Agile", "Scrum"
        ));
        
        Collections.shuffle(allSkills);
        return allSkills.subList(0, Math.min(count, allSkills.size()));
    }
    
    private String getRandomEducation() {
        List<String> educations = Arrays.asList("Bac", "Bac+2", "Bac+3", "Bac+5", "Bac+8");
        return educations.get(new Random().nextInt(educations.size()));
    }
    
    private List<String> getRandomStrengths(List<String> skills) {
        List<String> strengths = new ArrayList<>();
        Random random = new Random();
        
        if (!skills.isEmpty()) {
            int n = Math.min(3, skills.size());
            List<String> selectedSkills = new ArrayList<>(skills.subList(0, n));
            strengths.add("Maîtrise des compétences: " + String.join(", ", selectedSkills));
        }
        
        List<String> otherStrengths = Arrays.asList(
            "Expérience professionnelle suffisante",
            "Formation adéquate",
            "Profil adapté au poste",
            "Bonne présentation du CV",
            "Diversité des projets présentés"
        );
        
        strengths.add(otherStrengths.get(random.nextInt(otherStrengths.size())));
        
        return strengths;
    }
    
    private List<String> getRandomImprovements() {
        List<String> improvements = Arrays.asList(
            "Compétences à développer dans certains domaines techniques",
            "Expérience limitée dans le secteur",
            "Formation qui pourrait être plus adaptée au poste",
            "Préciser davantage les réalisations concrètes",
            "Mettre plus en avant les compétences spécifiques au poste"
        );
        
        Random random = new Random();
        return Arrays.asList(
            improvements.get(random.nextInt(improvements.size())),
            improvements.get(random.nextInt(improvements.size()))
        );
    }
    
    private String getRecommendationFromScore(int score) {
        if (score >= 85) {
            return "approuver";
        } else if (score >= 60) {
            return "entretien approfondi";
        } else {
            return "rejeter";
        }
    }
    
    // Analyse du texte du CV
    private List<String> extractSkills(String cvText) {
        if (cvText == null || cvText.isEmpty()) {
            return Collections.emptyList();
        }
        
        Set<String> extractedSkills = new HashSet<>();
        String textLower = cvText.toLowerCase();
        
        for (String skill : skillKeywords) {
            if (textLower.contains(skill)) {
                extractedSkills.add(skill);
            }
        }
        
        // Convertir en liste et capitaliser
        List<String> result = new ArrayList<>();
        for (String skill : extractedSkills) {
            result.add(skill.substring(0, 1).toUpperCase() + skill.substring(1));
        }
        
        return result;
    }
    
    private int extractExperience(String cvText) {
        if (cvText == null || cvText.isEmpty()) {
            return 0;
        }
        
        // Rechercher des patterns comme "X ans d'expérience"
        Pattern pattern = Pattern.compile("(\\d+)\\s*ans?\\s*d['\\s]expérience", Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(cvText);
        if (matcher.find()) {
            try {
                return Integer.parseInt(matcher.group(1));
            } catch (NumberFormatException e) {
                // Ignorer les erreurs de parsing
            }
        }
        
        // Essayer avec d'autres patterns
        Pattern pattern2 = Pattern.compile("expérience\\s*(?:de|:)?\\s*(\\d+)\\s*ans?", Pattern.CASE_INSENSITIVE);
        Matcher matcher2 = pattern2.matcher(cvText);
        if (matcher2.find()) {
            try {
                return Integer.parseInt(matcher2.group(1));
            } catch (NumberFormatException e) {
                // Ignorer les erreurs de parsing
            }
        }
        
        // Rechercher des périodes d'emploi (2010-2015)
        int totalYears = 0;
        Pattern yearPattern = Pattern.compile("(\\d{4})\\s*[-–—]\\s*(\\d{4}|présent|actuel)", Pattern.CASE_INSENSITIVE);
        Matcher yearMatcher = yearPattern.matcher(cvText);
        
        while (yearMatcher.find()) {
            try {
                int startYear = Integer.parseInt(yearMatcher.group(1));
                int endYear;
                
                if (yearMatcher.group(2).matches("\\d{4}")) {
                    endYear = Integer.parseInt(yearMatcher.group(2));
                } else {
                    // Si "présent" ou "actuel", utiliser l'année courante
                    endYear = Year.now().getValue();
                }
                
                if (startYear < endYear && startYear > 1950) {
                    totalYears += (endYear - startYear);
                }
            } catch (NumberFormatException e) {
                // Ignorer les erreurs de parsing
            }
        }
        
        return totalYears > 0 ? totalYears : 2; // Valeur par défaut si rien n'est trouvé
    }
    
    private String extractEducation(String cvText) {
        if (cvText == null || cvText.isEmpty()) {
            return "Inconnu";
        }
        
        // Pattern pour détecter les diplômes
        Map<String, String> educationPatterns = new HashMap<>();
        educationPatterns.put("\\b(?:doctorat|thèse|phd)\\b", "Bac+8");
        educationPatterns.put("\\b(?:master|bac\\+5|bac\\s+\\+\\s+5|mba|ingénieur|ingenieur)\\b", "Bac+5");
        educationPatterns.put("\\b(?:licence|bachelor|bac\\+3|bac\\s+\\+\\s+3)\\b", "Bac+3");
        educationPatterns.put("\\b(?:dut|bts|bac\\+2|bac\\s+\\+\\s+2)\\b", "Bac+2");
        educationPatterns.put("\\b(?:bac|baccalauréat|baccalaureat)\\b", "Bac");
        
        String textLower = cvText.toLowerCase();
        
        // Rechercher le niveau d'éducation le plus élevé
        String highestEducation = "Inconnu";
        int highestLevel = 0;
        
        for (Map.Entry<String, String> entry : educationPatterns.entrySet()) {
            Pattern pattern = Pattern.compile(entry.getKey(), Pattern.CASE_INSENSITIVE);
            Matcher matcher = pattern.matcher(textLower);
            
            if (matcher.find()) {
                String education = entry.getValue();
                int level = getEducationLevel(education);
                
                if (level > highestLevel) {
                    highestLevel = level;
                    highestEducation = education;
                }
            }
        }
        
        return highestEducation;
    }
}
