import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        // Déclaration des variables
        String matricule;
        String nom;
        String prenom;
        int fonction; // 1 pour électricien et 2 pour les
        int categorie; // 1 pour les juniors et 2 pour les séniors
        double salbase;
        double tauxreg;
        int hreg = 160;
        int hsup;
        int htravail;
        double prime = 0;
        double salaire;

        Scanner saisir = new Scanner(System.in);

        System.out.println("Entrer le matricule de l'employé");
        matricule = saisir.nextLine();

        System.out.println("Entrer le nom de l'employé");
        nom = saisir.nextLine();

        System.out.println("Entrer le prénom de l'employé");
        prenom = saisir.nextLine();

        do {
            System.out.println("Entrer sa fonction: (Taper 1 pour Electricien ou 2 pour Mécanicien)");
            fonction = saisir.nextInt();
        } while (fonction != 1 && fonction != 2);

        do {
            System.out.println("Entrer sa catégorie: (Taper 1 pour Junior ou 2 pour Sénior)");
            categorie = saisir.nextInt();
        } while (categorie != 1 && categorie != 2);

        System.out.println("Entrer son salaire de base");
        salbase = saisir.nextInt();

        System.out.println("Pendant combien d'heures a-t-il travaillé ce mois ?");
        htravail = saisir.nextInt();

        // je vais calcule le taux régulier (tauxregulier)
        tauxreg = salbase / hreg;

        hsup = htravail - hreg;

        // Calculon la prime

        if (hsup > 0) {
            System.out.println("----------CALCUL DE LA PRIME----------");
            if (hsup <= 4) {
                // System.out.println("On applique le premier cas");
                switch (fonction) {
                    case 1:
                        prime = (tauxreg + (tauxreg * 0.1))*hsup;
                        break;
                    case 2:
                        if (categorie == 1) {
                            prime = (tauxreg + (tauxreg * 0.05))* hsup;
                        } else {
                            prime = (tauxreg + (tauxreg * 0.08))* hsup;
                        }
                        break;
                    default:
                        break;
                }
            } else {
                //System.out.println("On applique le 2e cas");
                int hrest = hsup - 4;
                double prime1 = 0;
                double prime2 = 0;

                // la prime des 4 premières heures
                switch (fonction) {
                    case 1:
                        prime1 = (tauxreg + (tauxreg * 0.1))*4;
                        break;
                    case 2:
                        if (categorie == 1) {
                            prime1 = (tauxreg + (tauxreg * 0.05))*4;
                        } else {
                            prime1 = (tauxreg + (tauxreg * 0.08))*4;
                        }
                        break;
                    default:
                        break;
                };
                
                // la prime des heures qui restent quand on enleve les 4 premières
                switch (fonction) {
                    case 1:
                        prime2 = (tauxreg + (tauxreg * 0.1))*hrest;
                        break;
                    case 2:
                        prime2 = (tauxreg + (tauxreg * 0.05))*hrest;
                        break;
                    default:
                        break;
                };

                prime = prime1 + prime2;
            }
        }

        salaire = salbase + prime;

        // j'affiche la fiche de paye avec les infos
        System.out.println("----------FICHE DE PAYE----------");
        System.out.println("Matricule de l'employé : " + matricule);
        System.out.println("Nom : " + nom);
        System.out.println("Prénom  : " + prenom);
        System.out.println("Fonction : " + (fonction == 1 ? "Electricien" : "Mécanicien"));
        System.out.println("Catégorie : " + (categorie == 1 ? "Junior" : "Sénior"));
        System.out.println("Salaire de base : " + salbase);
        System.out.println("Prime : " + prime);
        System.out.println("Salaire : " + salaire);

        saisir.close();
    }
}
