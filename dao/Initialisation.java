package projetJava.dao;

import projetJava.model.*;        // Import de tous les modèles (Classe, Etudiant, Enseignant, etc.)
import java.util.Date;            // Pour la gestion des dates (absences)
import projetJava.util.DBConnection;

/**
 * Cette classe sert à insérer des données de test dans la base de données :
 * - classes
 * - étudiants
 * - enseignants
 * - responsables
 * - matières
 * - correspondances (enseignant-matière-classe)
 * - absences
 */
public class Initialisation {
    
    // Méthode principale d'initialisation des données de test
    public static void initialiserDonneesTest() {
        try {
            // ===== TEST DE CONNEXION À LA BASE =====
            // Vérifie que la connexion à la base de données fonctionne
            System.out.println("Test de connexion à la base...");
            DBConnection.getConnection().close();
            System.out.println("✓ Connexion avec succés à la base \n");
            
            // ===== INSTANCIATION DES DAO =====
            // Crée des instances de tous les DAO pour accéder aux tables
            ClasseDAO classeDAO = new ClasseDAO();
            EtudiantDAO etudiantDAO = new EtudiantDAO();
            EnseignantDAO enseignantDAO = new EnseignantDAO();
            ResponsableDAO responsableDAO = new ResponsableDAO();
            MatiereDAO matiereDAO = new MatiereDAO();
            CorrespondanceDAO correspondanceDAO = new CorrespondanceDAO();
            AbsenceDAO absenceDAO = new AbsenceDAO();
            
            // ===== 1. CRÉATION DES CLASSES =====
            // Tableau contenant toutes les classes à créer
            Classe[] classes = {
                new Classe(1, "Sciences De L'Info 1ère Année", 1, "Informatique"),
                new Classe(2, "Sciences De L'Info 2ème Année", 2, "Informatique"),
                
                new Classe(3, "Sciences De La Vie Et De La Terre 1ère Année", 1, "Svt"),
                new Classe(4, "Sciences De La Vie Et De La Terre 2ème Année", 2, "Svt"),
                
                new Classe(5, "Mathématiques appliquées 1ère Année", 1, "Mathématiques"),
                new Classe(6, "Mathématiques appliquées 2ème Année", 2, "Mathématiques")
            };
            
            // Insertion des classes si elles n'existent pas déjà
            for (Classe c : classes) {
                try {
                    // Vérifie si la classe existe avant de l'insérer (évite les doublons)
                    if (!classeExiste(classeDAO, c.getIdClasse())) {
                        classeDAO.ajouterClasse(c);
                        Thread.sleep(500); // Pause pour lisibilité / éviter surcharge
                    }
                } catch (Exception ex) {
                    System.out.println(" Erreur classe :" +ex.getMessage());
                }
            }
            // Message de confirmation après insertion des classes
            System.out.println("tab classe ajoutee avec succes!");
            Thread.sleep(1000); // Pause entre les étapes
            
            // ===== 2. CRÉATION DES ÉTUDIANTS =====
            // Définit un tableau d'étudiants avec leurs attributs
            Etudiant[] etudiants = {
                // Informatique 1A (classe 1)
                new Etudiant(11, "Ben Mansour", "Mohamed Amine", "med_amine@ben_mansour", "etudiant11", 1),
                new Etudiant(12, "Moussa", "Jihen", "jihen@moussa", "etudiant12", 1),
                new Etudiant(13, "Toumi", "Oussema", "oussema@toumi", "etudiant13", 1),
                
                // Informatique 2A (classe 2)
                new Etudiant(21, "Jomni", "Mariem", "mariem@jomni", "etudiant21", 2),
                new Etudiant(22, "Ben Abdallah", "Sirine", "sirine@ben_abdallah", "etudiant22", 2),
                
                // SVT (classes 3 et 4)
                new Etudiant(111, "Majdoubi", "Anas", "anas@majdoubi", "etudiant111", 3),
                new Etudiant(112, "Ayadi", "Maroua", "maroua@ayadi", "etudiant112", 3),
                new Etudiant(221, "Sallemi", "Ons", "ons@sallemi", "etudiant221", 4),
                
                // Mathématiques (classes 5 et 6)
                new Etudiant(1111, "Chokri", "Ines", "ines@chokri", "etudiant1111", 5),
                new Etudiant(2221, "Kouki", "Ela", "ela@kouki", "etudiant2221", 6),
            };
            
            // Insertion des étudiants
            for (int i = 0; i < etudiants.length; i++) {
                try {
                    // Vérifie si l'étudiant existe avant de l'insérer
                    if (!etudiantExiste(etudiantDAO, etudiants[i].getId())) {
                        etudiantDAO.ajouterEtudiant(etudiants[i]);
                        Thread.sleep(500);
                    }
                } catch (Exception ex) {
                    System.out.println("    Erreur étudiant :" +ex.getMessage());
                }
            }
            // Message de confirmation après insertion des étudiants
            System.out.println("tab etudiant ajoutee avec succes!");
            
            Thread.sleep(1000);
            
            // ===== 3. CRÉATION DES ENSEIGNANTS =====
            // Tableau contenant tous les enseignants à créer
            Enseignant[] enseignants = {
                new Enseignant(101, "Bouheni", "Taoufik", "taoufik.prof", "prof101"),
                new Enseignant(102, "Belarbi", "Sofiane", "sofiane.prof", "prof102"),
                new Enseignant(103, "Jerbi", "Latifa", "latifa.prof", "prof103"),
                new Enseignant(106, "Fehri", "Lobna", "lobna.prof", "prof106")
            };
            
            for (Enseignant e : enseignants) {
                try {
                    if (!enseignantExiste(enseignantDAO, e.getId())) {
                        enseignantDAO.ajouterEnseignant(e);
                        Thread.sleep(500);
                    }
                } catch (Exception ex) {
                    System.out.println("   Erreur enseignant :" + ex.getMessage());
                }
            }
            // Message de confirmation après insertion des enseignants
            System.out.println("tab enseignant ajoutee avec succes!");
            Thread.sleep(1000);
            
            // ===== 4. CRÉATION DES RESPONSABLES =====
            // Tableau contenant tous les responsables à créer
            Responsable[] responsables = {
                new Responsable(1101, "Azouz", "Manel", "manel.admin", "admin1101"),
                new Responsable(1102, "Rhaiem", "Hedi", "hedi.admin", "admin1102")
            };
            
            for (Responsable r : responsables) {
                try {
                    if (!responsableExiste(responsableDAO, r.getId())) {
                        responsableDAO.ajouterResponsable(r);
                        Thread.sleep(500);
                    }
                } catch (Exception ex) {
                    System.out.println("    Erreur responsable: " + ex.getMessage());
                }
            }
            // Message de confirmation après insertion des responsables
            System.out.println("tab responsable ajoutee avec succes!");
            Thread.sleep(1000);
            
            // ===== 5. CRÉATION DES MATIÈRES =====
            // Tableau contenant toutes les matières à créer
            Matiere[] matieres = {
                    new Matiere(00000, "Réseau Cellulaire"),
                    new Matiere(00001, "Programmation Java"),
                    new Matiere(00003, "Mathématiques Appliquées"),
                    new Matiere(00004, "Sciences naturelles"),
                    new Matiere(00007, "Iot")
            };
            
            for (Matiere m : matieres) {
                try {
                    if (!matiereExiste(matiereDAO, m.getIdMatiere())) {
                        matiereDAO.ajouterMatiere(m);
                        Thread.sleep(500);
                    }
                } catch (Exception ex) {
                    System.out.println("   Erreur matière : " + ex.getMessage());
                }
            }
            // Message de confirmation après insertion des matières
            System.out.println("tab matiere ajoutee avec succes!");
            Thread.sleep(1000);
            
            // ===== 6. CORRESPONDANCES ENSEIGNANT / MATIÈRE / CLASSE =====
            // Tableau qui lie les enseignants, matières et classes
            Object[][] correspondances = {
                {101, 00001, 1},  // Bouheni enseigne Java en Info 1A
                {102, 00003, 1},  // Belarbi enseigne Mathématiques Appliquées en Info 1A
                {101, 00001, 2},  // Bouheni enseigne Java en Info 2A
                {102, 00003, 2},  // Belarbi enseigne Mathématiques Appliquées en Info 2A
                {103, 00007, 2},  // Jerbi enseigne IoT en Info 2A
                {102, 00003, 5},  // Belarbi enseigne Mathématiques Appliquées en Maths 1A
                {102, 00003, 6},  // Belarbi enseigne Mathématiques Appliquées en Maths 2A
                {106, 00004, 3},  // Fehri enseigne Sciences naturelles en SVT 1A
                {106, 00004, 4},  // Fehri enseigne Sciences naturelles en SVT 2A
            };
            
            for (Object[] corr : correspondances) {
                try {
                    int idEnseignant = (int) corr[0];
                    int idMatiere = (int) corr[1];
                    int idClasse = (int) corr[2];
                    
                    if (!correspondanceExiste(correspondanceDAO, idEnseignant, idMatiere, idClasse)) {
                        Correspondance c = new Correspondance(idEnseignant, idMatiere, idClasse);
                        correspondanceDAO.ajouterCorrespondance(c);
                        Thread.sleep(500);
                    }
                } catch (Exception ex) {
                    System.out.println(" Erreur correspondance: " + ex.getMessage());
                }
            }
            // Message de confirmation après insertion des correspondances
            System.out.println("tab correspandance ajoutee avec succes!");
            
            // ===== 7. CRÉATION DES ABSENCES =====
            // Crée des dates pour les absences
            Date aujourdhui = new Date(); // Date actuelle
            Date avantHier = new Date(aujourdhui.getTime() - 2 * 24 * 60 * 60 * 1000); // Date d'il y a 2 jours
            
            // Tableau des absences à créer
            // Format: {idEtudiant, idEnseignant, idMatiere, numSeance, date, justification}
            Object[][] absences = {
                // Absences existantes
                {11, 101, 00001, 1, avantHier, "NON"},  // Étudiant 11 absent en Java, non justifié
                {22, 103, 00007, 1, avantHier, "NON"},  // Étudiant 22 absent en IoT, non justifié
                {112, 106, 00004, 1, avantHier, "OUI"}, // Étudiant 112 absent en Sciences naturelles, justifié
                {112, 106, 00004, 2, aujourdhui, "NON"},  // Étudiant 112 (Maroua Ayadi) absent aujourd'hui en Sciences naturelles (matière 00004)
            };
            
            for (Object[] abs : absences) {
                try {
                    int idEtudiant = (int) abs[0];
                    int idEnseignant = (int) abs[1];
                    int idMatiere = (int) abs[2];
                    int numSeance = (int) abs[3];
                    Date date = (Date) abs[4];
                    String justification = (String) abs[5];
                    
                    // Vérifie que l'absence n'existe pas déjà avant de l'ajouter
                    if (!absenceExiste(absenceDAO, idEtudiant, idMatiere, numSeance)) {
                        Absence a = new Absence(idEtudiant, idEnseignant, idMatiere, numSeance, date, justification);
                        absenceDAO.ajouterAbsence(a);
                        Thread.sleep(500);
                    }
                } catch (Exception ex) {
                    System.out.println("   Erreur absence: " + ex.getMessage());
                }
            }
            // Message de confirmation après insertion des absences
            System.out.println("tab absence ajoutee avec succes!");

        } catch (Exception e) {
            // Message d'erreur si une exception se produit pendant l'initialisation
            System.out.println("\n ERREUR PENDANT L'INITIALISATION:");
            System.out.println("Message: " + e.getMessage());
        }
    }
    
