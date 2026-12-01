package colegio.modelo;

import colegio.interfaces.Identificable;
import java.util.ArrayList;

// [REQUISITO: Package] [REQUISITO: Herencia] [REQUISITO: Interface] [REQUISITO: Persistencia]
public class Profesor extends Persona implements Identificable {

    private static final long serialVersionUID = 1L;

    // [REQUISITO: Static y Final]
    private static int contadorId = 1;

    private final String id;
    private String especialidad;

    public Profesor(String nombre, String apellido, String genero, String nacionalidad, String especialidad) {
        super(nombre, apellido, genero, nacionalidad);
        this.id = "P" + contadorId++;
        this.especialidad = especialidad.trim();
    }

    public static void sincronizarContadorId(ArrayList<Profesor> profesores) {
        if(profesores != null){
            int idMaximo = 0;
            for(int i = 0; i < profesores.size(); i++){
                String profesor = profesores.get(i).obtenerId();
                String soloNumero = profesor.replaceAll("\\D+", ""); //Elimina todos los carácteres menos los que son números
                int idProfesor = Integer.parseInt(soloNumero); //Transformo el número de ID tipo String a int
                
                if(idProfesor > idMaximo){
                    idMaximo = idProfesor;
                }
             
            }
            contadorId = idMaximo + 1;
        }  
    }


    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad.trim();
    }

    @Override
    public void mostrarInformacion() {
        System.out.println(id + " / " + nombre + " " + apellido + " / " + especialidad);
    }

    @Override
    public String obtenerId() {
        return id;
    }
}
