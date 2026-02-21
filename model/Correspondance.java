package projetJava.model;

// Classe Modèle représentant une correspondance entre enseignant, matière et classe
public class Correspondance {
    private int idEnseignant;
    private int idMatiere;
    private int idClasse;

    // Constructeur paramétré
    public Correspondance(int idEnseignant, int idMatiere, int idClasse) {
        this.idEnseignant = idEnseignant;
        this.idMatiere = idMatiere;
        this.idClasse = idClasse;
    }

    // Getters et Setters
    public int getIdEnseignant() { return idEnseignant; }
    public int getIdMatiere() { return idMatiere; }
    public int getIdClasse() { return idClasse; }
    
    public void setIdEnseignant(int idEnseignant) { this.idEnseignant = idEnseignant; }
    public void setIdMatiere(int idMatiere) { this.idMatiere = idMatiere; }
    public void setIdClasse(int idClasse) { this.idClasse = idClasse; }
    
    //Les Methodes
    // Représentation textuelle
    @Override
    public String toString() {
        return "Correspondance[Enseignant:" + idEnseignant + 
               ", Matière:" + idMatiere + 
               ", Classe:" + idClasse + "]";
    }
    
    // Vérifier si deux correspondances sont identiques
    public boolean equals(Correspondance autre) {
        if (autre == null) return false;
        return this.idEnseignant == autre.idEnseignant &&
               this.idMatiere == autre.idMatiere &&
               this.idClasse == autre.idClasse;
    }
    
    // Valider les données
    public boolean estValide() {
        return idEnseignant > 0 &&  // ID enseignant strictement positif valide
               idMatiere > 0 &&     // ID matière strictement positif valide
               idClasse > 0;        // ID classe strictement positif valide
    }
    
    // Formater pour l'affichage
    public String formatPourAffichage() {
        return "Enseignant " + idEnseignant + 
               " → Matière " + idMatiere + 
               " → Classe " + idClasse;
    }
    
    // Vérifier si l'ID concerne un enseignant
    public boolean concerneEnseignant(int idEnseignant) {
        return this.idEnseignant == idEnseignant;
    }
    
    // Vérifier si l'ID concerne une matière
    public boolean concerneMatiere(int idMatiere) {
        return this.idMatiere == idMatiere;
    }
    
    // Vérifier si l'ID concerne une classe
    public boolean concerneClasse(int idClasse) {
        return this.idClasse == idClasse;
    }
    
    // Créer une clé unique (pour éviter les doublons)
    public String getCleUnique() {
        return idEnseignant + "-" + idMatiere + "-" + idClasse;
    }
    

}