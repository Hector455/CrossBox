package boxcross;

import java.util.ArrayList;

public class WODBloque {

    private String seccion;      // Warm Up, Strength, Conditioning

    private String modalidad;    // AMRAP, EMOM, For Time, Rounds...

    private String titulo;       // Opcional

    private int rondas;

    private int minutos;

    private ArrayList<Movimiento> movimientos;

    public WODBloque(){

        movimientos = new ArrayList<>();

    }

    public ArrayList<Movimiento> getMovimientos(){

        return movimientos;

    }

}
