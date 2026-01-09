package com.example.demo.Services;


import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class FacialRecognitionService {
	
	// URL du serveur Flask (à configurer dans application.properties)
    @Value("${facial.recognition.server.url:http://localhost:5000}")
    private String facialRecognitionServerUrl;
    
    private final RestTemplate restTemplate;
    
    public FacialRecognitionService() {
        this.restTemplate = new RestTemplate();
    }
    
    /**
     * Envoie une image pour traitement de reconnaissance faciale
     * @param base64Image Image encodée en base64
     * @return Résultat de la reconnaissance
     */
    /*public Map<String, Object> processImage(String base64Image) {
        try {
            // Préparer les en-têtes
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
            
            // Préparer les paramètres
            MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
            map.add("image", base64Image);
            
            // Créer la requête
            HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(map, headers);
            
            // Envoyer la requête au serveur Flask
            ResponseEntity<String> response = restTemplate.postForEntity(
                facialRecognitionServerUrl + "/process-face", 
                request, 
                String.class
            );
            
            // Parser la réponse (simple pour cet exemple)
            Map<String, Object> result = new HashMap<>();
            String responseBody = response.getBody();
            
            // Pour simplifier, on suppose ici que le serveur Flask renvoie une réponse JSON
            // Dans un cas réel, vous devriez parser le HTML ou demander à Flask de renvoyer du JSON
            if (responseBody != null && responseBody.contains("Personne non reconnue")) {
                result.put("success", false);
                result.put("message", "Personne non reconnue");
            } else if (responseBody != null && responseBody.contains("success")) {
                result.put("success", true);
                // Extraire le nom (simplifié ici)
                String name = extractName(responseBody);
                result.put("name", name);
                result.put("timestamp", java.time.LocalDateTime.now().toString());
            } else {
                result.put("success", false);
                result.put("message", "Erreur lors de la reconnaissance faciale");
            }
            
            return result;
        } catch (Exception e) {
            Map<String, Object> errorResult = new HashMap<>();
            errorResult.put("success", false);
            errorResult.put("message", "Erreur: " + e.getMessage());
            return errorResult;
        }
    }
    
    /**
     * Récupère la liste des présences pour une date donnée
     * @param date Date au format YYYY-MM-DD (si null, utilise la date du jour)
     * @return Liste des présences
     */
    /*public List<Map<String, Object>> getAttendanceList(LocalDate date) {
        if (date == null) {
            date = LocalDate.now();
        }
        
        try {
            String formattedDate = date.format(DateTimeFormatter.ISO_DATE);
            
            // Récupérer les données du serveur Flask
            // Note: Vous devrez ajouter un endpoint dans le serveur Flask pour cela
            ResponseEntity<Map[]> response = restTemplate.getForEntity(
                facialRecognitionServerUrl + "/api/attendance/" + formattedDate, 
                Map[].class
            );
            
            Map[] attendanceArray = response.getBody();
            List<Map<String, Object>> result = new ArrayList<>();
            
            if (attendanceArray != null) {
                for (Map attendance : attendanceArray) {
                    result.add(attendance);
                }
            }
            
            return result;
        } catch (Exception e) {
            System.err.println("Erreur lors de la récupération des présences: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    /**
     * Extrait le nom à partir de la réponse HTML (méthode simplifiée)
     */
    /*private String extractName(String html) {
        // Méthode simplifiée - dans une vraie implémentation, utilisez un parser HTML
        int nameIndex = html.indexOf("name=") + 5;
        int endIndex = html.indexOf("\"", nameIndex);
        if (nameIndex > 5 && endIndex > nameIndex) {
            return html.substring(nameIndex, endIndex);
        }
        return "Inconnu";
    }*/
}
