package projetJava.model;

// Classe Modèle représentant un étudiant (hérite de User)
public class Etudiant extends User {
    private int idClasse; // clé étrangère vers Classe
    
    // Constructeur par défaut
    public Etudiant() {
        super();
    }
    
    // Constructeur paramétré
    public Etudiant(int id, String nom, String prenom, String login, String pwd, int idClasse) {
        super(id, nom, prenom, login, pwd);
        this.idClasse = idClasse;
    }
    
    // Getter et Setter
    public int getIdClasse() {
        return idClasse;
    }
    
    public void setIdClasse(int idClasse) {
        this.idClasse = idClasse;
    }
    
    // Les Methodes
    
    @Override
    public String getRole() {
        return "Etudiant";
    }
    
    // Vérifier si l'étudiant peut consulter ses absences
    public boolean peutConsulterSesAbsences() {
        return true; // Les étudiants peuvent voir leurs propres absences
    }
    
    // Vérifier si l'étudiant peut justifier une absence
    public boolean peutJustifierAbsence() {
        return true; // Les étudiants peuvent justifier leurs absences
    }
    
    // Représentation textuelle spécifique
    @Override
    public String toString() {
        return String.format("Étudiant[ID:%d, Nom:%s, Prénom:%s, Classe:%d, Login:%s]", 
            getId(), getNom(), getPrenom(), idClasse, getLogin());
    }
    
    // Format pour l'affichage dans les listes
    public String formatPourAffichage() {
        return String.format("%s %s (Classe: %d)", getPrenom(), getNom(), idClasse);
    }
    
    // Valider les données de l'étudiant
    public boolean estValide() {
        return getId() > 0 &&                     // ID strictement positif
               getNom() != null && !getNom().trim().isEmpty() &&    // Nom non vide
               getPrenom() != null && !getPrenom().trim().isEmpty() && // Prénom non vide
               getLogin() != null && !getLogin().trim().isEmpty() &&   // Login non vide
               getPwd() != null && !getPwd().trim().isEmpty() &&       // Mot de passe non vide
               idClasse > 0;                       // ID de classe strictement positif
    }
    
}
