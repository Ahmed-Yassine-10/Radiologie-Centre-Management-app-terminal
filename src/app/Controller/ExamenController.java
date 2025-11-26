package app.Controller;

import app.Entities.Examen;
import app.Entities.Ordonance;
import app.Entities.Radiologue;
import app.IHM.*;
import app.Service.ExamenService;
import app.Service.RadiologueService;

import java.io.IOException;

public class ExamenController {
    ExamenService service = new ExamenService();
    RadiologueService radiologueService = new RadiologueService();
    public void init() throws IOException {
        int choix = ExamenUI.choixGestionExamen();
        switch (choix) {
            case 1 :
                int CIN = PatientUI.saisirCINPatient();
                Examen examen = ExamenUI.saisirInfoExamen();
                Radiologue radiologue = RadiologueUI.choixRadiologue();
                radiologueService.ajouterRadiologueAuPatient(CIN,radiologue);

                Boolean test=service.ajouterExamen( CIN,examen);
                ExamenUI.testAjoutExamen(test);
                break;

            case 2 :
                int CIN2 = PatientUI.saisirCINPatient();
                int id = OrdonanceUI.saisirIDOrdonance();
                service.supprimerExamen(CIN2, id);
                break;
            case 3 :
                int CIN4 = PatientUI.saisirCINPatient();
                int id1 = OrdonanceUI.saisirIDOrdonance();
                Examen examen1= ExamenUI.saisirInfoExamen();
                service.modifierExamen(CIN4, id1,examen1 );
                break;

            case 4 : {
                int CIN1 = PatientUI.saisirCINPatient();
                int id2 = OrdonanceUI.saisirIDOrdonance();
                ExamenUI.display(CIN1, id2);
                break;
            }
            case 5 :
                MainUI.quitter();
                break;
        }
    }
}
