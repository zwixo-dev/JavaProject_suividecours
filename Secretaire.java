
public class Secretaire extends Utilisateur{
    //  --- constructors ---
    public Secretaire(int id, String nom, String prenom, String email, String telephone, String login, String motDePasse, String role){
        super(id, nom, prenom, email, telephone, login, motDePasse, role);
    }

    // --- methods ---
    // inscrireEtudiant(Ecole ecole, Etudiant e) void
    public void inscrireEtudiant(){
        System.out.println("inscrireEtudiant");
    }

    // affecterEtudiantClasse(Etudiant e, Classe c) boolean
    public boolean affecterEtudiantClasse(){
        return true;
    }

    // retirerEtudiantClasse(int idEtudiant, Classe c) void
    public void retirerEtudiantClasse(){
        System.out.println("retirerEtudiantClasse");
    }
    
    // modifierHoraire(Classe c, String jour, String horaire, String salle) void
    public void modifierHoraire(){
        System.out.println("modifierHoraire");
    }
    
    // enregistrerPaiement(Etudiant e) void
    public void enregistrerPaiement(){
        System.out.println("enregistrerPaiement");
    }

}
