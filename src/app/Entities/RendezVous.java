package app.Entities;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RendezVous {
    private int num;
    private String dateRdv;

    public RendezVous(int num, String dateRdv) {
        this.num = num;
        this.dateRdv = dateRdv;
    }
    public RendezVous() {
    }

    public int getNum() {
        return num;
    }

    public String getDateRdv() {
        return dateRdv;
    }
    public void setDateRdv(String dateRdv) {
        this.dateRdv = dateRdv;
    }
    public void setNum(int num) {
        this.num = num;
    }

}

