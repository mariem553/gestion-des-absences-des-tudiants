package projetJava.dao;

import projetJava.model.Responsable;
import projetJava.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ResponsableDAO {
    
      public boolean ajouterResponsable(Responsable r) {
        
        // Requête SQL d'insertion d'un responsable
        String sql = "INSERT INTO Responsable (id_responsable, nom, prenom, login, pwd) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            // Affectation des paramètres de la requête
            ps.setInt(1, r.getId());
            ps.setString(2, r.getNom());
            ps.setString(3, r.getPrenom());
            ps.setString(4, r.getLogin());
            ps.setString(5, r.getPwd());
            
            // Exécution de la requête (retourne le nombre de lignes affectées)
            return ps.executeUpdate() > 0;
            
        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }
    
     //Rechercher un responsable à partir de son identifiant
    public Responsable ResponsableId(int id) {
        
        // Requête SQL de sélection par identifiant
        String sql = "SELECT * FROM Responsable WHERE id_responsable = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            // Injection de l'identifiant dans la requête
            ps.setInt(1, id);
            
            // Exécution de la requête
            ResultSet rs = ps.executeQuery();
            
            // Si un responsable est trouvé, création de l'objet Responsable
            if (rs.next()) {
                return new Responsable(
                    rs.getInt("id_responsable"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("login"),
                    rs.getString("pwd")
                );
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        
        // Aucun responsable trouvé
        return null;
    }
    public List<Responsable> afficheResponsables() {
        
        // Liste qui va contenir les responsables
        List<Responsable> responsables = new ArrayList<>();
        
        // Requête SQL de sélection de tous les responsables
        String sql = "SELECT * FROM Responsable ORDER BY nom, prenom";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            // Exécution de la requête
            ResultSet rs = ps.executeQuery();
            
            // Parcours des résultats
            while (rs.next()) {
                
                // Création d'un objet Responsable à partir du résultat
                Responsable r = new Responsable(
                    rs.getInt("id_responsable"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("login"),
                    rs.getString("pwd")
                );
                
                // Ajout à la liste
                responsables.add(r);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Retour de la liste des responsables
        return responsables;
    }
    
}
