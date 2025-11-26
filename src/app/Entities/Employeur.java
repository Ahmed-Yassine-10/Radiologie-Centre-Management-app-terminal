package app.Entities;

public class Employeur extends Person {
    private int numCNRPS;
    public Employeur(int CIN, String nom, String prenom, String dateNaissance, String email, int telephone,int numCNRPS) {
        super(CIN,nom,prenom,dateNaissance,email,telephone);
        this.numCNRPS=numCNRPS;

    }
    public Employeur() {}
    public int getNumCNRS() {
        return numCNRPS;
    }

    public void setNumCNRS(int numCNRS) {
        this.numCNRPS=numCNRPS;
    }


}
