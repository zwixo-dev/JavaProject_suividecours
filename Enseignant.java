/**
 * Enseignant
 */
public class Enseignant extends Utilisateur{
    // --- attributs ---
    private String specialite;
    private double tarifHoraire;
    // -List classesAssignees

    // --- constructor --- 
    public  Enseignant(int id, String nom, String prenom, String email, String telephone, String login, 
                       String motDePasse, String role, String specialite, double tarifHoraire){
        super(id, nom, prenom, email, telephone, login, motDePasse, role);
        this.specialite   = specialite;
        this.tarifHoraire = tarifHoraire;
    }

    // --- methods ---
    public void consulterEmploiDuTemps(){
        System.out.println("consulterEmploiDuTemps");
    }; 

    // public void marquerPresence(Etudiant e, Classe c, Date date, boolean estPresent){
    public void marquerPresence(){
        System.out.println("marquerPresence");
    }

    // ajouterNoteEvaluation(Etudiant e, Cours c, double note, String remarque)
    public void ajouterNoteEvaluation(){
        System.out.println("ajouterNoteEvaluation");
    }
    
    // +calculerSalaireMensuel(int heuresEffectuees) double
    public double calculerSalaireMensuel(){
        return 0.0;
    }

    public void enseignant_roles(){
        System.out.println("1) Consulter Emploi Du temps");
        System.out.println("2) Marquer Presence");
        System.out.println("3) Ajouter Note Evaluation");
        System.out.println("4) Calculer Salaire Mensuel");
    }
    
}