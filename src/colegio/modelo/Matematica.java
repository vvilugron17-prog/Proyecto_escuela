package colegio.modelo;

// [REQUISITO: Package] [REQUISITO: Herencia] [REQUISITO: Persistencia]
public class Matematica extends Curso {

    private static final long serialVersionUID = 1L;

    private final int cantidadEvaluaciones;
    private final int cantidadTareas;

    public Matematica(String nombre, int horasSemanales, int cupoMaximo,
            int cantidadEvaluaciones, int cantidadTareas) {
        super(nombre, horasSemanales, cupoMaximo);

        validarCantidades(cantidadEvaluaciones, cantidadTareas);

        this.cantidadEvaluaciones = cantidadEvaluaciones;
        this.cantidadTareas = cantidadTareas;
    }

    @Override
    public int getCantidadEvaluaciones() {
        return cantidadEvaluaciones;
    }

    @Override
    public int getCantidadTareas() {
        return cantidadTareas;
    }

    @Override
    public String obtenerClasificacionCurso() {
        return "Matematicas";
    }
}
