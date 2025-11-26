package app.Service;

import app.Entities.Examen;
import app.Entities.Ordonance;
import app.IHM.OrdonanceUI;
import app.Repository.ExamenRepository;
import app.Repository.OrdonanceRepository;

import java.io.IOException;

public class ExamenService {
    public Boolean ajouterExamen(int CIN, Examen examen) throws IOException {
        return ExamenRepository.enregistrementInfoExamen(CIN,examen);
    }


    public void supprimerExamen(int CIN,int id) throws IOException {
        ExamenRepository.deleteExamen(CIN,id);
    }
    public void modifierExamen(int CIN,int id,Examen examen) throws IOException {
        ExamenRepository.modifExamen(CIN,id,examen);
    }
}
