package projetJava.dao;

import projetJava.model.Correspondance;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import projetJava.util.DBConnection;

public class CorrespondanceDAO {
	// Méthode pour ajouter une nouvelle correspondance enseignant-matière-classe
    public boolean ajouterCorrespondance(Correspondance c) {
        String sql = "INSERT INTO Correspondance (id_enseignant, id_matiere, id_classe) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, c.getIdEnseignant());
            ps.setInt(2, c.getIdMatiere());
            ps.setInt(3, c.getIdClasse());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
 // Méthode pour récupérer toutes les matières enseignées par un enseignant
    public List<Correspondance> MatieresEnseignant(int idEnseignant) {
        List<Correspondance> correspondances = new ArrayList<>();
        String sql = "SELECT * FROM Correspondance WHERE id_enseignant = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEnseignant);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Correspondance c = new Correspondance(
                    rs.getInt("id_enseignant"),
                    rs.getInt("id_matiere"),
                    rs.getInt("id_classe")
                );
                correspondances.add(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return correspondances;
    }
    
    
 // Méthode pour vérifier si une correspondance existe déjà dans la base
    public boolean Correspondanceexiste(int idEnseignant, int idMatiere, int idClasse) {
        String sql = "SELECT COUNT(*) as count FROM Correspondance WHERE id_enseignant=? AND id_matiere=? AND id_classe=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEnseignant);
            ps.setInt(2, idMatiere);
            ps.setInt(3, idClasse);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("count") > 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
}
