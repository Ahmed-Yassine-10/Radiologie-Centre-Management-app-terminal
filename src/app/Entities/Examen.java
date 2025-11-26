package app.Entities;

public class Examen {
    private TypeExamen typeExamen;
    public Examen() {}
    public Examen(TypeExamen typeExamen) {
        this.typeExamen = typeExamen;
    }


    public TypeExamen getTypeExamen() {
        return typeExamen;
    }
    public void setTypeExamen(TypeExamen typeExamen) {
        this.typeExamen = typeExamen;
    }




}
