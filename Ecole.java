import java.util.ArrayList;

public class Ecole {
    private String nomEcole;
    private String adresse;
    private String telephone;
    protected ArrayList<Secretaire> lisSESecretaires;
    protected ArrayList<Etudiant> listeEtudiants;
    protected  ArrayList<Enseignant> listeEnseignants;
    // -List listeCours
    // -List listeClasses

    public Ecole(String nomEcole, String adresse, String telephone){
        this.nomEcole         = nomEcole;
        this.adresse          = adresse;
        this.telephone        = telephone;
        this.lisSESecretaires = new  ArrayList<>();
        this.listeEtudiants   = new  ArrayList<>();
        this.listeEnseignants = new  ArrayList<>();
    }

    public void ajouterUtilisateur(Utilisateur u){
        if (u instanceof Secretaire) {
            this.lisSESecretaires.add((Secretaire) u);  
            System.out.println("Secretaire ## "+ u.nom + " "  + u.prenom +" ## a ete ajoute");
        } else if(u instanceof Enseignant){
            this.listeEnseignants.add((Enseignant) u);
            System.out.println("Enseignant ## "+ u.nom + " "  + u.prenom +" ## a ete ajoute");
        } else if(u instanceof Etudiant){
            this.listeEtudiants.add((Etudiant) u);
            System.out.println("Etudiant ## "+ u.nom + " "  + u.prenom +" ## a ete ajoute");
        }
    }
    
    // +supprimerUtilisateur(int id) void
    // +calculerRevenuMensuel() double
    public int getNombreTotalEtudiants(){return this.listeEtudiants.size();}
    // +genererRapportGlobal() void
}