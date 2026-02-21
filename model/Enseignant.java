package projetJava.model;

// Classe Modèle représentant un enseignant (hérite de User)
public class Enseignant extends User {

    // Constructeur par défaut (nécessaire pour certaines librairies)
    public Enseignant() {
        super();
    }

    // Constructeur paramétré
    public Enseignant(int id, String nom, String prenom, String login, String pwd) {
        super(id, nom, prenom, login, pwd);
    }

    // Retourne le rôle de l'utilisateur (pour l'authentification/autorisation)
    @Override
    public String getRole() {
        return "Enseignant";
    }
    
    // Methodes specifiques aux enseignants
    
    // Méthode pour savoir si l'enseignant peut prendre les présences
    public boolean peutPrendrePresences() {
        return true; // Par défaut, les enseignants peuvent prendre les présences
    }
    
    // Méthode pour savoir si l'enseignant peut consulter les absences
    public boolean peutConsulterAbsences() {
        return true; // Par défaut, les enseignants peuvent consulter les absences
    }
    
    // Représentation textuelle spécifique aux enseignants
    @Override
    public String toString() {
        return String.format("Enseignant[ID:%d, Nom:%s, Prénom:%s, Login:%s]", 
            getId(), getNom(), getPrenom(), getLogin());
    }
    
    // Format pour l'affichage dans les listes
    public String formatPourAffichage() {
        return String.format("Prof. %s %s", getPrenom(), getNom());
    }
    
    
}