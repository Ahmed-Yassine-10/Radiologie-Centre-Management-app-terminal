package app.IHM;
import app.Entities.Centre;

import java.util.Scanner;
import java.util.regex.Pattern;

public class CentreUI {

    public static Centre saisirInfosCentre() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Entrez le nom du centre : ");
        String nom = scanner.nextLine();

        System.out.print("Entrez l'adresse du centre : ");
        String adresse = scanner.nextLine();
        int numTelephone;
        System.out.println("Entrez le numéro de téléphone du centre : ");
        numTelephone = scanner.nextInt();
        while (numTelephone < 10000000 || numTelephone > 99999999) {
            System.out.print("numéro de téléphone invalide ");
            System.out.print("Entrez le numéro de téléphone du centre : ");
            numTelephone = scanner.nextInt();
        }


        String email ;
        String motif = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        System.out.println("Entrez l'email du centre : ");
        email = scanner.next();
        while (!Pattern.matches(motif, email)){
            System.out.println("email invalide  ");
            System.out.println("Entrez l'email du centre : ");
            email = scanner.next();
        }

        System.out.print("Entrez le numéro de licence du centre : ");
        int numLicence = scanner.nextInt();

        return new Centre(nom, adresse, numTelephone, email, numLicence);
    }





}
