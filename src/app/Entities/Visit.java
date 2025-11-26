package app.Entities;

public class Visit {

    private Examen examen;
    private RendezVous rendezVous;
    private Ordonance ordonance;
    private Radiologue radiologue;
    public Visit() {

    }
    public Visit(Examen examen,RendezVous rendezVous, Ordonance ordonance, Radiologue radiologue) {

    }
    public Examen getExamen() {
        return examen;
    }
    public void setExamen(Examen examen) {
        this.examen = examen;
    }
    public RendezVous getRendezVous() {
        return rendezVous;
    }
    public void setRendezVous(RendezVous rendezVous) {
        this.rendezVous = rendezVous;
    }
    public Ordonance getOrdonance() {
        return ordonance;
    }
    public void setOrdonance(Ordonance ordonance) {
        this.ordonance = ordonance;
    }
    public Radiologue getRadiologue() {
        return radiologue;
    }
    public void setRadiologue(Radiologue radiologue) {
        this.radiologue = radiologue;
    }



}
