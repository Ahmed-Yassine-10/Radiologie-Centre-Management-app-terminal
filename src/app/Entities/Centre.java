package app.Entities;

public class Centre {
    private String nom;
    private String adresse;
    private int numTelephone;
    private String email;
    private int numLicence;


    public Centre(String nom, String adresse, int numTelephone, String email, int numLicence) {
        this.nom = nom;
        this.adresse = adresse;
        this.numTelephone = numTelephone;
        this.email = email;
        this.numLicence = numLicence;
    }
    public Centre(){}

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public int getNumTelephone() {
        return numTelephone;
    }

    public void setNumTelephone(int numTelephone) {
        this.numTelephone = numTelephone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getNumLicence() {
        return numLicence;
    }

    public void setNumLicence(int numLicence) {
        this.numLicence = numLicence;
    }


}
