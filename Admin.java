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
    public void creerCompteSecretaire(Ecole ecole, Secretaire s){
        ecole.ajouterUtilisateur(s);
        System.out.println("Secretaire ## "+ s.nom + " "  + s.prenom +" ## a ete ajoute");
    }
    
    public void configurerTarifCours(){
        System.out.println("Cours has been configured!");
    }
    
    public void consulterStatistiquesFinancieres(){
        System.out.println("consulterStatistiquesFinancieres has been called");
    }

    public void gererDroitsAcces(){
        System.out.println("-------------- gererDroitsAcces -----------------");
        // for(Secretaire s: Secretaires){
        //     System.out.println(s);
        // }
    }

    // --- afficher les informations de l'admin 
    public String afficherInfo(){
        return  "name : " + this.nom + " prenom : " + this.prenom + " email : " + this.email + 
        " telephone : " + this.telephone + " login : " + this.login + " password : " + this.motDePasse + 
        " niveauAcces " + this.niveauAcces;
    }
   
    // --- function qui affiche juste les roles de Admin ---
    public void admin_roles(){
        System.out.println("1) Creer Compte Secretaire");
        System.out.println("2) Configurer Tarif Cours");
        System.out.println("3) Consulter Statistiques Financieres");
        System.out.println("4) Gerer Droits Acces");
    }

}
