
public class Etudiant   extends Utilisateur{
    // --- attributs ---
    private String niveauScolaire;
    private String filiere;
    private String telephoneTuteur;
    private boolean statutPaiement;

    // --- constructor --- 
    public Etudiant(int id, String nom, String prenom, String email, String telephone, String login, String motDePasse, String role){
        super(id, nom, prenom, email, telephone, login, motDePasse, role);
    }

    // +inscrireEtudiant(Ecole ecole, Etudiant e) void

    
}