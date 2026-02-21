package projetJava.model;

// Classe Modèle représentant un responsable administratif (hérite de User)
public class Responsable extends User {

    // Constructeur par défaut
    public Responsable() {
        super();
    }

    // Constructeur paramétré
    public Responsable(int id, String nom, String prenom, String login, String pwd) {
        super(id, nom, prenom, login, pwd);
    }

    // Retourne le rôle de l'utilisateur
    @Override
    public String getRole() {
        return "Responsable";
    }
    
    // Les Methodes
    
    // Vérifier les permissions du responsable
    public boolean peutGererAbsences() {
        return true; // Les responsables peuvent gérer toutes les absences
    }
    
    public boolean peutAnnulerAbsences() {
        return true; // Les responsables peuvent annuler des absences
    }
    
    public boolean peutGenererRapports() {
        return true; // Les responsables peuvent générer des rapports/statistiques
    }
    
    public boolean peutEnvoyerAlertes() {
        return true; // Les responsables peuvent envoyer des alertes par email
    }
    
    public boolean peutImprimerListes() {
        return true; // Les responsables peuvent imprimer des listes
    }
    
    // Représentation textuelle spécifique
    @Override
    public String toString() {
        return String.format("Responsable[ID:%d, Nom:%s, Prénom:%s, Login:%s]", 
            getId(), getNom(), getPrenom(), getLogin());
    }
    
    // Format pour l'affichage dans les listes
    public String formatPourAffichage() {
        return String.format("Resp. %s %s", getPrenom(), getNom());
    }
    
    // Valider les données du responsable
    public boolean estValide() {
        return getId() > 0 &&                     // ID strictement positif
               getNom() != null && !getNom().trim().isEmpty() &&    // Nom non vide
               getPrenom() != null && !getPrenom().trim().isEmpty() && // Prénom non vide
               getLogin() != null && !getLogin().trim().isEmpty() &&   // Login non vide
               getPwd() != null && !getPwd().trim().isEmpty();       // Mot de passe non vide
    }
    
}