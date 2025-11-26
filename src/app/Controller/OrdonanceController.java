package app.Controller;

import app.Entities.Ordonance;
import app.IHM.AdminUI;
import app.IHM.MainUI;
import app.IHM.OrdonanceUI;
import app.IHM.PatientUI;
import app.Repository.OrdonanceRepository;
import app.Service.OrdonanceService;

import java.io.IOException;

public class OrdonanceController {
    OrdonanceService service = new OrdonanceService();

    public void init() throws IOException {
        int choix = OrdonanceUI.choixGestionOrdonance();
        switch (choix) {
            case 1:
                int CIN = PatientUI.saisirCINPatient();
                Ordonance o = OrdonanceUI.saisirInfoOrdonance();
                Boolean test=service.ajouterOrdonance(CIN, o);
                OrdonanceUI.testAjouterOrdonance(test);
                MainUI.continuer();
                break;

            case 2:
                int CIN2 = PatientUI.saisirCINPatient();
                int id = OrdonanceUI.saisirIDOrdonance();
                service.supprimerOrdonance(CIN2, id);
                MainUI.continuer();
                break;
            case 3:
                int CIN4 = PatientUI.saisirCINPatient();
                int id1 = OrdonanceUI.saisirIDOrdonance();
                int newID = OrdonanceUI.saisirNewID();
                service.modifierIDOrdonance(CIN4, id1, newID);
                MainUI.continuer();
                break;

            case 4: {
                int CIN1 = PatientUI.saisirCINPatient();
                int id2 = OrdonanceUI.saisirIDOrdonance();
                OrdonanceUI.display(CIN1, id2);
                MainUI.continuer();
                break;
            }
            case 5: {
                MainUI.quitter();
            }
            default:
                MainUI.invalide();

        }
    }
}
