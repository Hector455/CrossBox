package boxcross;

public class Movimiento {

    private String nombre;
    private String unidad;
    private int cantidad;
    private String tipo;

    public Movimiento(String nombre,
                      String unidad,
                      int cantidad,
                      String tipo) {

        this.nombre = nombre;
        this.unidad = unidad;
        this.cantidad = cantidad;
        this.tipo = tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getUnidad() {
        return unidad;
    }

    public int getCantidad() {
        return cantidad;
    }

    public String getTipo() {
        return tipo;
    }

}