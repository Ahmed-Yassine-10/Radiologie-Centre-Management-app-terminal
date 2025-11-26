package app.Service;

import app.Entities.Ordonance;
import app.Entities.Patient;
import app.IHM.OrdonanceUI;
import app.Repository.OrdonanceRepository;
import app.Repository.PatientRepository;

import java.io.IOException;

public class PatientService {
    public void add(Patient p) throws IOException {
        PatientRepository.enregistrementInfoPatient(p);
    }
    public void delete(int CIN) throws IOException {
        PatientRepository.supprimerPatient(CIN);
    }
    public void MODIF(int CIN,String nom) throws IOException {
        PatientRepository.modif(CIN, nom);
    }


}
