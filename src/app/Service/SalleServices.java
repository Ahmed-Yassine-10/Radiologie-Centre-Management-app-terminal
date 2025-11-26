package app.Service;

import app.Entities.Salle;
import app.Repository.SalleRepository;

import java.io.IOException;

public class SalleServices {
    public void addSalle(Salle salle) throws IOException {
        SalleRepository.enregistrerInfoSalle(salle);

    }
    public void deleteSalle(int num) throws IOException {
        SalleRepository.supprimerSalle(num);
    }
}
