public class Etudiant extends Utilisateur {
    // --- attributs ---
    private String niveauScolaire;
    private String filiere;
    private String telephoneTuteur;
    private boolean statutPaiement;

    // --- constructor --- 
    public Etudiant(int id, String nom, String prenom, String email, String telephone,
                    String login, String motDePasse, String role, String niveauScolaire,
                    String filiere, String telephoneTuteur, boolean statutPaiement) {
        super(id, nom, prenom, email, telephone, login, motDePasse, role);
        
        this.niveauScolaire  = niveauScolaire;
        this.filiere         = filiere;
        this.telephoneTuteur = telephoneTuteur;
        this.statutPaiement  = statutPaiement;
    }

    // +inscrireEtudiant(Ecole ecole, Etudiant e) void

}