    // ===== MÉTHODES D'AIDE : VÉRIFICATION D'EXISTENCE =====
    // Elles évitent les doublons lors des insertions
    
    // Vérifie si une classe existe par son ID
    private static boolean classeExiste(ClasseDAO dao, int id) {
        try { return dao.ClasseId(id) != null; }
        catch (Exception e) { return false; }
    }
    
    // Vérifie si un étudiant existe par son ID
    private static boolean etudiantExiste(EtudiantDAO dao, int id) {
        try { return dao.EtudiantId(id) != null; }
        catch (Exception e) { return false; }
    }
    
    // Vérifie si un enseignant existe par son ID
    private static boolean enseignantExiste(EnseignantDAO dao, int id) {
        try { return dao.EnseignantId(id) != null; }
        catch (Exception e) { return false; }
    }
    
    // Vérifie si un responsable existe par son ID
    private static boolean responsableExiste(ResponsableDAO dao, int id) {
        try { return dao.ResponsableId(id) != null; }
        catch (Exception e) { return false; }
    }
    
    // Vérifie si une matière existe par son ID
    private static boolean matiereExiste(MatiereDAO dao, int id) {
        try { return dao.MatiereId(id) != null; }
        catch (Exception e) { return false; }
    }
    
    // Vérifie si une correspondance existe (triplet enseignant-matière-classe)
    private static boolean correspondanceExiste(CorrespondanceDAO dao, int idEns, int idMat, int idClasse) {
        try { return dao.Correspondanceexiste(idEns, idMat, idClasse); }
        catch (Exception e) { return false; }
    }
    
