import java.util.Scanner;

public class Tableau2 {
    public static void main(String[] args) throws Exception {
        // le scanner
        Scanner saisir = new Scanner(System.in);

        int effectif, i, nbNotes;

        do {
            System.out.println("Entrer l'effectif de la salle");
            effectif = saisir.nextInt();
        } while (effectif < 1);

        do {
            System.out.println("Combien de notes aviez-vous ? ");
            nbNotes = saisir.nextInt();
        } while (effectif < 2);

        double[][] notes = new double[effectif][nbNotes];
        String[] noms = new String[effectif];
        double moyenne;
        double somme = 0;

        for (i = 0; i < effectif; i++) {
            System.out.println("Entrer le nom de l'étudiant " + (i + 1));
            noms[i] = saisir.next();

            for (int j = 0; j < nbNotes; j++) {
                System.out.println("Entrer la note " + (j + 1) + " de l'étudiant " + (i + 1));
                notes[i][j] = saisir.nextDouble();
            }
            ;
        }

        for (i = 0; i < effectif; i++) {
            for (int j = 0; j < nbNotes; j++) {
                somme += notes[i][j];
                moyenne = somme / nbNotes;

                System.out.println(" Nom :" + noms[i] + "-------- " + moyenne);
                //System.out.println(" Moyenne :" + moyenne);

                ;
            }
            somme = 0;
        }
        ;

        saisir.close();
    }
}