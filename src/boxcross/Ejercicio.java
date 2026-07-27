package boxcross;

public class Ejercicio {

    private int id;
    private String nombre;
    private String categoria;
    private String equipo;
    private boolean activo;

    public Ejercicio(int id,
                     String nombre,
                     String categoria,
                     String equipo,
                     boolean activo) {

        this.id = id;
        this.nombre = nombre;
        this.categoria = categoria;
        this.equipo = equipo;
        this.activo = activo;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getEquipo() {
        return equipo;
    }

    public boolean isActivo() {
        return activo;
    }

}