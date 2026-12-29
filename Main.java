import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // --- global vars ---
        Scanner scan = new Scanner(System.in);
        Ecole IGA_ECOLE = new Ecole("IGA", "IGA Belvédère", "+212(0)52224");
        int choice, adminChoice, secretaireChoice, enseignantChoice;

        int id = 0;
        Admin admin = new Admin(
                id,
                "Alami",
                "Youssef",
                "youssef.alami@ecole.ma",
                "0612345678",
                "yalami",
                "Pass1234!",
                "ADMIN",
                "Super Admin");

        // --- running programme ---

        do {
            afficheRoles();
            choice = scan.nextInt();
            scan.nextLine();

            switch (choice) {
                case 1:
                    clearConsole();
                    System.out.println("----------- Admin role -----------");
                    System.out.println("Entrer votre Login : ");
                    String login = scan.nextLine();
                    System.out.println("Entrer votre password : ");
                    String mdp = scan.nextLine();

                    // authentification
                    if (admin.seConnecter(login, mdp)) {
                        clearConsole();
                        System.out.println("## accès autorisé ##");
                        do {
                            admin.admin_roles();
                            System.out.println("Qu'est-ce que tu veux faire ?");
                            adminChoice = scan.nextInt();
                            scan.nextLine();
                            if (adminChoice == 1 || adminChoice == 2) {
                                id++;
                            }
                            adminControl(adminChoice, admin, IGA_ECOLE, scan, id);
                        } while (adminChoice != 0);
                        clearConsole();
                    } else {
                        System.out.println("## Votre mot de passe ou votre login est incorrect ##");
                    }
                    break;

                case 2:
                    clearConsole();
                    // authentification
                    System.out.println("----------- Secretaire role -----------");
                    System.out.println("Entrer votre Login : ");
                    String loginSecretaire = scan.nextLine();
                    System.out.println("Entrer votre password : ");
                    String mdpSecretaire = scan.nextLine();

                    // si les comptes des secretaire exist
                    if (IGA_ECOLE.listeSecretaires.size() != 0) {
                        Secretaire connected = null;
                        for (int i = 0; i < IGA_ECOLE.listeSecretaires.size(); i++) {
                            Secretaire s = IGA_ECOLE.listeSecretaires.get(i);
                            if (s.seConnecter(loginSecretaire, mdpSecretaire)) {
                                connected = s;
                                break;
                            }
                        }

                        if (connected != null) {
                            clearConsole();
                            System.out.println("## accès autorisé ##");
                            do {
                                connected.secraitaire_roles();
                                System.out.println("Qu'est-ce que tu veux faire ?");
                                secretaireChoice = scan.nextInt();
                                scan.nextLine();
                                if (secretaireChoice == 1) {
                                    id++;
                                }
                                secretaireControl(secretaireChoice, IGA_ECOLE, scan, id);
                            } while (secretaireChoice != 0);
                            clearConsole();
                        } else {
                            System.out.println("## Votre mot de passe ou votre login est incorrect ##");
                        }
                    } else {
                        System.out.println("## Se compte n'existe pas demander l'Admin d'ajouter ##");
                    }
                    break;

                case 3:
                    clearConsole();
                    System.out.println("----------- Enseignant role -----------");
                    System.out.println("Entrer votre Login : ");
                    String loginEnseignant = scan.nextLine();
                    System.out.println("Entrer votre password : ");
                    String mdpEnseignant = scan.nextLine();
                    if (IGA_ECOLE.listeEnseignants.size() != 0) {
                        Enseignant connected = null;
                        for (int i = 0; i < IGA_ECOLE.listeEnseignants.size(); i++) {
                            Enseignant e = IGA_ECOLE.listeEnseignants.get(i);
                            if (e.seConnecter(loginEnseignant, mdpEnseignant)) {
                                connected = e;
                                break;
                            }
                        }

                        if (connected != null) {
                            clearConsole();
                            System.out.println("## accès autorisé ##");
                            do {
                                connected.enseignant_roles();
                                enseignantChoice = scan.nextInt();
                                scan.nextLine();
                                enseignantControl(enseignantChoice);
                            } while (enseignantChoice != 0);
                        } else {
                            System.out.println("## Votre mot de passe ou votre login est incorrect ##");
                        }
                    } else {
                        System.out.println("## Se compte n'existe pas demander l'Admin d'ajouter ##");
                    }
                    break;

                case 4:
                    clearConsole();
                    System.out.println("Etudiant role");
                    break;

                case 0:
                    System.out.println("Vous avez quitté le programme.");
                    break;

                default:
                    System.out.println("Votre choix est invalide !");
                    break;
            }
        } while (choice != 0);

        scan.close();
    }

    public static void clearConsole() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void afficheRoles() {
        System.out.println("Quel est votre rôle dans l'école ?");
        System.out.println("1) Admin");
        System.out.println("2) Secretaire");
        System.out.println("3) Enseignant");
        System.out.println("4) Etudiant");
        System.out.println("0) Quitter");
    }

    public static void adminControl(int choice, Admin admin, Ecole ecole, Scanner scan, int id) {
        switch (choice) {
            case 1:
                System.out.println("Créer compte Secrétaire");
                System.out.println("Nom Secrétaire : ");
                String nom = scan.nextLine();
                System.out.println("Prenom Secrétaire : ");
                String prenom = scan.nextLine();
                System.out.println("Email Secrétaire : ");
                String email = scan.nextLine();
                System.out.println("Tel Secrétaire : ");
                String telephone = scan.nextLine();
                System.out.println("Login Secrétaire : ");
                String login = scan.nextLine();
                System.out.println("Mot de passe Secrétaire : ");
                String mdp = scan.nextLine();
                if (nom != "" && prenom != "" && email != "" && telephone != "" && login != "" && mdp != "") {
                    Secretaire newSecretaire = new Secretaire(id, nom, prenom, email, telephone, login, mdp,
                            "SECRETAIRE");
                    admin.creerCompteSecretaire(ecole, newSecretaire);
                } else {
                    System.out.println("le compte de Secrétaire pas cree car il exist des valeurs NULL !");
                }
                // admin.gererDroitsAcces(ecole);
                break;

            case 2:
                System.out.println("Créer compte Enseignant");
                System.out.println("Nom Enseignant: ");
                String nomEns = scan.nextLine();
                System.out.println("Prenom Enseignant: ");
                String prenomEns = scan.nextLine();
                System.out.println("Email Enseignant: ");
                String emailEns = scan.nextLine();
                System.out.println("Telephone Enseignant: ");
                String telEns = scan.nextLine();
                System.out.println("Login Enseignant: ");
                String loginEns = scan.nextLine();
                System.out.println("Mot de passe Enseignant: ");
                String mdpEns = scan.nextLine();
                System.out.println("Role Enseignant: ");
                String roleEns = scan.nextLine();
                System.out.println("Specialite Enseignant: ");
                String specEns = scan.nextLine();
                System.out.println("Tarif Horaire Enseignant: ");
                double tarifHoraire = scan.nextDouble();

                if (nomEns != "" && prenomEns != "" && emailEns != "" && telEns != "" && loginEns != "" && mdpEns != ""
                        && roleEns != ""
                        && specEns != "" && tarifHoraire > 0) {
                    Enseignant newEnseignant = new Enseignant(id, nomEns, prenomEns, emailEns, telEns, loginEns, mdpEns,
                            roleEns, specEns, tarifHoraire);
                    ecole.ajouterUtilisateur(newEnseignant);
                } else {
                    System.out.println("## Entrer tout les valeurs de l'enseignant ##");
                }
                break;

            case 3:
                System.out.println("2) Configurer tarif cours");
                break;

            case 4:
                admin.consulterStatistiquesFinancieres(ecole);
                break;

            case 5:
                System.out.println("4) Gérer droits d'accès");
                // admin.gererDroitsAcces(ecole);
                break;

            case 0:
                System.out.println("Retour au menu principal.");
                break;

            default:
                System.out.println("Votre choix est invalide !");
                break;
        }
    }

    public static void secretaireControl(int choice, Ecole ecole, Scanner scan, int id) {
        switch (choice) {
            case 1:
                System.out.println("Créer compte Etudiant");
                System.out.println("Nom Etudiant : ");
                String nomEtd = scan.nextLine();
                System.out.println("Prenom Etudiant : ");
                String prenomEtd = scan.nextLine();
                System.out.println("Email Etudiant : ");
                String emailEtd = scan.nextLine();
                System.out.println("Telephone Etudiant : ");
                String telEtd = scan.nextLine();
                System.out.println("Login Etudiant : ");
                String loginEtd = scan.nextLine();
                System.out.println("Mot de passe Etudiant : ");
                String mdpEtd = scan.nextLine();
                System.out.println("Nieau Etudiant : ");
                String niveauEtd = scan.nextLine();
                System.out.println("Filiere Etudiant : ");
                String filiereEtd = scan.nextLine();
                System.out.println("Telephone Tuteur Etudiant : ");
                String telTuteur = scan.nextLine();
                System.out.println("Status du paiment (Valid/NonValid): ");
                String statusPaiment = scan.nextLine();

                if (statusPaiment.equalsIgnoreCase("valid") && nomEtd != "" && prenomEtd != "" && emailEtd != ""
                        && telEtd != "" && loginEtd != ""
                        && mdpEtd != "" && niveauEtd != "" && filiereEtd != "" && telTuteur != "") {
                    Etudiant newEtudiant = new Etudiant(id, nomEtd, prenomEtd, emailEtd, telEtd, loginEtd, mdpEtd,
                            statusPaiment, niveauEtd, filiereEtd, telTuteur, true);
                    ecole.ajouterUtilisateur(newEtudiant);
                } else if (statusPaiment.equalsIgnoreCase("nonvalid") && nomEtd != "" && prenomEtd != ""
                        && emailEtd != "" && telEtd != "" && loginEtd != ""
                        && mdpEtd != "" && niveauEtd != "" && filiereEtd != "" && telTuteur != "") {
                    Etudiant newEtudiant = new Etudiant(id, nomEtd, prenomEtd, emailEtd, telEtd, loginEtd, mdpEtd,
                            statusPaiment, niveauEtd, filiereEtd, telTuteur, false);
                    ecole.ajouterUtilisateur(newEtudiant);
                } else {
                    System.out.println("## saisir le statut de paiement correctement ##");
                }
                break;

            case 2:
            break;

            case 3:
                break;

            case 4:
                break;

            default:
                break;
        }
    }

    public static void enseignantControl(int choice) {
        switch (choice) {

            case 1:
                System.out.println("1) Consulter Emploi Du temps");
                break;

            case 2:
                System.out.println("2) Marquer Presence");
                break;

            case 3:
                System.out.println("3) Ajouter Note Evaluation");
                break;

            case 4:
                System.out.println("4) Calculer Salaire Mensuel");
                break;

            case 0:
                System.out.println("Retour au menu principal.");
                break;

            default:
                break;
        }
    }

}
