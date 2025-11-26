package app.Repository;

import app.Entities.Ordonance;
import app.Entities.Patient;
import app.Entities.Visit;
import app.Entities.dossierMedical;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class OrdonanceRepository {
    public static Boolean enregistrementInfoOrdonance(int CIN, Ordonance ordonance) throws IOException {
        ObjectMapper mapper = new ObjectMapper();

        File file = new File("C:\\Users\\SP\\Desktop\\GestionCentreRadiologie\\src\\app\\Resources\\Patient.json");
        List<Patient> patients = new ArrayList<>();

        patients = mapper.readValue(file, new TypeReference<List<Patient>>() {});
        Iterator<Patient> iterator = patients.iterator();
        Boolean test = false;
        while (iterator.hasNext()) {
            Patient p = iterator.next();
            if (p.getCIN() == CIN) {
                if (p.getDossier().getVisits()!=null) {
                    List<Visit> visits = p.getDossier().getVisits();
                    if(visits.get(visits.size()-1).getOrdonance()==null) {
                        visits.get(visits.size()-1).setOrdonance(ordonance);
                        test = true;
                    }
                    else {
                        Visit v = new Visit();
                        v.setOrdonance(ordonance);
                        visits.add(v);
                        dossierMedical d = new dossierMedical();
                        d.setVisits(visits);
                        p.setDossier(d);
                        test = true;
                    }
                } else {

                    List<Visit> visits = new ArrayList<Visit>();
                    Visit v = new Visit();
                    v.setOrdonance(ordonance);
                    visits.add(v);
                    dossierMedical d = new dossierMedical();
                    d.setVisits(visits);
                    p.setDossier(d);
                    test = true;


                }
            }
        }
        mapper.writeValue(file, patients);
        return test;
    }


    public static void deleteOrdonance(int CIN, int idOrdonance) throws IOException {
        ObjectMapper mapper = new ObjectMapper();

        File file = new File("C:\\Users\\SP\\Desktop\\GestionCentreRadiologie\\src\\app\\Resources\\Patient.json");
        List<Patient> patients = new ArrayList<>();

        patients = mapper.readValue(file, new TypeReference<List<Patient>>() {
        });
        Iterator<Patient> iterator = patients.iterator();
        boolean test = false;
        while (iterator.hasNext()) {
            Patient p = iterator.next();
            if (p.getCIN() == CIN) {
                Iterator<Visit> iterat = p.getDossier().getVisits().iterator();
                test = false;
                while (iterat.hasNext() && !test) {
                    Visit v = iterat.next();
                    if (v.getOrdonance().getIdOrdonance() == idOrdonance) {
                        test = true;
                        v.setOrdonance(null);

                    }
                }
            }
        }
        mapper.writeValue(file, patients);
        if (test == false) {

        }
    }
    public static void modifIDOrdonance(int CIN, int idOrdonance,int newID) throws IOException {
        ObjectMapper mapper = new ObjectMapper();

        File file = new File("C:\\Users\\SP\\Desktop\\GestionCentreRadiologie\\src\\app\\Resources\\Patient.json");
        List<Patient> patients = new ArrayList<>();

        patients = mapper.readValue(file, new TypeReference<List<Patient>>() {
        });
        Iterator<Patient> iterator = patients.iterator();
        boolean test = false;
        while (iterator.hasNext()) {
            Patient p = iterator.next();
            if (p.getCIN() == CIN) {
                Iterator<Visit> iterat = p.getDossier().getVisits().iterator();
                test = false;
                while (iterat.hasNext() && !test) {
                    Visit v = iterat.next();
                    if (v.getOrdonance().getIdOrdonance() == idOrdonance) {
                        test = true;
                        Ordonance o= new Ordonance();
                        o.setIdOrdonance(newID);
                        v.setOrdonance(o);


                    }


                }

            }


        }
        mapper.writeValue(file, patients);



    }


}
