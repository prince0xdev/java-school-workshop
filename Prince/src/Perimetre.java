import java.util.Scanner;

public class Perimetre {
    double longueur;
    double largeur;
    Scanner scanner = new Scanner(System.in);

    public void setLongueur(double longueur) {
        this.longueur = longueur;
    };

    public void setLargeur(double largeur) {
        this.largeur = largeur;
    };

    public double getLongueur() {
        System.out.println("Entrez la longueur");
        setLongueur(scanner.nextDouble());
        return longueur;
    };

    public double getLargeur() {
        System.out.println("Entrez la largeur");
        setLargeur(scanner.nextDouble());
        return largeur;
    };

    public double perimetre(double longueur, double largeur) {
        return 2 * (longueur + largeur);
    };

    public static void main(String[] args) {
        Perimetre p = new Perimetre();
        double perimetre = p.perimetre(p.getLongueur(), p.getLargeur());
        System.out.println("Le périmètre est : " + perimetre);
    };
}