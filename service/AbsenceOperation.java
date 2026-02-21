package projetJava.service;

import java.awt.Color;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;
import java.util.ArrayList;
import org.jfree.chart.*;
import org.jfree.chart.plot.*;
import org.jfree.data.category.*;
import org.jfree.data.general.*;
import projetJava.dao.AbsenceDAO;
//import projetJava.dao.Aucune;
import projetJava.dao.ClasseDAO;
import projetJava.dao.EtudiantDAO;
import projetJava.dao.MatiereDAO;
import projetJava.model.Absence;
import projetJava.model.Classe;
import projetJava.model.Etudiant;

public class AbsenceOperation {
    // Scanner pour la saisie utilisateur
	private static final Scanner scanner = new Scanner(System.in);
    
    // DAO pour accéder aux données
    private AbsenceDAO absenceDAO;
    private EtudiantDAO etudiantDAO;
    private ClasseDAO classeDAO;
    
    // Constructeur : initialisation des DAO
    public AbsenceOperation() {
        this.absenceDAO = new AbsenceDAO();
        this.etudiantDAO = new EtudiantDAO();
        this.classeDAO = new ClasseDAO();
        new MatiereDAO(); // Instanciation pour initialisation, mais non stockée
    }
    
 // ===== 1. GRAPHIQUES EN IMAGES (JFreeChart) =====

 // Graphique en barres : absences par classe
 public void GraphiqueClasses() {
     System.out.println("\n Création du graphique des classes");
     
     // Création d'un dataset pour le graphique en barres
     // DefaultCategoryDataset : chaque valeur est associée à une catégorie (ici, la classe)
     DefaultCategoryDataset dataset = new DefaultCategoryDataset();
     
     // Parcours de toutes les classes pour récupérer le nombre d'absences
     for (Classe c : classeDAO.afficheClasses()) {
         // Récupération du nombre d'absences pour cette classe
         int absences = absenceDAO.nbreAbsencesClasse(c.getIdClasse());
         
         // Ajout de cette valeur au dataset
         // "Absences" = nom de la série, c.getLibelle() = catégorie
         dataset.addValue(absences, "Absences", c.getLibelle());
     }
     
     // Création du graphique en barres avec les paramètres :
     // titre du graphique, label axe X, label axe Y, dataset, orientation, légende, tooltips, URLs
     JFreeChart chart = ChartFactory.createBarChart(
         "Absences par Classe",    // titre du graphique
         "Classes",                // label axe X
         "Nombre d'absences",      // label axe Y
         dataset,                  // données
         PlotOrientation.VERTICAL, // orientation des barres
         true,                     // afficher légende
         true,                     // afficher tooltips
         false                     // ne pas générer de URLs
     );
     
     // Fond du graphique en blanc
     chart.setBackgroundPaint(Color.white);
     
     // Nom du fichier de sortie
     String fileName = "graphique_classes.png";
     
     // Méthode pour enregistrer le graphique en PNG
     enregistrerGraphique(chart, fileName);
     
     // Confirmation
     System.out.println("Graphique enregistré : " + fileName);
 }

 // Graphique en camembert : absences par niveau
 public void GraphiqueNiveau() {
     System.out.println("\n Création du gaphique de niveau");

     // Création d'un dataset pour camembert
     DefaultPieDataset<String> dataset = new DefaultPieDataset<>();

     // Récupérer toutes les classes depuis la base
     List<Classe> classes = classeDAO.afficheClasses();
     Set<Integer> niveaux = new HashSet<>(); // ensemble pour stocker les niveaux distincts

     // Extraire les niveaux uniques de toutes les classes
     for (Classe c : classes) {
         niveaux.add(c.getNiveau());
     }

     // Pour chaque niveau, calculer le total des absences
     for (int niveau : niveaux) {
         int total = 0;

         // Récupérer les classes qui appartiennent à ce niveau
         List<Classe> classesNiveau = classeDAO.ClasseNiveau(niveau);
         for (Classe c : classesNiveau) {
             total += absenceDAO.nbreAbsencesClasse(c.getIdClasse());
         }

         // Ajouter la valeur au dataset si le total > 0
         if (total > 0) {
             dataset.setValue("Niveau " + niveau, total);
         }
     }

     // Création du graphique en camembert
     JFreeChart chart = ChartFactory.createPieChart(
         "Absences par Niveau", // titre
         dataset,               // données
         true, true, false      // légende, tooltips, URLs
     );

     // Fond du graphique en blanc
     chart.setBackgroundPaint(Color.white);

     // Nom du fichier de sortie
     String fileName = "graphique_niveau.png";
     enregistrerGraphique(chart, fileName);

     System.out.println("Graphique enregistré : " + fileName);
 }

