import java.util.ArrayList;

public class Ecole {
    private String nomEcole;
    private String adresse;
    private String telephone;
    protected ArrayList<Secretaire> listeSecretaires;
    protected ArrayList<Etudiant> listeEtudiants;
    protected ArrayList<Enseignant> listeEnseignants;
    // -List listeCours
    // -List listeClasses

    public Ecole(String nomEcole, String adresse, String telephone) {
        this.nomEcole = nomEcole;
        this.adresse = adresse;
        this.telephone = telephone;
        this.listeSecretaires = new ArrayList<>();
        this.listeEtudiants = new ArrayList<>();
        this.listeEnseignants = new ArrayList<>();
    }

    public void ajouterUtilisateur(Utilisateur u) {
        if (u instanceof Secretaire) {
            this.listeSecretaires.add((Secretaire) u);
            System.out.println("Secretaire ## " + u.nom + " " + u.prenom + " ## a ete ajoute");
        } else if (u instanceof Enseignant) {
            this.listeEnseignants.add((Enseignant) u);
            System.out.println("Enseignant ## " + u.nom + " " + u.prenom + " ## a ete ajoute");
        } else if (u instanceof Etudiant) {
            this.listeEtudiants.add((Etudiant) u);
            System.out.println("Etudiant ## " + u.nom + " " + u.prenom + " ## a ete ajoute");
        }
    }

    public void supprimerUtilisateur(int id, String type) {
        if (type == null) {
            System.out.println("type ou bien id n'existe pas");
            return;
        }

        if (type.equalsIgnoreCase("secretaire")) {
            for (int i = 0; i < this.listeSecretaires.size(); i++) {
                if (this.listeSecretaires.get(i).id == id) {
                    System.out.println("id : " + id + " " + this.listeSecretaires.get(i).nom + " a ete supprime");
                    this.listeSecretaires.remove(i);
                    return;
                }
            }
            System.out.println("id ou bien le type n'existe pas");
        } else if (type.equalsIgnoreCase("etudiant")) {
            for (int i = 0; i < this.listeEtudiants.size(); i++) {
                if (this.listeEtudiants.get(i).id == id) {
                    System.out.println("id : " + id + " " + this.listeEtudiants.get(i).nom + " a ete supprime");
                    this.listeEtudiants.remove(i);
                    return;
                }
            }
            System.out.println("id ou bien le type n'existe pas");
        } else if (type.equalsIgnoreCase("enseignant")) {
            for (int i = 0; i < this.listeEnseignants.size(); i++) {
                if (this.listeEnseignants.get(i).id == id) {
                    System.out.println("id : " + id + " " + this.listeEnseignants.get(i).nom + " a ete supprime");
                    this.listeEnseignants.remove(i);
                    return;
                }
            }
            System.out.println("id ou bien le type n'existe pas");
        } else {
            System.out.println("type ou bien id n'existe pas");
        }
    }

    // +calculerRevenuMensuel() double
    public int getNombreTotalEtudiants() {
        return this.listeEtudiants.size();
    }
    // +genererRapportGlobal() void

    public void genererRapportGlobal() {
    System.out.println("╔══════════════════════════════════════════╗");
    System.out.println("║         RAPPORT GLOBAL DE L'ECOLE        ║");
    System.out.println("╠══════════════════════════════════════════╣");
    System.out.printf(" ║ Ecole        : %-25s ║%n", this.nomEcole);
    System.out.printf(" ║ Adresse      : %-25s ║%n", this.adresse);
    System.out.printf(" ║ Telephone    : %-25s ║%n", this.telephone);
    System.out.println("╠══════════════════════════════════════════╣");
    System.out.printf(" ║ Secretaires  : %-25d ║%n", this.listeSecretaires.size());
    System.out.printf(" ║ Enseignants  : %-25d ║%n", this.listeEnseignants.size());
    System.out.printf(" ║ Etudiants    : %-25d ║%n", this.getNombreTotalEtudiants());
    // System.out.printf("║ Cours        : %-25d ║%n", this.listeCours.size());
    // System.out.printf("║ Classes      : %-25d ║%n", this.listeClasses.size());
    // System.out.printf("║ Revenu / mois: %-22.2f DH ║%n", this.calculerRevenuMensuel());
    System.out.println("╚══════════════════════════════════════════╝");
}


}
