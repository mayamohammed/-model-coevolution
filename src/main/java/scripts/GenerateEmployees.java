package scripts;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class GenerateEmployees {
    
    private static final String[] FIRST_NAMES = {
        "Alice", "Bob", "Charlie", "Diana", "Ethan", "Fiona", "George", "Hannah",
        "Ian", "Julia", "Kevin", "Laura", "Michael", "Nina", "Oscar", "Paula",
        "Quentin", "Rachel", "Steve", "Tina", "Uma", "Victor", "Wendy", "Xavier",
        "Yvonne", "Zack", "Sophie", "Thomas", "Emma", "Lucas", "Olivia", "Noah",
        "Ava", "Liam", "Isabella", "William", "Sophia", "James", "Charlotte", "Benjamin",
        "Amelia", "Mason", "Mia", "Elijah", "Harper", "Oliver", "Evelyn", "Jacob", "Abigail", "Alexander"
    };
    
    private static final String[] LAST_NAMES = {
        "Martin", "Dupont", "Bernard", "Dubois", "Moreau", "Laurent", "Simon", "Michel",
        "Lefebvre", "Leroy", "Roux", "David", "Bertrand", "Morel", "Fournier", "Girard",
        "Bonnet", "Dupuis", "Lambert", "Fontaine", "Rousseau", "Vincent", "Muller", "Lefevre",
        "Faure", "Andre", "Mercier", "Blanc", "Guerin", "Boyer", "Garnier", "Chevalier",
        "Francois", "Legrand", "Gauthier", "Garcia", "Perrin", "Robin", "Clement", "Morin",
        "Nicolas", "Henry", "Roussel", "Mathieu", "Gautier", "Masson", "Marchand", "Durand", "Dumas", "Roy"
    };
    
    private static final String[] DEPARTMENTS = {
        "Recherche", "Developpement", "Marketing", "Ventes", "Ressources Humaines",
        "Finance", "Support Client", "Production", "Qualite", "Logistique"
    };
    
    public static void main(String[] args) {
        System.out.println("=== GENERATION DE 50 EMPLOYES ===");
        System.out.println();
        
        File dir = new File("models/demo/v1");
        if (!dir.exists()) {
            boolean created = dir.mkdirs();
            if (created) {
                System.out.println("Dossier cree : models/demo/v1/");
            }
        }
        
        System.out.println();
        System.out.println("Creation des fichiers...");
        System.out.println();
        
        int success = 0;
        
        for (int i = 1; i <= 50; i++) {
            String firstName = FIRST_NAMES[i - 1];
            String lastName = LAST_NAMES[i - 1];
            String email = firstName.toLowerCase() + "." + lastName.toLowerCase() + "@techcorp.com";
            double salary = 35000 + (Math.random() * 65000);
            String department = DEPARTMENTS[(i - 1) % DEPARTMENTS.length];
            
            String filename = String.format("employee_%03d.xmi", i);
            String filepath = "models/demo/v1/" + filename;
            
            try (FileWriter writer = new FileWriter(filepath)) {
                writer.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
                writer.write("<company:Employee xmi:version=\"2.0\" \n");
                writer.write("    xmlns:xmi=\"http://www.omg.org/XMI\" \n");
                writer.write("    xmlns:company=\"http://techcorp.com/hr/v1\"\n");
                writer.write("    firstName=\"" + firstName + "\" \n");
                writer.write("    lastName=\"" + lastName + "\" \n");
                writer.write("    email=\"" + email + "\" \n");
                writer.write("    salary=\"" + String.format("%.2f", salary) + "\" \n");
                writer.write("    department=\"" + department + "\"/>\n");
                
                success++;
                if (i % 10 == 0) {
                    System.out.printf("  [%d/50] %s\n", i, filename);
                }
                
            } catch (IOException e) {
                System.err.println("  Erreur : " + filename);
                e.printStackTrace();
            }
        }
        
        System.out.println();
        System.out.println("=== TERMINE ===");
        System.out.println("Fichiers crees avec succes : " + success);
        System.out.println("Emplacement : models/demo/v1/");
    }
}