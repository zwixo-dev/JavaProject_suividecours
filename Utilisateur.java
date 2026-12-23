
public class Utilisateur {
    // --- attributs --- 
    protected int id;
    protected String nom;
    protected String prenom;
    protected String email;
    protected String telephone;
    protected String login; 
    protected String motDePasse;
    protected String role;

    // --- constructor ---
    public Utilisateur(int id, String nom, String prenom, String email, String telephone, String login, String motDePasse , String role){
        this.id         = id;
        this.nom        = nom;
        this.prenom     = prenom;
        this.email      = email;
        this.telephone  = telephone;
        this.login      = login; 
        this.motDePasse = motDePasse;
        this.role       = role;
    }

    // --- methods ---
    // se connecter 
    public boolean seConnecter(String login, String mdp){
        if (this.login.equals(login) && this.motDePasse.equals(mdp)) {
            return true;
        } else{
            return  false;
        }
    }

    // modifier porfil
    public void modifierProfil(String email, String tel, String mdp){
        this.email      = email; 
        this.telephone  = tel;
        this.motDePasse = mdp;
    }
}
