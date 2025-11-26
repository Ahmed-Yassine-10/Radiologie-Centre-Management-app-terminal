package app.Entities;

public class Person {
    protected int CIN;
    protected String nom;
    protected String prenom;
    protected String dateNaissance;
    protected String email;
    protected int telephone;
    public Person() {}
    public Person(int CIN, String nom, String prenom, String dateNaissance, String email, int telephone) {
        this.CIN = CIN;
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
        this.email = email;
        this.telephone = telephone;

    }
    public int getCIN() {
        return CIN;

    }
    public void setCIN(int CIN) {
        this.CIN = CIN;
    }
    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public String getPrenom() {
        return prenom;
    }
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
    public String getDateNaissance() {
        return dateNaissance;
    }
    public void setDateNaissance(String dateNaissance) {
        this.dateNaissance = dateNaissance;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public int getTelephone() {
        return telephone;
    }
    public void setTelephone(int telephone) {
        this.telephone = telephone;
    }


}
