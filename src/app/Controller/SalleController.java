package app.Controller;

import app.Entities.Salle;
import app.IHM.MainUI;
import app.IHM.SalleUI;
import app.Service.SalleServices;

import java.io.IOException;


public class SalleController {
    private final SalleServices service;

    public SalleController() {
        service = new SalleServices();
    }

    public void init() throws IOException {
        int choix = SalleUI.choixGestionSalle();
        switch (choix) {
            case 1 :
                Salle salle = SalleUI.saisirInfoSalle();
                service.addSalle(salle);
                SalleUI.affiche();
                MainUI.continuer();
                break;

            case 2 :

                int num1 =SalleUI.saisirNumSalle();
                service.deleteSalle(num1);
                MainUI.continuer();
                break;
            case 3 :
                int num2 =SalleUI.saisirNumSalle();
                service.deleteSalle(num2);
                Salle salle1 = SalleUI.saisirInfoSalle();
                service.addSalle(salle1);
                MainUI.continuer();
                break;

            case 4 : {
                int num3 = SalleUI.saisirNumSalle();
                SalleUI.afficherInfoSalle(num3);
                MainUI.continuer();
                break;
            }
            case 5 :
                MainUI.quitter();
                break;
            default:
                MainUI.invalide();
        }
    }
}
