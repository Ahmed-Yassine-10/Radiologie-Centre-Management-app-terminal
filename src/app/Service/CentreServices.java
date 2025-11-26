package app.Service;
import app.Entities.Centre;
import app.Repository.CentreRepository;

import java.io.IOException;

public class CentreServices {
    public void enregistrerCentre(Centre centre) throws IOException {
        CentreRepository.enregistrerInfoCentre(centre);


    }
}
