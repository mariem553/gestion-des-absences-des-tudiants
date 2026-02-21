package projetJava.model;

import java.util.Date;

// Classe Modèle représentant une absence d'un étudiant
public class Absence {
    private int idEtudiant;
    private int idEnseignant;
    private int idMatiere;
    private int numSeance;
    private Date dateAbsence;
    private String justification; // "OUI" ou "NON" ou "NULL"

    //constructeur paramétré
    public Absence(int idEtudiant, int idEnseignant, int idMatiere, int numSeance, Date dateAbsence, String justification) {
        this.idEtudiant = idEtudiant;
        this.idEnseignant = idEnseignant;
        this.idMatiere = idMatiere;
        this.numSeance = numSeance;
        this.dateAbsence = dateAbsence;
        this.justification = justification;
    }

    // Getters et Setters 
    public int getIdEtudiant() { return idEtudiant; }
    public int getIdEnseignant() { return idEnseignant; }
    public int getIdMatiere() { return idMatiere; }
    public int getNumSeance() { return numSeance; }
    public Date getDateAbsence() { return dateAbsence; }
    public String getJustification() { return justification; }

    public void setJustification(String justification) { this.justification = justification; }
    
    // Les Méthodes 
    // Vérifier si l'absence est justifiée
    public boolean estJustifiee() {
        return "OUI".equalsIgnoreCase(justification); // equalsIgnoreCase compare deux chaînes de caractères sans tenir compte des majuscules/minuscules
    }
    
    // Vérifier si l'absence est non justifiée
    public boolean estNonJustifiee() {
        return "NON".equalsIgnoreCase(justification) || justification == null;
    }
    
    // Formater la date pour l'affichage
    public String getDateFormatee() {
        if (dateAbsence == null) return "Date inconnue";
        return String.format("%td/%tm/%tY", dateAbsence, dateAbsence, dateAbsence); //formater la date en une chaîne de caractères sous forme JJ/MM/AAAA Et comme String.format fonctionne avec des arguments, ici on passe dateAbsence trois fois, un pour chaque partie de la date
    }
    
    // Représentation textuelle de l'absence
    @Override
    public String toString() {
        return String.format("Absence[Étudiant:%d, Matière:%d, Séance:%d, Date:%s, Justifiée:%s]", 
            idEtudiant, idMatiere, numSeance, getDateFormatee(), justification);
    }
    
    //  Méthode pour comparer deux absences ( pour les tests)
    public boolean equals(Absence autre) {
        if (autre == null) return false;
        return this.idEtudiant == autre.idEtudiant &&
               this.idMatiere == autre.idMatiere &&
               this.numSeance == autre.numSeance &&
               this.dateAbsence.equals(autre.dateAbsence);
    }
    
    // Méthode pour valider les données
    public boolean estValide() {
        return idEtudiant > 0 && 
               idEnseignant > 0 && 
               idMatiere > 0 && 
               numSeance > 0 && 
               dateAbsence != null &&
               (justification == null || "OUI".equals(justification) || "NON".equals(justification));
    }
    
    // Getter supplémentaire (pour l'affichage)
    public String getStatutJustification() {
        if (justification == null) return "NON";
        return justification;
    }
    
    //  Setter pour la date ( pour les mises à jour)
    public void setDateAbsence(Date dateAbsence) {
        this.dateAbsence = dateAbsence;
    }
}