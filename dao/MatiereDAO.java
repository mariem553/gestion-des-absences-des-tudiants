package projetJava.dao;

import projetJava.model.Matiere;        // Modèle Matiere
import projetJava.util.DBConnection;    // Gestion de la connexion à la base

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MatiereDAO {
    public boolean ajouterMatiere(Matiere m) {
        // Requête SQL d'insertion
        String sql = "INSERT INTO Matiere (id_matiere, libelle) VALUES (?, ?)";
        
        // Try-with-resources : fermeture automatique des ressources
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            // Liaison des paramètres SQL
            ps.setInt(1, m.getIdMatiere());
            ps.setString(2, m.getLibelle());
            
            // executeUpdate retourne le nombre de lignes insérées
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public Matiere MatiereId(int id) {
        String sql = "SELECT * FROM Matiere WHERE id_matiere = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            // Si une matière est trouvée
            if (rs.next()) {
                return new Matiere(
                    rs.getInt("id_matiere"),
                    rs.getString("libelle")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Matiere> afficheMatieres() {
        List<Matiere> matieres = new ArrayList<>();
        String sql = "SELECT * FROM Matiere ORDER BY libelle";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ResultSet rs = ps.executeQuery();
            
            // Parcours des résultats
            while (rs.next()) {
                Matiere m = new Matiere(
                    rs.getInt("id_matiere"),
                    rs.getString("libelle")
                );
                matieres.add(m);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return matieres;
    }
    
  
    /**
     * Récupérer les matières enseignées par un enseignant donné
     */
    public List<Matiere> MatieresEnseignant(int idEnseignant) {
        List<Matiere> matieres = new ArrayList<>();
        
        // DISTINCT évite les doublons si un enseignant enseigne la même matière à plusieurs classes
        String sql = "SELECT DISTINCT m.* FROM Matiere m " +
                    "JOIN Correspondance c ON m.id_matiere = c.id_matiere " +
                    "WHERE c.id_enseignant = ? ORDER BY m.libelle";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, idEnseignant);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Matiere m = new Matiere(
                    rs.getInt("id_matiere"),
                    rs.getString("libelle")
                );
                matieres.add(m);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return matieres;
    }
    
     //Récupérer les matières enseignées dans une classe donnée
    public List<Matiere> MatieresClasse(int idClasse) {
        List<Matiere> matieres = new ArrayList<>();
        
        String sql = "SELECT DISTINCT m.* FROM Matiere m " +
                    "JOIN Correspondance c ON m.id_matiere = c.id_matiere " +
                    "WHERE c.id_classe = ? ORDER BY m.libelle";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, idClasse);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Matiere m = new Matiere(
                    rs.getInt("id_matiere"),
                    rs.getString("libelle")
                );
                matieres.add(m);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return matieres;
    }
    /*
     // Vérifier si une matière existe déjà par son libellé
    public boolean Matiereexiste(String libelle) {
        String sql = "SELECT COUNT(*) as count FROM Matiere WHERE libelle = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, libelle);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("count") > 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }*/
}
