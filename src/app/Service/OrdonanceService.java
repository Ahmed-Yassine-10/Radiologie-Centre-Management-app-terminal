package app.Service;

import app.Entities.Ordonance;
import app.IHM.OrdonanceUI;
import app.Repository.OrdonanceRepository;

import java.io.IOException;

public class OrdonanceService {
    public Boolean ajouterOrdonance(int CIN, Ordonance ordonance) throws IOException {
        return OrdonanceRepository.enregistrementInfoOrdonance(CIN,ordonance);
    }
    public void supprimerOrdonance(int CIN,int id) throws IOException {
        OrdonanceRepository.deleteOrdonance(CIN,id);
    }
    public void modifierIDOrdonance(int CIN,int id,int newID) throws IOException {
        OrdonanceRepository.modifIDOrdonance(CIN,id,newID);
    }
}