 // Graphique en camembert : absences par filière
 public void GraphiqueFilieres() {
     System.out.println("\n Création du graphique des filières");
     
     // Dataset pour camembert
     DefaultPieDataset<String> dataset = new DefaultPieDataset<>();
     
     // Récupérer toutes les filières
     List<String> filieres = classeDAO.afficheFilieres();
     
     // Pour chaque filière, calculer le total des absences
     for (String filiere : filieres) {
         List<Classe> classes = classeDAO.ClasseFiliere(filiere);
         int total = 0;
         
         // Ajouter les absences de toutes les classes de cette filière
         for (Classe c : classes) {
             total += absenceDAO.nbreAbsencesClasse(c.getIdClasse());
         }
         
         // Ajouter au dataset si le total > 0
         if (total > 0) {
             dataset.setValue(filiere, total);
         }
     }
     
     // Création du graphique en camembert
     JFreeChart chart = ChartFactory.createPieChart(
         "Absences par Filière", // titre
         dataset,                // données
         true, true, false       // légende, tooltips, URLs
     );
     
     // Fond blanc
     chart.setBackgroundPaint(Color.white);
     
     // Nom du fichier de sortie
     String fileName = "graphique_filieres.png";
     enregistrerGraphique(chart, fileName);
     
     System.out.println("Graphique enregistré : " + fileName);
 }


    // Méthode utilitaire pour sauvegarder un graphique en PNG
    private void enregistrerGraphique(JFreeChart chart, String fileName) {
        try {
            // Création d'un objet File représentant le fichier de sortie
            File file = new File(fileName);
            // Utilisation de ChartUtils pour sauvegarder le graphique en PNG
            ChartUtils.saveChartAsPNG(file, chart, 1200, 600);
        } catch (IOException e) {
        	 // Capture des erreurs liées à l'écriture du fichier
            // Par exemple : disque plein, chemin invalide, droits insuffisants
            System.out.println("Oups....Erreur : " + e.getMessage());
        }
    }
    
    // ===== 2. STATISTIQUES SIMPLES =====
    
    // Statistiques globales : nombre total d'étudiants, classes, absences
    public void Statistiques() {
        System.out.println("\n Liste des Statistiques Globales");
        System.out.println("=".repeat(40));
        
        int totalEtudiants = etudiantDAO.afficheEtudiants().size();
        int totalClasses = classeDAO.afficheClasses().size();
        int totalAbsences = absenceDAO.afficheAbsences().size();
        
        System.out.println("Étudiants : " + totalEtudiants);
        System.out.println("Classes   : " + totalClasses);
        System.out.println("Absences  : " + totalAbsences);
        
        if (totalEtudiants > 0) {
            double moyenne = (double) totalAbsences / totalEtudiants;
            System.out.println("Moyenne   : " + String.format("%.2f", moyenne) + " absences/étudiant");
        }
        
        // Absences non justifiées
        int nonJustifiees = absenceDAO.absencesNonJustifiees().size();
        System.out.println("Non justifiées : " + nonJustifiees);
    }
    
