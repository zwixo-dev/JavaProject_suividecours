public class Admin extends Utilisateur {
    // --- attributs ---
    private String niveauAcces;

    // --- constructors ---
    public Admin(int id, String nom, String prenom, String email, String telephone, String login,
            String motDePasse, String role, String niveauAcces) {

        super(id, nom, prenom, email, telephone, login, motDePasse, role);
        this.niveauAcces = niveauAcces;
    }

    // --- methods ---
    public void creerCompteSecretaire(Ecole ecole, Secretaire s) {
        ecole.ajouterUtilisateur(s);
    }

    public void creerCompteEnseignant(Ecole ecole, Enseignant e) {
        ecole.ajouterUtilisateur(e);
    }

    public void configurerTarifCours() {
        System.out.println("Cours has been configured!");
    }

    public void consulterStatistiquesFinancieres(Ecole ecole) {
        ecole.genererRapportGlobal();
    }

    // +gererDroitsAcces(Utilisateur u, String nouveauRole) void
    public void gererDroitsAcces(Ecole ecole, Utilisateur u, String ancienRole, String nouveauRole) {
        if (ancienRole.equalsIgnoreCase("secretaire")) {
            for (int i = 0; i < ecole.listeSecretaires.size(); i++) {
                if (ecole.listeSecretaires.get(i).id == u.id) {
                    ecole.listeSecretaires.get(i).role = nouveauRole;
                    System.out.println("║ nom : " + u.nom + " | Prenom : " + u.prenom
                            + " | Ancien Role : " + ancienRole + " | Nouveau Role : " + nouveauRole + " ║");
                    return;
                }
            }
            System.out.println("Secretaire introuvable !");
        } else if (ancienRole.equalsIgnoreCase("enseignant")) {
            for (int i = 0; i < ecole.listeEnseignants.size(); i++) {
                if (ecole.listeEnseignants.get(i).id == u.id) {
                    ecole.listeEnseignants.get(i).role = nouveauRole;
                    System.out.println("║ nom : " + u.nom + " | Prenom : " + u.prenom
                            + " | Ancien Role : " + ancienRole + " | Nouveau Role : " + nouveauRole + " ║");
                    return;
                }
            }
            System.out.println("Enseignant introuvable !");
        } else if (ancienRole.equalsIgnoreCase("etudiant")) {
            for (int i = 0; i < ecole.listeEtudiants.size(); i++) {
                if (ecole.listeEtudiants.get(i).id == u.id) {
                    ecole.listeEtudiants.get(i).role = nouveauRole;
                    System.out.println("║ nom : " + u.nom + " | Prenom : " + u.prenom
                            + " | Ancien Role : " + ancienRole + " | Nouveau Role : " + nouveauRole + " ║");
                    return;
                }
            }
            System.out.println("Etudiant introuvable !");
        } else {
            System.out.println("Ce Role n'existe pas !");
        }
    }

    // --- afficher les informations de l'admin
    public String afficherInfo() {
        return "name : " + this.nom + " prenom : " + this.prenom + " email : " + this.email +
                " telephone : " + this.telephone + " login : " + this.login + " password : " + this.motDePasse +
                " niveauAcces " + this.niveauAcces;
    }

    // --- function qui affiche juste les roles de Admin ---
    public void admin_roles() {
        System.out.println("1) Creer Compte Secretaire");
        System.out.println("2) Creer Compte Enseignant");
        System.out.println("3) Configurer Tarif Cours");
        System.out.println("4) Consulter Statistiques Financieres");
        System.out.println("5) Gerer Droits Acces");
    }

}
