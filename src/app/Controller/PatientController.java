package app.Controller;

import app.Entities.Ordonance;
import app.Entities.Patient;
import app.IHM.MainUI;
import app.IHM.OrdonanceUI;
import app.IHM.PatientUI;
import app.Service.PatientService;

import java.io.IOException;

public class PatientController {
    PatientService service = new PatientService();
    public void init() throws IOException {
        int choix = PatientUI.choixGestionPatient();
        switch (choix) {

            case 1 :
                Patient P = PatientUI.saisirInfoPatient();
                service.add(P);
                PatientUI.affiche();
                MainUI.continuer();
                break;

            case 2 :

                int num1 =PatientUI.saisirCINPatient();
                service.delete(num1);
                MainUI.continuer();
                break;
            case 3 :
                int CIN3=PatientUI.saisirCINPatient();
                String s=PatientUI.nouveauNom();
                service.MODIF(CIN3,s);
                MainUI.continuer();
                break;

            case 4 : {
                int num2 = PatientUI.saisirCINPatient();
                PatientUI.afficherInfoPatient(num2);
                MainUI.continuer();
                break;
            }
            case 5 :{
                MainUI.quitter();
                break;
            }
            default :
                MainUI.invalide();

        }
    }



}
