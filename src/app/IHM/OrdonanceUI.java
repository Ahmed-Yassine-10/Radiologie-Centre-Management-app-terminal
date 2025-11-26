package app.IHM;


import app.Entities.Ordonance;
import app.Entities.Patient;
import app.Entities.TypeExamen;
import app.Entities.Visit;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class OrdonanceUI {
    public static Ordonance saisirInfoOrdonance() {
        Scanner sc = new Scanner(System.in);
        System.out.println("**** Veuillez saisir les informations de l'ordonance **** ");
        System.out.println("donner l ID de l'ordonance : ");
        int id = sc.nextInt();
        System.out.println("4. donner la date de l'ordonance");
        String date = sc.next();
        while (!date.matches("\\d{2}/\\d{2}/\\d{4}")) {
            System.out.println(" date invalide");
            System.out.println("4. donner la date de l'ordonance");
            date = sc.next();
        }
        return new Ordonance(id, null, date);
    }

    public static int saisirIDOrdonance() {
        Scanner sc = new Scanner(System.in);
        System.out.println("donner l'ID de l'ordonance : ");
        int id = sc.nextInt();
        return id;
    }

    public static void display(int CIN, int idOrdonance) throws IOException {

        ObjectMapper mapper = new ObjectMapper();

        File file = new File("C:\\Users\\SP\\Desktop\\GestionCentreRadiologie\\src\\app\\Resources\\Patient.json");
        List<Patient> patients = new ArrayList<>();

        patients = mapper.readValue(file, new TypeReference<List<Patient>>() {});
        Iterator<Patient> iterator = patients.iterator();
        Boolean test = false;
        while (iterator.hasNext() && !test) {
            Patient p = iterator.next();
            if (p.getCIN() == CIN) {
                Iterator<Visit> iterat = p.getDossier().getVisits().iterator();
                while (iterat.hasNext()) {
                    Visit v = iterat.next();
                    if (v.getOrdonance().getIdOrdonance() == idOrdonance) {
                        test = true;
                        System.out.println("l' ID de l'ordonance est " + v.getOrdonance().getIdOrdonance());
                        System.out.println("sa date est " + v.getOrdonance().getDateOrdonance());
                    }
                }
            }
        }if (test==false) {
            System.out.println("L'ordonance d' ID "+idOrdonance+ " n'existe pas !");
        }
    }
    public static int saisirNewID(){
        Scanner sc = new Scanner(System.in);
        System.out.println("donner le nouveau ID de l'ordonance : ");
        int id = sc.nextInt();
        return id;

    }
    public static int choixGestionOrdonance() {
        Scanner sc = new Scanner(System.in);
        int choix = 0;
        do {
            System.out.println("***** Veuillez choisir une option *****");
            System.out.println("1. Ajouter une ordonance");
            System.out.println("2. Retirer une ordonance");
            System.out.println("3. modifier une ordonance");
            System.out.println("4. affichier une ordonance");
            System.out.println();
            System.out.println("                   5. Retour");
            choix = sc.nextInt();
        } while (choix < 1 || choix > 5);


        return choix;
    }
    public static void testAjouterOrdonance(Boolean test) throws IOException {
        if (test) {
            System.out.println("ordonance ajoute");
        }else System.out.println("ordonance non ajout");
    }

}
