package app.Repository;

import app.Entities.Ordonance;
import app.Entities.Patient;

import app.Entities.Visit;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class PatientRepository {
    public static void enregistrementInfoPatient(Patient patient) throws IOException {
        ObjectMapper mapper = new ObjectMapper();

        File file=new File("C:\\Users\\SP\\Desktop\\GestionCentreRadiologie\\src\\app\\Resources\\Patient.json");
        List<Patient> patients=new ArrayList<>();

        patients=mapper.readValue(file, new TypeReference<List<Patient>>(){});

        patients.add(patient);
        mapper.writeValue(file, patients);




    }
    public static void supprimerPatient(int CIN) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        File file=new File("C:\\Users\\SP\\Desktop\\GestionCentreRadiologie\\src\\app\\Resources\\Patient.json");
        List<Patient> patients=new ArrayList<>();

        patients=mapper.readValue(file, new TypeReference<List<Patient>>(){});
        Iterator<Patient> iterator=patients.iterator();
        while (iterator.hasNext()) {
            Patient p = iterator.next();
            if (p.getCIN() == CIN) {
                iterator.remove();
            }
        }
        mapper.writeValue(file, patients);
        System.out.println("Le patient avec le numéro de CIN " + CIN + " a été supprimée.");
    }
    public static void modif(int CIN,String NOM) throws IOException {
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
                p.setNom(NOM);

            }


        }
        mapper.writeValue(file, patients);

    }

}
