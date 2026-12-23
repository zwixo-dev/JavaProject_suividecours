
public class Admin extends Utilisateur{
    // --- attributs ---
    private String niveauAcces;



    // --- constructors ---
    public Admin(int id, String nom, String prenom, String email, String telephone, String login,
         String motDePasse, String role, String niveauAcces){

        super(id, nom, prenom, email, telephone, login, motDePasse, role);
        this.niveauAcces = niveauAcces;
    }

    // --- methods  --- 
    public void creerCompteSecretaire(){
        System.out.println("Secretaire has ben added!");
    }

    public void configurerTarifCours(){
        System.out.println("Cours has been configured!");
    }
    
    public void consulterStatistiquesFinancieres(){
        System.out.println("consulterStatistiquesFinancieres has been called");
    }

    public void gererDroitsAcces(){
        System.out.println("gererDroitsAcces has been called");
    }

    // --- afficher les informations de l'admin 
    public String afficherInfo(){
        return  "name : " + this.nom;
    }

    
}
