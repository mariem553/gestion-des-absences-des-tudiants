package projetJava.dao;

import projetJava.model.Etudiant;
import projetJava.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class EtudiantDAO {
    
    // Méthode pour ajouter un nouvel étudiant dans la base de données
    public boolean ajouterEtudiant(Etudiant e) {
        String sql = "INSERT INTO Etudiant (id_etudiant, nom, prenom, login, pwd, id_classe) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, e.getId());
            ps.setString(2, e.getNom());
            ps.setString(3, e.getPrenom());
            ps.setString(4, e.getLogin());
            ps.setString(5, e.getPwd());
            ps.setInt(6, e.getIdClasse());
            return ps.executeUpdate() > 0;
        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }
    
    // Méthode pour récupérer un étudiant par son identifiant
    public Etudiant EtudiantId(int id) {
        String sql = "SELECT * FROM Etudiant WHERE id_etudiant = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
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
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }
    
    // Méthode pour récupérer un étudiant par son login
    public Etudiant EtudiantLogin(String login) {
        String sql = "SELECT * FROM Etudiant WHERE login = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, login);
            ResultSet rs = ps.executeQuery();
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
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }
    
    // Méthode pour récupérer tous les étudiants d'une classe donnée
    public List<Etudiant> EtudiantClasse(int idClasse) {
        List<Etudiant> etudiants = new ArrayList<>();
        String sql = "SELECT * FROM Etudiant WHERE id_classe = ? ORDER BY nom, prenom";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idClasse);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Etudiant e = new Etudiant(
                    rs.getInt("id_etudiant"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("login"),
                    rs.getString("pwd"),
                    rs.getInt("id_classe")
                );
                etudiants.add(e);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return etudiants;
    }
    
    // Méthode pour récupérer tous les étudiants de la base de données
    public List<Etudiant> afficheEtudiants() {
        List<Etudiant> etudiants = new ArrayList<>();
        String sql = "SELECT * FROM Etudiant ORDER BY id_classe, nom, prenom";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Etudiant e = new Etudiant(
                    rs.getInt("id_etudiant"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("login"),
                    rs.getString("pwd"),
                    rs.getInt("id_classe")
                );
                etudiants.add(e);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return etudiants;
    }
    /*
    // Méthode pour mettre à jour les informations d'un étudiant
    public boolean changerEtudiant(Etudiant e) {
        String sql = "UPDATE Etudiant SET nom=?, prenom=?, login=?, pwd=?, id_classe=? WHERE id_etudiant=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, e.getNom());
            ps.setString(2, e.getPrenom());
            ps.setString(3, e.getLogin());
            ps.setString(4, e.getPwd());
            ps.setInt(5, e.getIdClasse());
            ps.setInt(6, e.getId());
            return ps.executeUpdate() > 0;
        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }*/
    /*
    // Méthode pour afficher tous les étudiants avec le nom de leur classe
    public void afficherEtudiants() {
        String sql = "SELECT e.*, c.libelle as nom_classe FROM Etudiant e " +
                    "JOIN Classe c ON e.id_classe = c.id_classe " +
                    "ORDER BY c.libelle, e.nom, e.prenom";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            System.out.println("\n***LISTE DES ÉTUDIANTS ***");
            System.out.println("ID - Nom - Prénom - Login - Classe");
            System.out.println("***********************************");
            
            while (rs.next()) {
                System.out.printf("%-3d - %-15s - %-15s -%-10s - %s\n",
                    rs.getInt("id_etudiant"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("login"),
                    rs.getString("nom_classe")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }*/
    /*
    // Méthode pour afficher les étudiants d'une classe spécifique
    public void afficherEtudiantsClasse(int idClasse) {
        List<Etudiant> etudiants = EtudiantClasse(idClasse);
        System.out.println("\n ÉTUDIANTS DE LA CLASSE " + idClasse );
        for (Etudiant e : etudiants) {
            System.out.println("ID: " + e.getId() + 
                             ", Nom: " + e.getNom() + 
                             ", Prénom: " + e.getPrenom() + 
                             ", Login: " + e.getLogin());
        }
    }
    */
    /*
    // Méthode pour supprimer un étudiant de la base de données
    public boolean supprimerEtudiant(int idEtudiant) {
        String sql = "DELETE FROM Etudiant WHERE id_etudiant=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEtudiant);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    */
    
    // Méthode pour compter le nombre d'étudiants dans une classe
    public int nbreEtudiantsClasse(int idClasse) {
        String sql = "SELECT COUNT(*) as tot FROM Etudiant WHERE id_classe = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idClasse);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("tot");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
    /*
    // Méthode pour vérifier si un login existe déjà dans la base de données
    public boolean Loginexiste(String login) {
        String sql = "SELECT COUNT(*) as count FROM Etudiant WHERE login = ?";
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
    }*/
}