package app.IHM;
import app.Entities.*;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

import java.util.Scanner;
import java.util.regex.Pattern;


public class PatientUI {


    public static int choixGestionPatient() {
        Scanner sc = new Scanner(System.in);
        int choix = 0;
        do {
            System.out.println("***** Veuillez choisir une option *****");
            System.out.println("1. Ajouter un patient");
            System.out.println("2. Retirer un patient");
            System.out.println("3. modifier un Patient");
            System.out.println("4. affichier un Patient");
            System.out.println("5. Quiter");
            choix = sc.nextInt();
        } while (choix < 1 || choix > 5);


        return choix;
    }
    public static boolean existePatient(int CIN) throws IOException {
        ObjectMapper mapper = new ObjectMapper();

        File file=new File("C:\\Users\\SP\\Desktop\\GestionCentreRadiologie\\src\\app\\Resources\\Patient.json");
        List<Patient> patients=new ArrayList<>();

        patients=mapper.readValue(file, new TypeReference<List<Patient>>(){});
        for (Patient patient : patients) {
            if (patient.getCIN() == CIN) {
                return true;
            }
        }
        return false;
    }

    public static Patient saisirInfoPatient() throws IOException {
        Scanner sc = new Scanner(System.in);
        System.out.println("***** Veuillez saisir les infos personnel du nouveau patient *****");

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
        } while (!valid && !PatientUI.existePatient(CIN));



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
            System.out.println("Entrez l'email du patient : ");
            email = sc.next();
        }
        System.out.println("7. donner son numero du CNAM");
        int CNAM = sc.nextInt();
        return new Patient(CIN,nom,prenom,date,email,numTelephone,CNAM,new dossierMedical());




    }
    public static int saisirCINPatient() {
        Scanner sc = new Scanner(System.in);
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

        return CIN;
    }
    public static void afficherInfoPatient(int CIN) throws IOException {
        ObjectMapper mapper = new ObjectMapper();

        List<Patient> patients=new ArrayList<Patient>();
        File file = new File("C:\\Users\\SP\\Desktop\\GestionCentreRadiologie\\src\\app\\Resources\\Patient.json");
        String info =new String(Files.readAllBytes(Paths.get("C:\\Users\\SP\\Desktop\\GestionCentreRadiologie\\src\\app\\Resources\\Patient.json")));
        if (info.trim().isEmpty()) {
            System.out.println("il n'y a pas de patient");
        }
        else {
            patients = mapper.readValue(file, new TypeReference<List<Patient>>() {});
            Boolean test = false;
            for(Patient patient: patients) {

                if (patient.getCIN() == CIN ) {
                    test = true;
                    System.out.println("le nom de patient est : " + patient.getNom());
                    System.out.println("prenom  est : " + patient.getPrenom());
                    System.out.println("la date de naissance est : " +patient.getDateNaissance());
                    System.out.println("le telephone est : " + patient.getTelephone());
                    System.out.println("l'email est : " + patient.getEmail());
                    System.out.println("le numero CNRPS est : " + patient.getNumCNAM());

                    if (patient.getDossier()!=null) {
                        System.out.println("le patient a :");
                        List<Visit> visits = patient.getDossier().getVisits();
                        for (Visit visit: visits) {
                            System.out.println("*********************");
                            if (visit.getRendezVous() != null) {
                                System.out.println("un rendez-vous le "+visit.getRendezVous().getDateRdv()+" dans la salle numero "+visit.getRendezVous().getNum() );
                            }else System.out.println("pas de rendez-vous");
                            if (visit.getExamen() != null) {
                                System.out.println("un examen de :"+visit.getExamen().getTypeExamen());
                            }else System.out.println("pas de examen");
                        }
                        break;
                    }
                    else System.out.println("le dossier du patient est vide");
                }
            }
            if (! test){
                System.out.println("le patient n'existe pas");
            }
        }


    }
    public static void affiche(){
        System.out.println("patient enregistre");
    }
    public static String nouveauNom(){
        System.out.println("donner le nouveau nom: ");
        Scanner sc = new Scanner(System.in);
        String nom = sc.nextLine();
        return nom;
    }
}