    // Vérifie si une absence existe (étudiant, matière et numéro de séance)
    private static boolean absenceExiste(AbsenceDAO dao, int idEtudiant, int idMatiere, int numSeance) {
        try { return dao.Absenceexiste(idEtudiant, idMatiere, numSeance); }
        catch (Exception e) { return false; }
    }
    
    // ===== AFFICHAGE DES STATISTIQUES =====
    // Affiche des statistiques sur les données insérées dans la base    
    public static void afficherStatistiquesInitiales() {
        try {
            System.out.println("\n*** STATISTIQUES DES DONNÉES***");
            
            // Instancie les DAO nécessaires pour les statistiques
            ClasseDAO classeDAO = new ClasseDAO();
            EtudiantDAO etudiantDAO = new EtudiantDAO();
            EnseignantDAO enseignantDAO = new EnseignantDAO();
            ResponsableDAO responsableDAO = new ResponsableDAO();
            MatiereDAO matiereDAO = new MatiereDAO();
            AbsenceDAO absenceDAO = new AbsenceDAO();
            
            // Affiche les comptages pour chaque table
            System.out.println("Nombre de classes: " + classeDAO.afficheClasses().size());
            System.out.println("Nombre d'étudiants: " + etudiantDAO.afficheEtudiants().size());
            System.out.println("Nombre d'enseignants: " + enseignantDAO.afficheEnseignants().size());
            System.out.println("Nombre de responsables: " + responsableDAO.afficheResponsables().size());
            System.out.println("Nombre de matières: " + matiereDAO.afficheMatieres().size());
            System.out.println("Absences enregistrées: " + absenceDAO.afficheAbsences().size());
            
            // Affiche la répartition des étudiants par classe
            System.out.println("\nRépartition des étudiants par classe:");
            for (Classe c : classeDAO.afficheClasses()) {
                int nbEtudiants = etudiantDAO.nbreEtudiantsClasse(c.getIdClasse());
                if (nbEtudiants > 0) {
                    System.out.println("  " + c.getLibelle() + ": " + nbEtudiants + " étudiants");
                }
            }
        } catch (Exception e) {
            System.out.println("Erreur lors de l'affichage des statistiques: " + e.getMessage());
        }
    }
}