package app.IHM;

import app.Entities.Date;
import app.Entities.Salle;
import app.Entities.Technicien;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Pattern;

public class SalleUI {
    public static int choixGestionSalle() {
        Scanner sc = new Scanner(System.in);
        int choix = 0;
        do {
            System.out.println("***** Veuillez choisir une option *****");
            System.out.println("1. Ajouter un salle");
            System.out.println("2. Retirer un salle");
            System.out.println("3. modifier un salle");
            System.out.println("4. affichier salle");
            System.out.println();
            System.out.println("                   5. Retour");
            choix = sc.nextInt();
        } while (choix < 1 || choix > 5);


        return choix;
    }
    public static int saisirNumSalle() {
        System.out.println("Entrez le numéro de la salle  :");
        int num = new Scanner(System.in).nextInt();

        return num ;
    }
    public static Salle saisirInfoSalle() throws IOException {
        Scanner sc = new Scanner(System.in);
        System.out.println("Veuillez saisir le numéro de salle :");
        int num = sc.nextInt();
        ObjectMapper mapper = new ObjectMapper();

        List<Salle> salles = new ArrayList<>();
        File file = new File("C:\\Users\\SP\\Desktop\\GestionCentreRadiologie\\src\\app\\Resources\\Salles.json");

        if (file.exists() && file.length() > 0) {
            String info = new String(Files.readAllBytes(Paths.get(file.getPath())));
            if (!info.trim().isEmpty()) {
                salles = mapper.readValue(file, new TypeReference<List<Salle>>() {});
            }
        }

        boolean salleExiste = false;
        do {
            for (Salle salle : salles) {
                if (salle.getNum() == num) {
                    salleExiste = true;
                    System.out.println("La salle existe déjà !");
                    System.out.println("Veuillez saisir un autre numéro de salle :");
                    num = SalleUI.saisirNumSalle();
                    break;
                }
            }
        } while (salleExiste);
        System.out.println("***** Veuillez saisir les infos personnel du nouveau Technicien *****");
        int CIN = 0;
        boolean valid = false;

        do {
            System.out.println("1. Donner votre numéro CIN : ");
            try {
                CIN = sc.nextInt();
                if (CIN >= 10000000 && CIN <= 99999999) {
                    valid = true;
                } else {
                    System.out.println("Numéro CIN invalide.");
                }
            } catch (Exception e) {
                System.out.println("Erreur : vous devez entrer un nombre entier !");
                sc.nextLine();
            }
        } while (!valid);



        System.out.println("2. donner son nom");
        String nom = sc.next();
        System.out.println("3. donner son prenom");
        String prenom = sc.next();
        System.out.println("4. donner sa date de naissance");
        String date = sc.next(); ;
        while (!date.matches("\\d{2}/\\d{2}/\\d{4}")) {
            System.out.println("date de naissance invalid");
            System.out.println("donner sa date de naissance");
            date = sc.next();
        }
        int numTelephone;
        System.out.println("Entrez le numéro de téléphone : ");
        numTelephone = sc.nextInt();
        while ((numTelephone < 10000000) || (numTelephone > 99999999)) {
            System.out.println("numéro de téléphone invalide ");
            System.out.println("Entrez le numéro de téléphone : ");
            numTelephone = sc.nextInt();
        }


        String email ;
        String motif = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        System.out.println("Entrez l'email du Patient : ");
        email = sc.next();
        while (!Pattern.matches(motif, email)) {
            System.out.println("email invalide  ");
            System.out.println("Entrez l'email du technicien : ");
            email = sc.next();
        }
        System.out.println("7. donner son numero du CNRPS");
        int CNRPS = sc.nextInt();

        return new Salle(num, new ArrayList<String>(),new Technicien(CIN,nom,prenom,date,email,numTelephone,CNRPS));
    }

    public static void afficherInfoSalle(int num) throws IOException {
        ObjectMapper mapper = new ObjectMapper();

        List<Salle> salles=new ArrayList<Salle>();
        File file = new File("C:\\Users\\SP\\Desktop\\GestionCentreRadiologie\\src\\app\\Resources\\salles.json");
        String info =new String(Files.readAllBytes(Paths.get("C:\\Users\\SP\\Desktop\\GestionCentreRadiologie\\src\\app\\Resources\\Salles.json")));
        if (info.trim().isEmpty()) {
            System.out.println("il n'y a pas de salles");
        }
        else {
            salles = mapper.readValue(file, new TypeReference<List<Salle>>() {});
            Boolean test = false;
            for(Salle salle: salles) {

                if (salle.getNum() == num ) {
                    test = true;
                    System.out.println("le num de salle est : " + salle.getNum());

                    if (salle.getDatesRendezVous()!=null) {
                        System.out.println("les dates des rendez vous sont :");
                        for (String date : salle.getDatesRendezVous()) {

                            System.out.println(date);
                        }
                        break;
                    }
                    else System.out.println("la sale n est pas encore active");
                }
            }
            if (! test){
                System.out.println("la salle n'existe pas");
            }
        }


    }
    public static void affiche(){
        System.out.println("Salle ajoute");
    }
}
