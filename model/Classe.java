package projetJava.model;

// Classe Modèle représentant une classe d'étudiants
public class Classe {
    private int idClasse;
    private String libelle;
    private int niveau;   
    private String filiere;

    // Constructeur paramétré
    public Classe(int idClasse, String libelle, int niveau, String filiere) {
        this.idClasse = idClasse;
        this.libelle = libelle;
        this.niveau = niveau;
        this.filiere = filiere;
    }

    // Getters
    public int getIdClasse() { return idClasse; }
    public String getLibelle() { return libelle; }
    public int getNiveau() { return niveau; }
    public String getFiliere() { return filiere; }

    // Setters
    public void setLibelle(String libelle) { this.libelle = libelle; }
    public void setNiveau(int niveau) { this.niveau = niveau; }
    public void setFiliere(String filiere) { this.filiere = filiere; }
    
    //Les Methodes
    
    // Obtenir le libellé complet 
    public String getLibelleComplet() {
        return libelle + " - " + filiere + " (Niveau " + niveau + ")";
    }
    
    // Représentation textuelle de la classe
    @Override
    public String toString() {
        return String.format("Classe[ID:%d, Libellé:%s, Niveau:%d, Filière:%s]", 
            idClasse, libelle, niveau, filiere);
    }
    
    // Vérifier si deux classes sont identiques
    public boolean equals(Classe autre) {
        if (autre == null) return false;
        return this.idClasse == autre.idClasse;
    }
    
    // Valider les données de la classe
    public boolean estValide() {
        return idClasse > 0 &&                // ID strictement positif
               libelle != null && !libelle.trim().isEmpty() &&  // Libellé non vide
               niveau > 0 &&                  // Niveau strictement positif
               filiere != null && !filiere.trim().isEmpty();   // Filière non vide
    }
    
    // Obtenir l'année d'étude 
    public String getAnneeEtude() {
        switch (niveau) {
            case 1: return "1ère année";
            case 2: return "2ème année";
            case 3: return "3ème année";
            default: return "Niveau " + niveau;
        }
    }
    
    // Formater pour l'affichage dans les listes
    public String formatPourAffichage() {
        return String.format("%s | %s | Niveau %d", libelle, filiere, niveau);
    }
    
   
    
    
}