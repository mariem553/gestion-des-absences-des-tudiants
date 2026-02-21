package projetJava.service;

// Import des classes nécessaires pour les opérations de l'application
import java.util.Scanner;
import java.util.List;
import java.util.Date;
import projetJava.dao.*;
import projetJava.model.*;

public class ApplicationOperation {
    // Service pour les opérations sur les absences (statistiques, graphiques, etc.)
    private AbsenceOperation absenceOperation;
    // Service pour l'authentification des utilisateurs
    private AuthentificationOperation authOper;
    // Scanner pour lire les entrées utilisateur
    private Scanner scanner;
    
    // Constructeur : initialise les services et le scanner
    public ApplicationOperation() {
        this.absenceOperation = new AbsenceOperation();
        this.authOper = new AuthentificationOperation();
        this.scanner = new Scanner(System.in);
    }
    
    // Méthode principale qui démarre l'application
    public void demarrer() {
        // Affiche le titre de l'application
        System.out.println("\n GESTION DES ABSENCES * UNIVERSITÉ * ");

        // Demande à l'utilisateur s'il souhaite charger des données de test
        System.out.print("\n Voulez vous charger vos données (o/n) : ");
        String reponse = scanner.nextLine();
        if (reponse.equalsIgnoreCase("o")) {
            System.out.println("Ok Alors Chargement des données...");
            // Charge les données de test via la classe Initialisation
            Initialisation.initialiserDonneesTest();
        }
        
        // Tentatives de connexion (maximum 3 tentatives)
        boolean connexionReussie = false;
        int tentatives = 0;
        
        while (!connexionReussie && tentatives < 3) {
            connexionReussie = authOper.seConnecter(scanner);
            tentatives++;
            
            // Affiche le numéro de la prochaine tentative si la connexion a échoué
            if (!connexionReussie && tentatives < 3) {
                System.out.println("\n⚠ Tentative " + (tentatives + 1) + "/3");
            }
        }
        
        // Si la connexion a échoué après 3 tentatives, ferme l'application
        if (!connexionReussie) {
            System.out.println("\n❌ Trop de tentatives échouées. Application fermée.");
            return;
        }
        
        // Récupère le rôle et l'utilisateur connecté pour afficher le menu approprié
        String role = authOper.getRoleUtilisateur();
        User utilisateur = authOper.getUtilisateurConnecte();
        
        boolean continuer = true;
        
        // Boucle principale de l'application : affiche le menu en fonction du rôle
        while (continuer) {
            if ("Etudiant".equals(role)) {
                continuer = menuEtudiant((Etudiant) utilisateur);
            } else if ("Enseignant".equals(role)) {
                continuer = menuEnseignant((Enseignant) utilisateur);
            } else if ("Responsable".equals(role)) {
                continuer = menuResponsable((Responsable) utilisateur);
            } else {
                System.out.println("❌ Rôle non reconnu !");
                continuer = false;
            }
        }
        
        // Déconnecte l'utilisateur à la fin de l'application
        authOper.seDeconnecter();
    }

    // Menu pour les étudiants
    private boolean menuEtudiant(Etudiant etudiant) {
        // Affiche l'en-tête du menu étudiant avec son nom
        System.out.println("\n" + "=".repeat(50));
        System.out.println("👨‍🎓 MENU ÉTUDIANT - " + etudiant.getPrenom() + " " + etudiant.getNom());
        System.out.println("=".repeat(50));
        System.out.println("1. 📋 Consulter mes absences");
        System.out.println("0. 🚪 Déconnexion");
        System.out.print("\nVotre choix : ");
        
        try {
            int choix = scanner.nextInt();
            scanner.nextLine(); // Nettoyer le buffer du scanner
            
            switch (choix) {
                case 1:
                    consulterMesAbsences(etudiant);
                    break;
                case 0:
                    return false; // Déconnexion : quitte le menu
                default:
                    System.out.println("❌ Choix invalide !");
            }
        } catch (Exception e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            scanner.nextLine(); // Nettoyer le buffer en cas d'erreur
        }
        return true; // Continue à afficher le menu
    }
    
    // Méthode pour consulter les absences de l'étudiant connecté
    private void consulterMesAbsences(Etudiant etudiant) {
        System.out.println("\n📋 MES ABSENCES");
        System.out.println("=".repeat(40));
        
        AbsenceDAO absenceDAO = new AbsenceDAO();
        // Récupère la liste des absences de l'étudiant
        List<Absence> absences = absenceDAO.absencesetudiant(etudiant.getId());
        
        if (absences.isEmpty()) {
            System.out.println("✅ Aucune absence enregistrée.");
        } else {
            // Affiche chaque absence avec ses détails
            for (Absence absence : absences) {
                System.out.println("Matière: " + absence.getIdMatiere() + 
                                 " - Séance: " + absence.getNumSeance() + 
                                 " - Date: " + absence.getDateAbsence() + 
                                 " - Justification: " + absence.getJustification());
            }
            System.out.println("Total des absences : " + absences.size() );
        }
    }
    

