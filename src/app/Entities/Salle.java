package app.Entities;


import java.time.LocalDateTime;
import java.util.List;

public class Salle {
    private int num;
    private List<String> datesRendezVous;
    private Technicien technicien;
    public Salle(int num, List<String> datesRendezVous, Technicien technicien) {
        this.num = num;
        this.datesRendezVous = datesRendezVous;
        this.technicien = technicien;
    }
    public Salle() {}
    public int getNum() {
        return num;
    }
    public void setNum(int num) {
        this.num = num;
    }
    public List<String> getDatesRendezVous() {
        return datesRendezVous;
    }
    public void setDatesRendezVous(List<String> datesRendezVous) {
        this.datesRendezVous = datesRendezVous;
    }
    public void ajouterRendezVous(String date) {
        datesRendezVous.add(date);
    }
    public Technicien getTechnicien() {
        return technicien;
    }
    public void setTechnicien(Technicien technicien) {
        this.technicien = technicien;
    }


    public boolean estDisponible(String date) {
        for (String rdv : datesRendezVous) {
            if (rdv.equals(date)) {
                return false; // Le créneau est déjà réservé
            }
        }
        return true; // Créneau disponible
    }
}
