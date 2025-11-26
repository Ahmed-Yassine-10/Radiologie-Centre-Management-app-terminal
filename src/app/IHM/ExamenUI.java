package app.IHM;

import app.Entities.Examen;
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

public class ExamenUI {
    public static Examen saisirInfoExamen() {
        Scanner sc = new Scanner(System.in);
        TypeExamen typeExamen = null;

        do {
            System.out.println("Donner le type d'examen (RADIOGRAPHIE, ECHOGRAPHIE, MAMMOGRAPHIE, DOPPLER, SCANNER, IRM):");
            String input = sc.next().toUpperCase();
            try {
                typeExamen = TypeExamen.valueOf(input);
            } catch (IllegalArgumentException e) {
                System.out.println("Type d'examen invalide. Veuillez réessayer.");
            }
        } while (typeExamen == null);

        return new Examen(typeExamen);
    }
    public static int choixGestionExamen() {
        Scanner sc = new Scanner(System.in);
        int choix = 0;
        do {
            System.out.println("***** Veuillez choisir une option *****");
            System.out.println("1. Ajouter un examen");
            System.out.println("2. Retirer un examen");
            System.out.println("3. modifier un examen");
            System.out.println("4. affichier un examen");
            System.out.println();
            System.out.println("                   5. Retour");
            choix = sc.nextInt();
        } while (choix < 1 || choix > 5);


        return choix;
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
                        if (v.getExamen()!=null)
                            System.out.println("le type d' examen est  " + v.getExamen().getTypeExamen());
                        else System.out.println("pas d examen");

                    }
                }
            }
        }if (test==false) {
            System.out.println("L'ordonance d' ID "+idOrdonance+ " n'existe pas !");
        }
    }
    public static void testAjoutExamen(Boolean test) throws IOException {
        if (test) {
            System.out.println("examen ajoute");
        }else System.out.println("examen non ajoute");
    }

}
