package projetJava.model;

// Classe Modèle représentant une matière enseignée
public class Matiere {
    private int idMatiere;
    private String libelle;

    // Constructeur paramétré
    public Matiere(int idMatiere, String libelle) {
        this.idMatiere = idMatiere;
        this.libelle = libelle;
    }

    // Getters et Setter
    public int getIdMatiere() { return idMatiere; }
    public String getLibelle() { return libelle; }

    public void setLibelle(String libelle) { this.libelle = libelle; }
    
    // Les Methodes
    
    // Représentation textuelle de la matière
    @Override
    public String toString() {
        return String.format("Matière[ID:%d, Libellé:%s]", idMatiere, libelle);
    }
    
    // Vérifier si deux matières sont identiques
    public boolean equals(Matiere autre) {
        if (autre == null) return false;
        return this.idMatiere == autre.idMatiere;
    }
    
    // Valider les données de la matière
    public boolean estValide() {
        return idMatiere > 0 &&                    // ID strictement positif
               libelle != null && !libelle.trim().isEmpty(); // Libellé non vide
    }
    
    // Formater pour l'affichage dans les listes
    public String formatPourAffichage() {
        return libelle + " (ID: " + idMatiere + ")";
    }
    
    // Vérifier si le libellé contient un mot-clé (pour la recherche)
    public boolean contientMotCle(String motCle) {
        if (motCle == null || motCle.trim().isEmpty()) return false;
        if (libelle == null) return false;
        return libelle.toLowerCase().contains(motCle.toLowerCase());//vérifier si une chaîne contient un mot-clé, sans tenir compte des majuscules/minuscules.
    }
    
}
