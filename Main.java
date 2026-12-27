import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // --- global vars ---
        Scanner scan = new Scanner(System.in);
        Secretaire secretaire = new Secretaire(0, null, null, null, null, null, null, null);
        int choice, adminChoice, secretaireChoice;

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
                            adminControl(adminChoice, admin, scan, ++id);
                        } while (adminChoice != 0);
                        clearConsole();
                    } else {
                        System.out.println("## Votre mot de passe ou votre login est incorrect ##");
                    }
                    break;

                case 2:
                    clearConsole();
                    System.out.println("----------- Secretaire role -----------");
                    System.out.println("Entrer votre Login : ");
                    String loginSecretaire = scan.nextLine();
                    System.out.println("Entrer votre password : ");
                    String mdpSecretaire = scan.nextLine();

                    Secretaire connected = null;
                    for (int i = 0; i < admin.Secretaires.size(); i++) {
                        Secretaire s = admin.Secretaires.get(i);
                        if (s.seConnecter(loginSecretaire, mdpSecretaire)) {
                            connected = s;
                            break;
                        }
                    }

                    if (connected != null) {
                        do {
                            connected.secraitaire_roles();
                            System.out.println("Qu'est-ce que tu veux faire ?");
                            secretaireChoice = scan.nextInt();
                            scan.nextLine();
                        } while (secretaireChoice != 0);
                        clearConsole();
                    } else {
                        System.out.println("Votre mot de passe ou votre login est incorrect");
                    }
                    break;
                case 3:
                    clearConsole();
                    System.out.println("Enseignant role");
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

    public static void adminControl(int choice, Admin admin, Scanner scan, int id) {
        switch (choice) {
            case 1:
                id += 1;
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
                Secretaire newSecretaire = new Secretaire(id, nom, prenom, email, telephone, login, mdp, "SECRETAIRE");
                admin.creerCompteSecretaire(newSecretaire);
                admin.gererDroitsAcces();
                break;

            case 2:
                System.out.println("2) Configurer tarif cours");
                break;

            case 3:
                System.out.println("3) Consulter statistiques financières");
                break;

            case 4:
                System.out.println("4) Gérer droits d'accès");
                break;

            case 0:
                System.out.println("Retour au menu principal.");
                break;

            default:
                System.out.println("Votre choix est invalide !");
                break;
        }
    }
}
