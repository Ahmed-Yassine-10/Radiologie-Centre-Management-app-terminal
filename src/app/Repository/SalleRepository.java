package app.Repository;
import app.Entities.Salle;
import app.Entities.Technicien;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class SalleRepository {
    public static void  enregistrerInfoSalle(Salle salle) throws IOException {
        ObjectMapper mapper = new ObjectMapper();

        File file=new File("C:\\Users\\SP\\Desktop\\GestionCentreRadiologie\\src\\app\\Resources\\Salles.json");
        List<Salle> salles=new ArrayList<>();
        File file1=new File("C:\\Users\\SP\\Desktop\\GestionCentreRadiologie\\src\\app\\Resources\\Technicien.json");
        List<Technicien> techniciens=new ArrayList<>();

        salles=mapper.readValue(file, new TypeReference<List<Salle>>(){});

        salles.add(salle);
        techniciens.add(salle.getTechnicien());
        mapper.writeValue(file, salles);
        mapper.writeValue(file1, techniciens);



    }
    public static void supprimerSalle(int num) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        File file=new File("C:\\Users\\SP\\Desktop\\GestionCentreRadiologie\\src\\app\\Resources\\Salles.json");
        List<Salle> salles=new ArrayList<>();

        salles=mapper.readValue(file, new TypeReference<List<Salle>>(){});
        Iterator<Salle> iterator=salles.iterator();
        while (iterator.hasNext()) {
            Salle s = iterator.next();
            if (s.getNum() == num) {
                iterator.remove();
            }
        }
        mapper.writeValue(file, salles);


    }
}
