package app.Entities;

public class Radiologue extends Employeur{
    private double salaire = 3000;
    public Radiologue(int CIN, String nom, String prenom, String dateNaissance, String email, int telephone,int numCNRPS){
        super(CIN,nom,prenom,dateNaissance,email,telephone,numCNRPS);

    }
    public Radiologue(){}
    public double getSalaire() {
        return salaire;
    }
    public void setSalaire(double salaire) {
        this.salaire = salaire;
    }

}
