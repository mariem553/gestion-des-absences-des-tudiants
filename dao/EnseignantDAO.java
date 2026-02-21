package projetJava.dao;

import projetJava.model.Enseignant;
import projetJava.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class EnseignantDAO {
	// Méthode pour ajouter un nouvel enseignant dans la base de données
    public boolean ajouterEnseignant(Enseignant e) {
        String sql = "INSERT INTO Enseignant (id_enseignant, nom, prenom, login, pwd) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, e.getId());
            ps.setString(2, e.getNom());
            ps.setString(3, e.getPrenom());
            ps.setString(4, e.getLogin());
            ps.setString(5, e.getPwd());
            return ps.executeUpdate() > 0;
        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }
 // Méthode pour récupérer un enseignant par son identifiant
    public Enseignant EnseignantId(int id) {
        String sql = "SELECT * FROM Enseignant WHERE id_enseignant = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Enseignant(
                    rs.getInt("id_enseignant"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("login"),
                    rs.getString("pwd")
                );
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }
 // Méthode pour récupérer un enseignant par son login
    public Enseignant EnseignantLogin(String login) {
        String sql = "SELECT * FROM Enseignant WHERE login = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, login);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Enseignant(
                    rs.getInt("id_enseignant"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("login"),
                    rs.getString("pwd")
                );
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }
 // Méthode pour récupérer tous les enseignants de la base de données
    public List<Enseignant> afficheEnseignants() {
        List<Enseignant> enseignants = new ArrayList<>();
        String sql = "SELECT * FROM Enseignant ORDER BY nom, prenom";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Enseignant e = new Enseignant(
                    rs.getInt("id_enseignant"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("login"),
                    rs.getString("pwd")
                );
                enseignants.add(e);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return enseignants;
    }
    
    
 // Méthode pour vérifier si un login existe déjà dans la table Enseignant
    public boolean Loginexiste(String login) {
        String sql = "SELECT COUNT(*) as count FROM Enseignant WHERE login = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, login);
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