import java.util.Scanner;

public class Tableau {
    public static void main(String[] args) throws Exception {
        // le scanner
        Scanner saisir = new Scanner(System.in);

        int effectif, i;

        do {
            System.out.println("Entrer l'effectif de la salle");
            effectif = saisir.nextInt();
        } while (effectif < 1);

        
        double [] notes = new double [effectif];
        String [] noms = new String [effectif];

        for (i = 0; i < effectif; i++) {
            System.out.println("Entrer le nom de l'étudiant " + (i+1));
            noms[i] = saisir.next();

            System.out.println("Entrer la note de l'étudiant " + (i+1));
            notes[i] = saisir.nextDouble();
        };

        saisir.close();

        for (i= 0; i < effectif; i++){
            if (notes[i]>=10) {
                System.out.println(" Nom :" + noms[i]);
                System.out.println(" Note :" + notes[i]);
            };
        };

        saisir.close();
    }
}