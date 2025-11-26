package app.IHM;

import app.Entities.Patient;
import app.Entities.RendezVous;
import app.Entities.Salle;
import app.Entities.Visit;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.*;

public class RendezVousUI {
    public static RendezVous saisirInfoRendezVous() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        File file = new File("C:\\Users\\SP\\Desktop\\GestionCentreRadiologie\\src\\app\\Resources\\Salles.json");
        List<Salle> salles = mapper.readValue(file, new TypeReference<List<Salle>>() {
        });

        Scanner scanner = new Scanner(System.in);

        Salle salleChoisie = null;


        while (salleChoisie == null) {
            System.out.println("Salles disponibles :");
            for (Salle salle : salles) {
                System.out.println("Salle " + salle.getNum());
            }

            System.out.print("Entrez le numéro de la salle : ");
            int numeroSalle = scanner.nextInt();
            scanner.nextLine();

            for (Salle salle : salles) {
                if (salle.getNum() == numeroSalle) {
                    salleChoisie = salle;
                    break;
                }
            }
            if (salleChoisie == null) {
                System.out.println("Salle non trouvée.");
            }

            if (salleChoisie == null) {
                System.out.println("Numéro de salle invalide. Veuillez réessayer.");
            }
        }

        List<String> disponibilites = obtenirDisponibilites();
        System.out.println("Créneaux horaires disponibles cette semaine :");
        for (String date : disponibilites) {
            if (salleChoisie.estDisponible(date)) {
                System.out.println(date);
            }
        }

        String dateRendezVous = "";
        while (!estDateValide(dateRendezVous)) {
            System.out.print("Veuillez saisir la date du rendez-vous (format: yyyy-MM-dd HH:mm) : ");
            dateRendezVous = scanner.nextLine();
            if (!estDateValide(dateRendezVous)) {
                System.out.println("Format de date invalide, veuillez réessayer.");
            }
        }

        if (salleChoisie.estDisponible(dateRendezVous)) {

            RendezVous rendezVous = new RendezVous(salleChoisie.getNum(), dateRendezVous);
            System.out.println("Rendez-vous ajouté : Salle " + rendezVous.getNum() + " à " + rendezVous.getDateRdv());
            return rendezVous;
        } else {
            System.out.println("Désolé, ce créneau est déjà réservé.");
            return null;
        }
    }

    // Fonction implimenté a l'aide de l AI
    private static List<String> obtenirDisponibilites() {
        List<String> disponibilites = new ArrayList<>();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");

        Calendar calendar = Calendar.getInstance();
        for (int day = 0; day < 7; day++) {
            for (int hour = 9; hour < 18; hour++) {
                calendar.set(Calendar.HOUR_OF_DAY, hour);
                calendar.set(Calendar.MINUTE, 0);
                disponibilites.add(dateFormat.format(calendar.getTime()));
            }
            calendar.add(Calendar.DATE, 1);
        }
        return disponibilites;
    }


    public static boolean estDateValide(String dateRdv) {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        try {
            format.setLenient(false);
            format.parse(dateRdv);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static int choixGestionRendezVous() throws IOException {
        Scanner sc = new Scanner(System.in);
        int choix = 0;
        do {
            System.out.println("***** Veuillez choisir une option *****");
            System.out.println("1. Ajouter un rendez-vous ");
            System.out.println("2. annuler le dernier rendez-vous ");
            System.out.println("3. modifier un rendez-vous ");
            System.out.println("4. affichier les rendez-vous de ce jour");
            System.out.println();
            System.out.println("                   5. Retour");
            choix = sc.nextInt();
        } while (choix < 1 || choix > 5);


        return choix;
    }

    public static void afficherRendezVous(int CIN) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        List<Patient> patients = new ArrayList<>();
        File file1 = new File("C:\\Users\\SP\\Desktop\\GestionCentreRadiologie\\src\\app\\Resources\\Patient.json");

        patients = mapper.readValue(file1, new TypeReference<List<Patient>>() {
        });
        for (Patient p : patients) {
            if (p.getCIN() == CIN) {
                if (p.getDossier().getVisits() != null) {
                    List<Visit> visits = p.getDossier().getVisits();
                    RendezVous R = visits.get(visits.size() - 1).getRendezVous();
                    if (R != null) {
                        System.out.println("le patient a un rendez-vous le " + R.getDateRdv() + " dans la salle " + R.getNum());
                    }else System.out.println("le patient n'a pas  de rendez-vous ");
                }else System.out.println("le patient n'a pas  de rendez-vous ");

            }
        }
    }
}
