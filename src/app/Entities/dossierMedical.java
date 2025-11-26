package app.Entities;

import java.util.List;

public class dossierMedical {
    List<Visit> visits;
    public dossierMedical() {}

    public List<Visit> getVisits() {
        return visits;
    }
    public void setVisits(List<Visit> visits) {
        this.visits = visits;
    }
}

