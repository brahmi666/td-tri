public class Main {
    public static void main(String[] args) {
        System.out.println("=== Test de la classe Etudiant ===");
        
        Etudiant e1 = new Etudiant();
      
        System.out.println("Etudiant créé avec constructeur vide: " + e1);
        
        e1.setId(1);
        e1.setNom("Dupont");
     
        e1.setPrenom("Jean");
        System.out.println("Après setters: " + e1);
        
        Etudiant e2 = new Etudiant(2, "Martin", "Marie");
        System.out.println("Etudiant créé avec constructeur paramétré: " + e2);
        
        System.out.println("\nTest des getters pour e2:");
        
        System.out.println("ID: " + e2.getId());
        System.out.println("Nom: " + e2.getNom());
        System.out.println("Prénom: " + e2.getPrenom());
        
        Etudiant e3 = new Etudiant(1, "Durand", "Pierre");
        System.out.println("\nTest de equals():");
       
        System.out.println("e1.equals(e2): " + e1.equals(e2)); // false
        System.out.println("e1.equals(e3): " + e1.equals(e3)); // true (même id)
        
        System.out.println("\nTest de toString():");
        System.out.println(e1.toString());
        System.out.println(e2.toString());
        
        System.out.println("\n=== Test de GestionUniversity ===");
        
        GestionUniversity gestion = new GestionUniversity();
        
        System.out.println("\nAjout d'étudiants:");
             gestion.ajouterEtudiant(new Etudiant(3, "Bernard", "Sophie"));
        gestion.ajouterEtudiant(new Etudiant(1, "Dupont", "Jean"));

        gestion.ajouterEtudiant(new Etudiant(5, "Leclerc", "Paul"));
           gestion.ajouterEtudiant(new Etudiant(2, "Martin", "Marie"));
        
        System.out.println("\nListe des étudiants:");

        gestion.displayEtudiants();
        

        System.out.println("\nRecherche d'un étudiant par objet:");
        Etudiant rechercheE = new Etudiant(2, "", "");
        System.out.println("Recherche étudiant id=2: " + gestion.rechercherEtudiant(rechercheE));
        
        System.out.println("\nRecherche d'un étudiant par nom:");
        System.out.println("Recherche 'Dupont': " + gestion.rechercherEtudiant("Dupont"));
        System.out.println("Recherche 'Inconnu': " + gestion.rechercherEtudiant("Inconnu"));
        

        System.out.println("\nTri des étudiants par ID:");
        gestion.trierEtudiantsParId();
        gestion.displayEtudiants();
        
        System.out.println("\nTri des étudiants par nom:");
        gestion.trierEtudiantsParNom();
        gestion.displayEtudiants();
        


        System.out.println("\nSuppression de l'étudiant id=3:");
        gestion.supprimerEtudiant(new Etudiant(3, "", ""));
        gestion.displayEtudiants();
    }
}