    // Affichage des absences par classe
    public void afficherAbsencesClasse() {
        System.out.println("\n absences par classe");
        System.out.println("=".repeat(40));
        
        for (Classe c : classeDAO.afficheClasses()) {
            int absences = absenceDAO.nbreAbsencesClasse(c.getIdClasse());
            System.out.println(c.getLibelle() + " : " + absences + " absences");
        }
    }

    // Statistiques par filière
    public void StatistiquesFiliere() {
        System.out.println("\n  Liste des Statistiques par filiére");
        System.out.println("=".repeat(40));
        
        try {
            List<String> filieres = classeDAO.afficheFilieres();
            
            if (filieres.isEmpty()) {
                System.out.println("Oups....Aucune filière malheureusement .");
                return;
            }
            
            for (String filiere : filieres) {
                int absences = absenceDAO.nbreAbsencesParFiliere(filiere);
                
                // Compter le nombre d'étudiants par filière
                int totalEtudiantsFiliere = 0;
                List<Classe> classes = classeDAO.ClasseFiliere(filiere);
                for (Classe c : classes) {
                    totalEtudiantsFiliere += etudiantDAO.nbreEtudiantsClasse(c.getIdClasse());
                }
                
                // Calculer le taux d'absentéisme
                if (totalEtudiantsFiliere > 0) {
                    double taux = (double) absences / totalEtudiantsFiliere;
                    System.out.printf("%-20s : %,d absences (%,d étudiants, taux: %.2f)\n",
                        filiere, absences, totalEtudiantsFiliere, taux);
                } else {
                    System.out.printf("%-20s : %,d absences (aucun étudiant)\n",
                        filiere, absences);
                }
            }
            
        } catch (Exception e) {
            System.out.println("Oups....Erreur lors du calcul : " + e.getMessage());
        }
    }

    // Statistiques par niveau
    public void StatistiquesNiveau() {
        System.out.println("\n Liste des Statistiques par niveau");
        System.out.println("=".repeat(40));
        
        try {
            // Récupérer tous les niveaux distincts
            List<Classe> toutesClasses = classeDAO.afficheClasses();
            Set<Integer> niveaux = new HashSet<>();
            
            for (Classe c : toutesClasses) {
                niveaux.add(c.getNiveau());
            }
            
            if (niveaux.isEmpty()) {
                System.out.println("Oups....Aucun niveau disponible.");
                return;
            }
            
            // Trier les niveaux
            List<Integer> niveauxTries = new ArrayList<>(niveaux);
            java.util.Collections.sort(niveauxTries);
            
            for (int niveau : niveauxTries) {
                int absences = absenceDAO.nbreAbsencesNiveau(niveau);
                
                // Compter le nombre d'étudiants par niveau
                int totalEtudiantsNiveau = 0;
                List<Classe> classes = classeDAO.ClasseNiveau(niveau);
                for (Classe c : classes) {
                    totalEtudiantsNiveau += etudiantDAO.nbreEtudiantsClasse(c.getIdClasse());
                }
                
                // Calculer le taux d'absentéisme
                if (totalEtudiantsNiveau > 0) {
                    double taux = (double) absences / totalEtudiantsNiveau;
                    System.out.printf("Niveau %-10d : %,d absences (%,d étudiants, taux: %.2f)\n",
                        niveau, absences, totalEtudiantsNiveau, taux);
                } else {
                    System.out.printf("Niveau %-10d : %,d absences (aucun étudiant)\n",
                        niveau, absences);
                }
            }
            
        } catch (Exception e) {
            System.out.println("Oups....Erreur lors du calcul : " + e.getMessage());
        }
    }
    
    // ===== 4. ALERTES =====
    
