package projetJava.service;

// Import des classes nécessaires pour l'authentification
import projetJava.dao.UserDAO;          
import projetJava.model.User;          
import java.util.Scanner;      

public class AuthentificationOperation {
    // DAO pour gérer l'authentification dans la base de données
    private UserDAO utilisateurDAO;
    // Utilisateur actuellement connecté (null si personne n'est connecté)
    private User utilisateurConnecte;
    
    // Constructeur : initialise les objets nécessaires à l'authentification
    public AuthentificationOperation() {
        this.utilisateurDAO = new UserDAO();
        this.utilisateurConnecte = null;  // Aucun utilisateur connecté au départ
    }
    
    // Méthode principale pour se connecter à l'application
    public boolean seConnecter(Scanner scanner) {
        // Affiche un en-tête visuel pour la connexion
        System.out.println("\n" + "=".repeat(50));
        System.out.println("🔐 CONNEXION À L'APPLICATION");
        System.out.println("=".repeat(50));

        // Demande et récupère le login de l'utilisateur
        System.out.print("Login : ");
        String login = scanner.nextLine();

        // Demande et récupère le mot de passe de l'utilisateur
        System.out.print("Mot de passe : ");
        String pwd = scanner.nextLine();

        // Vérifie les identifiants dans la base de données via le DAO
        utilisateurConnecte = utilisateurDAO.login(login, pwd);

        // Traite le résultat de l'authentification
        if (utilisateurConnecte != null) {
            // Connexion réussie : affiche un message de bienvenue
            System.out.println("\n✅ Connexion réussie !");
            System.out.println("Bienvenue " + utilisateurConnecte.getPrenom() + " " +
                    utilisateurConnecte.getNom() + " (" +
                    utilisateurConnecte.getRole() + ")");
            return true;  // Retourne vrai pour indiquer la réussite
        } else {
            // Connexion échouée : identifiants incorrects
            System.out.println("\n❌ Identifiants incorrects !");
            return false;  // Retourne faux pour indiquer l'échec
        }
    }

    // Vérifie si un utilisateur est actuellement connecté
    public boolean estConnecte() {
        return utilisateurConnecte != null;  // Retourne vrai si utilisateurConnecte n'est pas null
    }
    
    // Retourne l'utilisateur actuellement connecté (ou null si personne)
    public User getUtilisateurConnecte() {
        return utilisateurConnecte;
    }
    
    // Retourne le rôle de l'utilisateur connecté (Étudiant, Enseignant ou Responsable)
    public String getRoleUtilisateur() {
        if (utilisateurConnecte != null) {
            return utilisateurConnecte.getRole();  // Récupère le rôle via la méthode abstraite
        }
        return null;  // Aucun rôle si personne n'est connecté
    }
    
    // Déconnecte l'utilisateur actuel et affiche un message d'au revoir
    public void seDeconnecter() {
        if (utilisateurConnecte != null) {
            System.out.println("\n👋 Au revoir " + utilisateurConnecte.getPrenom() + " !");
        }
        utilisateurConnecte = null;  // Réinitialise l'utilisateur connecté
    }
}