package projetJava.dao;
import projetJava.model.User;

// Import des différents types d'utilisateurs
import projetJava.model.Etudiant;
import projetJava.model.Enseignant;
import projetJava.model.Responsable;

// Import de la classe utilitaire pour la connexion à la base de données
import projetJava.util.DBConnection;

// Import des classes JDBC
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {
    public User login(String login, String pwd) {
        
        // Tentative de connexion en tant qu'Étudiant
        User utilisateur = loginEtudiant(login, pwd);
        if (utilisateur != null) return utilisateur;
        
        // Tentative de connexion en tant qu'Enseignant
        utilisateur = loginEnseignant(login, pwd);
        if (utilisateur != null) return utilisateur;
        
        // Tentative de connexion en tant que Responsable
        utilisateur = loginResponsable(login, pwd);
        if (utilisateur != null) return utilisateur;
        
        // Aucun utilisateur trouvé avec ces identifiants
        return null;
    }
    
     //Vérifie les identifiants dans la table Etudiant
    private Etudiant loginEtudiant(String login, String pwd) {
        
        // Requête SQL pour vérifier l'étudiant
        String sql = "SELECT * FROM Etudiant WHERE login=? AND pwd=?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            // Remplacement des paramètres dans la requête
            ps.setString(1, login);
            ps.setString(2, pwd);
            
            // Exécution de la requête
            ResultSet rs = ps.executeQuery();
            
            // Si un résultat est trouvé, création de l'objet Etudiant
            if (rs.next()) {
                return new Etudiant(
                    rs.getInt("id_etudiant"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("login"),
                    rs.getString("pwd"),
                    rs.getInt("id_classe")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Aucun étudiant correspondant
        return null;
    }
    
    
    // Vérifie les identifiants dans la table Enseignant
     
    private Enseignant loginEnseignant(String login, String pwd) {
        
        // Requête SQL pour vérifier l'enseignant
        String sql = "SELECT * FROM Enseignant WHERE login=? AND pwd=?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            // Paramétrage de la requête
            ps.setString(1, login);
            ps.setString(2, pwd);
            
            // Exécution
            ResultSet rs = ps.executeQuery();
            
            // Création de l'objet Enseignant si trouvé
            if (rs.next()) {
                return new Enseignant(
                    rs.getInt("id_enseignant"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("login"),
                    rs.getString("pwd")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Aucun enseignant correspondant
        return null;
    }
    
     // Vérifie les identifiants dans la table Responsable
    private Responsable loginResponsable(String login, String pwd) {
        
        // Requête SQL pour vérifier le responsable
        String sql = "SELECT * FROM Responsable WHERE login=? AND pwd=?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            // Injection des paramètres
            ps.setString(1, login);
            ps.setString(2, pwd);
            
            // Exécution de la requête
            ResultSet rs = ps.executeQuery();
            
            // Création de l'objet Responsable si trouvé
            if (rs.next()) {
                return new Responsable(
                    rs.getInt("id_responsable"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("login"),
                    rs.getString("pwd")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Aucun responsable correspondant
        return null;
    }
}