    // Vérifier si un étudiant dépasse le seuil d'absences
    public void verifierAlertes() {
        System.out.println("\n VÉRIFICATION DES ALERTES");
        System.out.println("=".repeat(40));
        
        List<Etudiant> etudiants = etudiantDAO.afficheEtudiants();
        int seuil = 3; // seuil d'alerte
        boolean trouve = false;
        
        for (Etudiant e : etudiants) {
            int absences = absenceDAO.nbreAbsencesEtudiant(e.getId());
            if (absences >= seuil) {
                System.out.println("❌ " + e.getPrenom() + " " + e.getNom() + 
                                 " : " + absences + " absences");
                trouve = true;
            }
        }
        
        if (!trouve) {
            System.out.println("Oups....Aucune alerte pour le moment .");
        }
    }
    
    // ===== 5. GESTION DES ABSENCES =====
    
    public void afficherToutesAbsences() {
        absenceDAO.afficherAbsences();
    }
    
    public void afficherAbsencesNonJustifiees() {
        System.out.println("\n Liste des absences non justifiées");
        System.out.println("=".repeat(40));
        
        List<Absence> absences = absenceDAO.absencesNonJustifiees();
        for (Absence a : absences) {
            System.out.println("Étudiant " + a.getIdEtudiant() + 
                             " - Matière " + a.getIdMatiere() + 
                             " - Séance " + a.getNumSeance());
        }
        System.out.println("Total : " + absences.size() + " absence(s)");
    }
    
    // Annuler une absence selon l'ID étudiant
    public void annulerAbsence() {
        System.out.println("\n annulation des absences ");
        System.out.println("=".repeat(40));
        
        try {
            System.out.print("ID Étudiant : ");
            int idEtudiant = scanner.nextInt();
            
            boolean success = absenceDAO.supprimerAbsence(idEtudiant);
            if (success) {
                System.out.println(" Absence annulée avec sucées ");
            } else {
                System.out.println("Veuillez Vérifier vos informations.");
            }
            
        } catch (Exception e) {
            System.out.println("Oups....Erreur : " + e.getMessage());
        }
    }

    // ===== 6. MENU GRAPHIQUES =====
    
    public void menuGraphiques() {
        while (true) {
            System.out.println("\n Liste des graphiques");
            System.out.println("=".repeat(30));
            System.out.println("1. Graphique des classes");
            System.out.println("2. Graphique des filières");
            System.out.println("3. Graphique de niveau");
            System.out.println("4. Retour");
            System.out.print("\nChoix : ");
            
            try {
                int choix = scanner.nextInt();
                
                switch (choix) {
                    case 1:
                        GraphiqueClasses();
                        break;
                    case 2:
                        GraphiqueFilieres();
                        break;
                    case 3:
                    	GraphiqueNiveau();
                        break;
                    case 4:
                        return;
                    default:
                        System.out.println("Verifiez : Choix invalide");
                }
                
            } catch (Exception e) {
                System.out.println("Oups....Erreur : " + e.getMessage());
                scanner.nextLine(); // vider le buffer en cas d'erreur
            }
        }
    }
    
    // ===== 7. MENU STATISTIQUES MISE À JOUR =====
    
    public void menuStatistiques() {
        while (true) {
            System.out.println("\n Liste des statistiques");
            System.out.println("=".repeat(30));
            System.out.println("1. Statistiques générales");
            System.out.println("2. Statistiques par classe");
            System.out.println("3. Statistiques par filière");
            System.out.println("4. Statistiques par niveau");
            System.out.println("5. Retour");
            System.out.print("\nChoix : ");
            
            try {
                int choix = scanner.nextInt();
                
                switch (choix) {
                    case 1:
                        Statistiques();
                        break;
                    case 2:
                        afficherAbsencesClasse();
                        break;
                    case 3:
                        StatistiquesFiliere();
                        break;
                    case 4:
                        StatistiquesNiveau();
                        break;
                    case 5:
                        return;
                    default:
                        System.out.println("Verifiez : Choix invalide");
                }
                
            } catch (Exception e) {
                System.out.println("Oups.......Erreur : " + e.getMessage());
                scanner.nextLine(); // vider le buffer
            }
        }
    }
}
