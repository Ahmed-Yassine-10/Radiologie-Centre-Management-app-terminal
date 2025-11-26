package app.Entities;

public class Patient extends Person {
    private  int numCNAM;
    private dossierMedical dossier;
    public Patient() {}

    public Patient(int CIN, String nom, String prenom, String dateNaissance, String email, int telephone, int numCNAM, dossierMedical dossier) {
        super(CIN, nom, prenom, dateNaissance, email, telephone);
        this.numCNAM = numCNAM;
        this.dossier = dossier;
    }
    public int getNumCNAM() {
        return numCNAM;
    }
    public void setNumCNAM(int numCNAM) {
        this.numCNAM = numCNAM;
    }
    public dossierMedical getDossier() {
        return dossier;
    }
    public void setDossier(dossierMedical dossier) {
        this.dossier = dossier;
    }


}