    // Menu pour les enseignants
    private boolean menuEnseignant(Enseignant enseignant) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("👨‍🏫 MENU ENSEIGNANT - " + enseignant.getPrenom() + " " + enseignant.getNom());
        System.out.println("=".repeat(50));
        System.out.println("1. 📋 Consulter les absences de mes étudiants");
        System.out.println("2. ➕ Ajouter une absence");
        System.out.println("0. 🚪 Déconnexion");
        System.out.print("\nVotre choix : ");
        
        try {
            int choix = scanner.nextInt();
            scanner.nextLine(); // Nettoyer le buffer
            
            switch (choix) {
                case 1:
                    voirmesEtudiantsAbsents(enseignant);
                    break;
                case 2:
                    ajouterAbsence(enseignant);
                    break;
                case 0:
                    return false; // Déconnexion
                default:
                    System.out.println("❌ Choix invalide !");
            }
        } catch (Exception e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            scanner.nextLine();
        }
        return true; // Continue le menu
    }
    
    // Méthode pour afficher les étudiants absents des classes de l'enseignant
    private void voirmesEtudiantsAbsents(Enseignant enseignant) {
        System.out.println("\n📋 MES ÉTUDIANTS ABSENTS");
        System.out.println("=".repeat(40));
        
        AbsenceDAO absenceDAO = new AbsenceDAO();
        // Récupère toutes les absences
        List<Absence> toutesAbsences = absenceDAO.afficheAbsences();
        
        CorrespondanceDAO correspondanceDAO = new CorrespondanceDAO();
        // Récupère les matières et classes que l'enseignant enseigne
        List<Correspondance> mesCorrespondances = correspondanceDAO.MatieresEnseignant(enseignant.getId());
        
        if (mesCorrespondances.isEmpty()) {
            System.out.println("❌ Aucune classe assignée à cet enseignant.");
            return;
        }
        
        boolean trouve = false;
        
        // Filtrer seulement les absences des étudiants de mes classes/matières
        for (Absence absence : toutesAbsences) {
            // Vérifie si cette absence concerne une de mes matières/classes
            for (Correspondance corr : mesCorrespondances) {
                if (absence.getIdMatiere() == corr.getIdMatiere()) {
                    // Vérifie si l'étudiant est dans cette classe
                    EtudiantDAO etudiantDAO = new EtudiantDAO();
                    Etudiant etudiant = etudiantDAO.EtudiantId(absence.getIdEtudiant());
                    
                    if (etudiant != null && etudiant.getIdClasse() == corr.getIdClasse()) {
                        System.out.println("Étudiant ID: " + absence.getIdEtudiant() + 
                                         " - Matière: " + absence.getIdMatiere() + 
                                         " - Séance: " + absence.getNumSeance() + 
                                         " - Date: " + absence.getDateAbsence() + 
                                         " - Justification: " + absence.getJustification());
                        trouve = true;
                        break;
                    }
                }
            }
        }
        
        if (!trouve) {
            System.out.println("✅ Aucun de vos étudiants n'est absent.");
        }
    }
    
    // Méthode pour ajouter une absence (enseignant)
    private void ajouterAbsence(Enseignant enseignant) {
        System.out.println("\n➕ AJOUTER UNE ABSENCE");
        System.out.println("=".repeat(40));
        
        try {
            CorrespondanceDAO correspondanceDAO = new CorrespondanceDAO();
            EtudiantDAO etudiantDAO = new EtudiantDAO();
            AbsenceDAO absenceDAO = new AbsenceDAO();
            
            // 1. Afficher les classes et matières de l'enseignant
            List<Correspondance> correspondances = correspondanceDAO.MatieresEnseignant(enseignant.getId());
            
            if (correspondances.isEmpty()) {
                System.out.println("❌ Aucune classe assignée à cet enseignant.");
                return;
            }
            
            System.out.println("Vos classes et vos matières :");
            int index = 1;
            for (Correspondance corr : correspondances) {
                ClasseDAO classeDAO = new ClasseDAO();
                MatiereDAO matiereDAO = new MatiereDAO();
                
                // Récupère les objets Classe et Matiere pour un affichage plus lisible
                projetJava.model.Classe classe = classeDAO.ClasseId(corr.getIdClasse());
                projetJava.model.Matiere matiere = matiereDAO.MatiereId(corr.getIdMatiere());
                
                if (classe != null && matiere != null) {
                    System.out.println(index + ". Classe: " + classe.getLibelle() + " - Matière: " + matiere.getLibelle());
                    index++;
                }
            }
            
            // 2. Choisir une correspondance (classe/matière)
            System.out.print("\nChoisir une classe/matière (numéro) : ");
            int choixCorr = scanner.nextInt() - 1; // -1 car l'affichage commence à 1
            scanner.nextLine();
            
            if (choixCorr < 0 || choixCorr >= correspondances.size()) {
                System.out.println("❌ Choix invalide !");
                return;
            }
            
            Correspondance corrChoisie = correspondances.get(choixCorr);
            
            // 3. Afficher les étudiants de cette classe
            List<Etudiant> etudiants = etudiantDAO.EtudiantClasse(corrChoisie.getIdClasse());
            
            System.out.println("\nÉtudiants de la classe :");
            for (Etudiant etudiant : etudiants) {
                System.out.println("ID: " + etudiant.getId() + " - " + 
                                 etudiant.getPrenom() + " " + etudiant.getNom());
            }
            
            // 4. Saisir les informations de l'absence
            System.out.print("\nID de l'étudiant : ");
            int idEtudiant = scanner.nextInt();
            scanner.nextLine();
            
            // Vérifier que l'étudiant est bien dans la classe
            boolean etudiantValide = false;
            for (Etudiant etudiant : etudiants) {
                if (etudiant.getId() == idEtudiant) {
                    etudiantValide = true;
                    break;
                }
            }
            
            if (!etudiantValide) {
                System.out.println("❌ Cet étudiant n'est pas dans votre classe !");
                return;
            }
            
            System.out.print("Numéro de séance : ");
            int numSeance = scanner.nextInt();
            scanner.nextLine();
            
            // Vérifier si l'absence existe déjà pour éviter les doublons
            if (absenceDAO.Absenceexiste(idEtudiant, corrChoisie.getIdMatiere(), numSeance)) {
                System.out.println("❌ Cette absence est déjà enregistrée !");
                return;
            }
            
            // Date par défaut : aujourd'hui
            Date dateAbsence = new Date();
            
            // Justification par défaut : "NON"
            String justification = "NON";
            
            // 5. Créer et ajouter l'absence
            Absence nouvelleAbsence = new Absence(
                idEtudiant,
                enseignant.getId(),
                corrChoisie.getIdMatiere(),
                numSeance,
                dateAbsence,
                justification
            );
            
            if (absenceDAO.ajouterAbsence(nouvelleAbsence)) {
                System.out.println("✅ Absence ajoutée avec succès !");
            } else {
                System.out.println("❌ Erreur lors de l'ajout de l'absence.");
            }
            
        } catch (Exception e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            scanner.nextLine();
        }
    }
    
    // ========== MENU RESPONSABLE (COMPLET) ==========
    // Menu pour les responsables (administrateurs)
    private boolean menuResponsable(Responsable responsable) {
        System.out.println("\n" + "=".repeat(45));
        System.out.println("👔 MENU RESPONSABLE - " + responsable.getPrenom() + " " + responsable.getNom());
        System.out.println("=".repeat(45));
        System.out.println("1. 📝 Gérer les absences");
        System.out.println("2. 📊 Créer des graphiques");
        System.out.println("3. 📊 Voir statistiques");
        System.out.println("4. ⚠ Vérifier les alertes");
        System.out.println("0. 🚪 Déconnexion");
        System.out.print("\nVotre choix : ");

        try {
            int choix = scanner.nextInt();
            scanner.nextLine();

            switch (choix) {
                case 1:
                    menuGestionAbsencesResponsable();
                    break;
                case 2:
                    absenceOperation.menuGraphiques();
                    break;
                case 3:
                    absenceOperation.menuStatistiques();
                    break; // Note: il manquait un break ici dans le code original, mais je l'ajoute pour la logique
                case 4:
                    absenceOperation.verifierAlertes();
                    break;
                case 0:
                    return false; // Déconnexion
                default:
                    System.out.println("❌ Choix invalide !");
            }
        } catch (Exception e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            scanner.nextLine();
        }
        return true; // Continue le menu
    }
    
    // Sous-menu pour la gestion des absences par le responsable
    private void menuGestionAbsencesResponsable() {
        while (true) {
            System.out.println("\n📝 GESTION DES ABSENCES");
            System.out.println("=".repeat(35));
            System.out.println("1. 📋 Consulter toutes les absences");
            System.out.println("2. ❌ Annuler une absence");
            System.out.println("3. 🔙 Retour");
            System.out.print("\nChoix : ");

            try {
                int choix = scanner.nextInt();
                scanner.nextLine();

                switch (choix) {
                    case 1:
                        absenceOperation.afficherToutesAbsences();
                        break;
                    case 2:
                        absenceOperation.annulerAbsence();
                        break;
                    case 3:
                        return; // Retour au menu précédent
                    default:
                        System.out.println("❌ Choix invalide");
                }
            } catch (Exception e) {
                System.out.println("❌ Erreur : " + e.getMessage());
                scanner.nextLine();
            }
        }
    }
}