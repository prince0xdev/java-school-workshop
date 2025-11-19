import java.util.Scanner;

public class Arbre {
    String Code;
    String Type;
    int Taille;
    int PrixUnit;

    public Arbre(String Code, String Type, int Taille, int PrixUnit) {
        this.Code = Code;
        this.Type = Type;
        this.Taille = Taille;
        this.PrixUnit = PrixUnit;
    }

    public void setCode(String Code) {
        this.Code = Code;
    }

    public void setType(String Type) {
        this.Type = Type;
    }

    public void setTaille(int Taille) {
        this.Taille = Taille;
    }

    public void setPrixUnit(int PrixUnit) {
        this.PrixUnit = PrixUnit;
    }

    public String getCode() {
        return this.Code;
    }

    public String getType() {
        return this.Type;
    }

    public int getPrixUnit() {
        return this.PrixUnit;
    }

    public int getTaille() {
        return this.Taille;
    }

    public boolean convient(int Taille) {
        if (Taille >= 2 && Taille < 11) {
            return true;
        } else {
            return false;
        }
    }

    public int calculMontant(boolean convient) {

        if ((this.convient(this.Taille)) == true) {
            return (this.PrixUnit * this.Taille);
        } else {
            System.out.println("La taille ne convient! Reprenez");
            // return (this.PrixUnit * this.Taille);};
        }
        return 0;
    }

    public void afficher() {
        System.out.println("Code: " + this.Code);
        System.out.println("Type: " + this.Type);
        System.out.println("Taille: " + this.Taille);
        System.out.println("Prix Unitaire: " + this.PrixUnit);
        System.out.println("Montant total: " + this.calculMontant(this.convient(this.Taille)));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Entrez le code de l'arbre:");
        String code = scanner.nextLine();
        System.out.println("Entrez le type de l'arbre:");
        String type = scanner.nextLine();
        System.out.println("Entrez la taille de l'arbre (en mètres):");
        int taille = scanner.nextInt();
        System.out.println("Entrez le prix unitaire de l'arbre:");
        int prixUnit = scanner.nextInt();

        Arbre arbre = new Arbre(code, type, taille, prixUnit);
        arbre.afficher();

        scanner.close();
    }
}
