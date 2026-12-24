public class Cours {
    // --- attributs ---
    private int idCours;
    private String nomMatiere;
    private String niveauCible;
    private double tarifMensuel;
    private String description;

    // --- constructor ---
    public Cours(int idCours, String nomMatiere, String niveCible, String niveauCible, double tarifMensuel, String description){
        this.idCours      = idCours;
        this.nomMatiere   = nomMatiere;
        this.niveauCible  = niveCible;
        this.tarifMensuel = tarifMensuel;
        this.description  = description;
    }
    // --- methods ---
    
    public void modifierTarif(){
        System.out.println("modifier tarif");
    }

    public String getDetailCours(){
        return "return something";
    }

}
