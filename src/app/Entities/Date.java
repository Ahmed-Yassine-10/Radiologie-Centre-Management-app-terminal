package app.Entities;

public class Date {
    private String jour;
    private String heure;
    public Date(String jour, String heure) {
        this.jour = jour;
        this.heure = heure;
    }

    public String getJour() {
        return jour;
    }
    public void setJour(String jour) {
        this.jour = jour;
    }
    public String getHeure() {
        return heure;
    }
    public void setHeure(String heure) {
        this.heure = heure;
    }

}
