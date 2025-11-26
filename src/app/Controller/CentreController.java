package app.Controller;

import app.Entities.Centre;
import app.IHM.CentreUI;
import app.Service.CentreServices;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class CentreController {
    CentreServices centre = new CentreServices();


    public void initCentre() throws IOException {
        String info =new String(Files.readAllBytes(Paths.get("C:\\Users\\SP\\Desktop\\GestionCentreRadiologie\\src\\app\\Resources\\Centre.json")));
        if (info.trim().isEmpty()) {
            Centre centreInfo = CentreUI.saisirInfosCentre();
            centre.enregistrerCentre(centreInfo);
        }
    }
}
