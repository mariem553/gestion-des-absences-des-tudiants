package projetJava.dao;

import projetJava.model.Classe;
import projetJava.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ClasseDAO {
	 // Méthode pour ajouter une nouvelle classe dans la base de données
    public boolean ajouterClasse(Classe c) {
        String sql = "INSERT INTO Classe (id_classe, libelle, niveau, filiere) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, c.getIdClasse());
            ps.setString(2, c.getLibelle());
            ps.setInt(3, c.getNiveau());
            ps.setString(4, c.getFiliere());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
 // Méthode pour récupérer toutes les classes de la base de données
    public List<Classe> afficheClasses() {
        List<Classe> classes = new ArrayList<>();
        String sql = "SELECT * FROM Classe ORDER BY niveau, libelle";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Classe c = new Classe(
                    rs.getInt("id_classe"),
                    rs.getString("libelle"),
                    rs.getInt("niveau"),
                    rs.getString("filiere")
                );
                classes.add(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return classes;
    }
 // Méthode pour récupérer une classe par son identifiant
    public Classe ClasseId(int id) {
        String sql = "SELECT * FROM Classe WHERE id_classe = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Classe(
                    rs.getInt("id_classe"),
                    rs.getString("libelle"),
                    rs.getInt("niveau"),
                    rs.getString("filiere")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
 // Méthode pour récupérer toutes les classes d'un niveau donné
    public List<Classe> ClasseNiveau(int niveau) {
        List<Classe> classes = new ArrayList<>();
        String sql = "SELECT * FROM Classe WHERE niveau = ? ORDER BY libelle";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, niveau);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Classe c = new Classe(
                    rs.getInt("id_classe"),
                    rs.getString("libelle"),
                    rs.getInt("niveau"),
                    rs.getString("filiere")
                );
                classes.add(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return classes;
    }
 // Méthode pour récupérer toutes les classes d'une filière donnée
    public List<Classe> ClasseFiliere(String filiere) {
        List<Classe> classes = new ArrayList<>();
        String sql = "SELECT * FROM Classe WHERE filiere = ? ORDER BY niveau, libelle";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, filiere);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Classe c = new Classe(
                    rs.getInt("id_classe"),
                    rs.getString("libelle"),
                    rs.getInt("niveau"),
                    rs.getString("filiere")
                );
                classes.add(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return classes;
    }
    
 // Méthode pour récupérer la liste de toutes les filières distinctes
    public List<String> afficheFilieres() {
        List<String> filieres = new ArrayList<>();
        String sql = "SELECT DISTINCT filiere FROM Classe ORDER BY filiere";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                filieres.add(rs.getString("filiere"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return filieres;
    }
}
