package app.Repository;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;

import app.Entities.Centre;

public class CentreRepository {
    public static void  enregistrerInfoCentre(Centre centre) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        File file=new File("C:\\Users\\SP\\Desktop\\GestionCentreRadiologie\\src\\app\\Resources\\Centre.json");
        try {
            mapper.writeValue(file,centre);
        }catch (Exception e){
            e.printStackTrace();

        }






    }

}
