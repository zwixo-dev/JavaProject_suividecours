import java.util.ArrayList;

public class Classe {
    // --- attributs ---
    private int idClasse;
    private String nomGroupe;
    private Cours cours;
    private Enseignant enseignant;
    protected ArrayList<Etudiant> etudiants;
    private String jourSemaine;
    private String horaire;
    private String salle;
    private int capaciteMax;

    // --- constructor ---
    public Classe(int idClasse, String nomGroupe, Cours cours, Enseignant enseignant,
            String jourSemaine, String horaire, String salle, int capaciteMax) {
        this.idClasse = idClasse;
        this.nomGroupe = nomGroupe;
        this.cours = cours;
        this.enseignant = enseignant;
        this.etudiants = new ArrayList<>();
        this.jourSemaine = jourSemaine;
        this.horaire = horaire;
        this.salle = salle;
        this.capaciteMax = capaciteMax;
    }

    // --- methods ---
    public boolean ajouterEtudiant(Etudiant e) {
        if (this.etudiants.size() < this.capaciteMax && !this.etudiants.contains(e)) {
            this.etudiants.add(e);
            return true;
        }
        return false;
    }

    // retirerEtudiant(int idEtudiant) void
    // changerHoraire(String nouveauJour, String nouvelHoraire, String salle) void
    // getListePresence() List
}
