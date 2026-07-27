package boxcross;

import java.util.ArrayList;

public class WOD {

    private String nombre;

    private ArrayList<WODBloque> bloques;

    public WOD() {

        bloques = new ArrayList<>();

    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<WODBloque> getBloques() {
        return bloques;
    }

}