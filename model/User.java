package projetJava.model;

// Classe abstraite représentant un utilisateur du système
public abstract class User {
    protected int id;
    protected String nom;
    protected String prenom;
    protected String login;
    protected String pwd; 
    
    // Constructeur par défaut 
    public User() {}
    
    // Constructeur paramétré
    public User(int id, String nom, String prenom, String login, String pwd) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.login = login;
        this.pwd = pwd;
    }
    
    // Getters et Setters
    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getLogin() { return login; }
    public String getPwd() { return pwd; }
    
    public void setId(int id) { this.id = id; }
    public void setNom(String nom) { this.nom = nom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public void setLogin(String login) { this.login = login; }
    public void setPwd(String pwd) { this.pwd = pwd; }
    
    // Méthode abstraite pour connaître le type d'utilisateur
    public abstract String getRole();
    
    //Les Methodes
    // Représentation textuelle de l'utilisateur
    @Override
    public String toString() {
        return String.format("%s %s (%s)", prenom, nom, getRole());
    }
    
    // Format pour l'affichage dans les listes
    public String formatPourAffichage() {
        return String.format("%s %s [%s]", prenom, nom, getRole());
    }
    
    // Vérifier si le mot de passe correspond
    public boolean motDePasseCorrect(String motDePasse) {
        if (pwd == null || motDePasse == null) return false;
        return pwd.equals(motDePasse);
    }
    
   
}