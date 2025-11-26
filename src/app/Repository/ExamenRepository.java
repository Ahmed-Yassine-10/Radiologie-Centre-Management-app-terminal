package app.Repository;

import app.Entities.*;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ExamenRepository {
    public static Boolean enregistrementInfoExamen(int CIN, Examen examen) throws IOException {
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
                    if(visits.get(visits.size()-1).getExamen()==null) {
                        visits.get(visits.size()-1).setExamen(examen);
                        test = true;
                    }
                    else {
                        Visit v = new Visit();
                        v.setExamen(examen);
                        visits.add(v);
                        dossierMedical d = new dossierMedical();
                        d.setVisits(visits);
                        p.setDossier(d);
                        test = true;
                    }
                } else {

                    List<Visit> visits = new ArrayList<Visit>();
                    Visit v = new Visit();
                    v.setExamen(examen);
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
    public static void deleteExamen(int CIN, int idOrdonance) throws IOException {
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
                        v.setExamen(null);


                    }


                }

            }


        }

        mapper.writeValue(file, patients);


    }
    public static void modifExamen(int CIN, int idOrdonance,Examen examen) throws IOException {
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
                        v.setExamen(examen);


                    }


                }

            }


        }
        mapper.writeValue(file, patients);



    }

}
