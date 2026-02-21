package projetJava.dao;

import projetJava.model.Absence;
import projetJava.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AbsenceDAO {
    // Méthode pour ajouter une nouvelle absence dans la base de données
    public boolean ajouterAbsence(Absence a) {
        // Requête SQL pour insérer une nouvelle absence
        String sql = "INSERT INTO Absence (id_etudiant, id_enseignant, id_matiere, numseance, date_absence, justification) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            // Définition des paramètres de la requête avec les valeurs de l'objet Absence
            ps.setInt(1, a.getIdEtudiant());
            ps.setInt(2, a.getIdEnseignant());
            ps.setInt(3, a.getIdMatiere());
            ps.setInt(4, a.getNumSeance());
            ps.setDate(5, new java.sql.Date(a.getDateAbsence().getTime()));
            ps.setString(6, a.getJustification());
            // Exécution de la requête et retour vrai si au moins une ligne est affectée
            return ps.executeUpdate() > 0; // executeUpdate() retourne le nombre de lignes affectées
        } catch (Exception e) {
            // Gestion des exceptions : affichage de la trace et retour faux
            e.printStackTrace();
            return false;
        }
    }
    
    // Méthode pour récupérer toutes les absences non justifiées
    public List<Absence> absencesNonJustifiees() {
        // Liste pour stocker les absences non justifiées
        List<Absence> absences = new ArrayList<>();
        // Requête SQL pour sélectionner les absences non justifiées, triées par date décroissante
        String sql = "SELECT * FROM Absence WHERE justification = 'NON' ORDER BY date_absence DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            // Exécution de la requête et récupération du résultat
            ResultSet rs = ps.executeQuery();
            
            // Parcours du résultat et création d'objets Absence
            while (rs.next()) {
                Absence a = new Absence(
                    rs.getInt("id_etudiant"),
                    rs.getInt("id_enseignant"),
                    rs.getInt("id_matiere"),
                    rs.getInt("numseance"),
                    rs.getDate("date_absence"),
                    rs.getString("justification")
                );
                // Ajout de l'absence à la liste
                absences.add(a);
            }
        } catch (Exception e) {
            // Gestion des exceptions : affichage de la trace
            e.printStackTrace();
        }
        // Retour de la liste des absences non justifiées
        return absences;
    }
    
    // Méthode pour afficher toutes les absences
    public List<Absence> afficheAbsences() {
        // Liste pour stocker toutes les absences
        List<Absence> absences = new ArrayList<>();
        // Requête SQL pour sélectionner toutes les absences, triées par date décroissante
        String sql = "SELECT * FROM Absence ORDER BY date_absence DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            // Exécution de la requête et récupération du résultat
            ResultSet rs = ps.executeQuery();
            
            // Parcours du résultat et création d'objets Absence
            while (rs.next()) {
                Absence a = new Absence(
                    rs.getInt("id_etudiant"),
                    rs.getInt("id_enseignant"),
                    rs.getInt("id_matiere"),
                    rs.getInt("numseance"),
                    rs.getDate("date_absence"),
                    rs.getString("justification")
                );
                // Ajout de l'absence à la liste
                absences.add(a);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return absences;
    }
    
    // Méthode pour compter le nombre d'absences d'un étudiant spécifique
    public int nbreAbsencesEtudiant(int idEtudiant) {
        // Requête SQL pour compter les absences d'un étudiant donné
        String sql = "SELECT COUNT(*) as tot FROM Absence WHERE id_etudiant = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            // Définition du paramètre avec l'ID de l'étudiant
            ps.setInt(1, idEtudiant);
            // Exécution de la requête et récupération du résultat
            ResultSet rs = ps.executeQuery();
            // Si un résultat est trouvé, retour du nombre d'absences
            if (rs.next()) {
                return rs.getInt("tot");
            }
        } catch (Exception e) {
            return 0;
        }
        return 0;
    }
    
    // Méthode pour compter le nombre d'absences pour une classe donnée
    public int nbreAbsencesClasse(int idClasse) {
        // Requête SQL pour compter les absences d'une classe via une jointure avec la table Etudiant
        String sql = "SELECT COUNT(*) as tot FROM Absence a " +
                    "JOIN Etudiant e ON a.id_etudiant = e.id_etudiant " +
                    "WHERE e.id_classe = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            // Définition du paramètre avec l'ID de la classe
            ps.setInt(1, idClasse);
            // Exécution de la requête et récupération du résultat
            ResultSet rs = ps.executeQuery();
            // Si un résultat est trouvé, retour du nombre d'absences
            if (rs.next()) {
                return rs.getInt("tot");
            }
        }catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
    
    // Méthode pour compter le nombre d'absences pour une filière donnée
    public int nbreAbsencesParFiliere(String filiere) {
        // Requête SQL pour compter les absences d'une filière via des jointures avec les tables Etudiant et Classe
        String sql = "SELECT COUNT(*) as tot FROM Absence a " +
                    "JOIN Etudiant e ON a.id_etudiant = e.id_etudiant " +
                    "JOIN Classe c ON e.id_classe = c.id_classe " +
                    "WHERE c.filiere = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            // Définition du paramètre avec le nom de la filière
            ps.setString(1, filiere);
            // Exécution de la requête et récupération du résultat
            ResultSet rs = ps.executeQuery();
            // Si un résultat est trouvé, retour du nombre d'absences
            if (rs.next()) {
                return rs.getInt("tot");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
    
    // Méthode pour compter le nombre d'absences pour un niveau donné
    public int nbreAbsencesNiveau(int niveau) {
        // Requête SQL pour compter les absences d'un niveau via des jointures avec les tables Etudiant et Classe
        String sql = "SELECT COUNT(*) as tot FROM Absence a " +
                    "JOIN Etudiant e ON a.id_etudiant = e.id_etudiant " +
                    "JOIN Classe c ON e.id_classe = c.id_classe " +
                    "WHERE c.niveau = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            // Définition du paramètre avec le niveau
            ps.setInt(1, niveau);
            // Exécution de la requête et récupération du résultat
            ResultSet rs = ps.executeQuery();
            // Si un résultat est trouvé, retour du nombre d'absences
            if (rs.next()) {
                return rs.getInt("tot");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
    
    // Méthode pour récupérer toutes les absences d'un étudiant spécifique
    public List<Absence> absencesetudiant(int idEtudiant) {
        // Liste pour stocker les absences de l'étudiant
        List<Absence> absences = new ArrayList<>();
        // Requête SQL pour sélectionner les absences d'un étudiant, triées par date décroissante
        String sql = "SELECT * FROM Absence WHERE id_etudiant = ? ORDER BY date_absence DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            // Définition du paramètre avec l'ID de l'étudiant
            ps.setInt(1, idEtudiant);
            // Exécution de la requête et récupération du résultat
            ResultSet rs = ps.executeQuery();
            
            // Parcours du résultat et création d'objets Absence
            while (rs.next()) {
                Absence a = new Absence(
                    rs.getInt("id_etudiant"),
                    rs.getInt("id_enseignant"),
                    rs.getInt("id_matiere"),
                    rs.getInt("numseance"),
                    rs.getDate("date_absence"),
                    rs.getString("justification")
                );
                absences.add(a);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return absences;
    }
    
    // Méthode pour supprimer les absences justifiées d'un étudiant
    public boolean supprimerAbsence(int idEtudiant) {
        // Requête SQL pour supprimer les absences justifiées d'un étudiant
        String sql = "DELETE FROM Absence WHERE id_etudiant=? AND justification='OUI'";
        int rowsDeleted = 0;    
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            // Définition du paramètre avec l'ID de l'étudiant
            ps.setInt(1, idEtudiant);
            // Exécution de la requête et récupération du nombre de lignes supprimées
            rowsDeleted = ps.executeUpdate();
            // Si des lignes ont été supprimées, affichage d'un message et retour vrai
            if (rowsDeleted > 0) {
                System.out.println(rowsDeleted + " absence(s) justifiée(s) supprimée(s).");
                return true;
            } 
            else {
                // Si aucune ligne n'a été supprimée, affichage d'un message et retour faux
                System.out.println("Aucune absence supprimée.");
                return false;}
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Méthode pour vérifier si une absence existe déjà pour un étudiant, matière et séance donnés
    public boolean Absenceexiste(int idEtudiant, int idMatiere, int numSeance) {
        // Requête SQL pour compter les absences correspondant aux critères
        String sql = "SELECT COUNT(*) as count FROM Absence WHERE id_etudiant=? AND id_matiere=? AND numseance=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            // Définition des paramètres avec l'ID de l'étudiant, l'ID de la matière et le numéro de séance
            ps.setInt(1, idEtudiant);
            ps.setInt(2, idMatiere);
            ps.setInt(3, numSeance);
            // Exécution de la requête et récupération du résultat
            ResultSet rs = ps.executeQuery();
            // Si un résultat est trouvé, retour vrai si le compteur est > 0
            if (rs.next()) {
                return rs.getInt("count") > 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    // Méthode pour afficher toutes les absences avec des informations détaillées
    public void afficherAbsences() {
        // Requête SQL complexe avec jointures pour obtenir des informations détaillées sur les absences
        String sql = "SELECT a.*, e.nom as nom_etudiant, e.prenom as prenom_etudiant, " +
                    "ens.nom as nom_enseignant, m.libelle as matiere " +
                    "FROM Absence a " +
                    "LEFT JOIN Etudiant e ON a.id_etudiant = e.id_etudiant " +
                    "LEFT JOIN Enseignant ens ON a.id_enseignant = ens.id_enseignant " +
                    "LEFT JOIN Matiere m ON a.id_matiere = m.id_matiere " +
                    "ORDER BY a.date_absence DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            // Exécution de la requête et récupération du résultat
            ResultSet rs = ps.executeQuery();
            // Affichage de l'en-tête du tableau
            System.out.println("\n*** LISTE DES ABSENCES ***");
            System.out.println("ID Étudiant - Nom Étudiant - Matière - Séance - Date - Justification");
            System.out.println("**********************************************************************");
            
            // Parcours du résultat et affichage formaté de chaque absence
            while (rs.next()) {
                // Construction du nom de l'étudiant (prénom + nom) ou "Inconnu" si les données sont nulles
                String nomEtudiant = "Inconnu";
                if (rs.getString("prenom_etudiant") != null && rs.getString("nom_etudiant") != null) {
                    nomEtudiant = rs.getString("prenom_etudiant") + " " + rs.getString("nom_etudiant");
                }
                
                // Récupération du nom de la matière ou utilisation d'un libellé par défaut
                String matiere = (rs.getString("matiere") != null) ? 
                    rs.getString("matiere") : "Matière " + rs.getInt("id_matiere");
                
                // Affichage formaté de l'absence
                System.out.printf("%-11d - %-12s - %-15s - %-7d - %-10s - %s\n",
                    rs.getInt("id_etudiant"),
                    nomEtudiant,
                    matiere,
                    rs.getInt("numseance"),
                    rs.getDate("date_absence"),
                    rs.getString("justification")
                );
            }
            
            // Affichage du total des absences en appelant la méthode privée nbreAbsences()
            System.out.println("\n Total d'absence(s): "  + nbreAbsences() );
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    // Méthode privée pour compter le nombre total d'absences dans la base de données
    private int nbreAbsences() {
        // Requête SQL pour compter toutes les absences
        String sql = "SELECT COUNT(*) as total FROM Absence";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            // Exécution de la requête et récupération du résultat
            ResultSet rs = ps.executeQuery();
            // Si un résultat est trouvé, retour du nombre total d'absences
            if (rs.next()) {
                return rs.getInt("total");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
}