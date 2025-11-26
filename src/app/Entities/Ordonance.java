package app.Entities;

public class Ordonance {
    private int idOrdonance;
    private Medecin medecinPerspicteur;
    private String dateOrdonance;

    public Ordonance() {}
    public void setIdOrdonance(int idOrdonance) {
        this.idOrdonance = idOrdonance;
    }
    public int getIdOrdonance() {
        return idOrdonance;
    }
    public Medecin getMedecinPerspicteur() {
        return medecinPerspicteur;
    }
    public String getDateOrdonance() {
        return dateOrdonance;
    }

    public void setDateOrdonance(String dateOrdonance) {
        this.dateOrdonance = dateOrdonance;
    }

    public void setMedecinPerspicteur(Medecin medecinPerspicteur) {
        this.medecinPerspicteur = medecinPerspicteur;
    }
    public Ordonance(int idOrdonance,Medecin medecinPerspicteur, String dateOrdonance) {
        this.idOrdonance = idOrdonance;
        this.dateOrdonance = dateOrdonance;

        this.medecinPerspicteur = medecinPerspicteur;

    }
}
