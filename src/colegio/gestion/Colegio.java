package colegio.gestion;

import colegio.enums.TipoOperacion;
import colegio.interfaces.Identificable;
import colegio.modelo.Alumno;
import colegio.modelo.Curso;
import colegio.modelo.Operacion;
import colegio.modelo.Profesor;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Locale;

// [REQUISITO: Package]
public class Colegio implements Serializable {


    // [REQUISITO: Static y Final]
    private static final long serialVersionUID = 1L;
    private static final String NOMBRE_COLEGIO = "Liceo Bicentenario Zapallar de Curico";
    // [REQUISITO: Persistencia]
    private static final String ARCHIVO_DATOS = "colegio_datos.dat";

    // [REQUISITO: Colecciones]
    private final HashMap<String, Alumno> alumnosPorId = new HashMap<>();
    private final HashMap<String, Profesor> profesoresPorId = new HashMap<>();
    private final HashMap<String, Curso> cursosPorId = new HashMap<>();

    private final ArrayList<Operacion> historial = new ArrayList<>();

    public String getNombreColegio() {
        return NOMBRE_COLEGIO;
    }

    // Los HashMap no guardan orden: las listas se entregan ordenadas por el número del ID
    // para que las tablas y listas desplegables siempre se vean igual (A2 antes que A10).
    public ArrayList<Alumno> getAlumnos() {
        ArrayList<Alumno> lista = new ArrayList<>(alumnosPorId.values());
        Collections.sort(lista, new ComparadorPorId());
        return lista;
    }

    public ArrayList<Profesor> getProfesores() {
        ArrayList<Profesor> lista = new ArrayList<>(profesoresPorId.values());
        Collections.sort(lista, new ComparadorPorId());
        return lista;
    }

    public ArrayList<Curso> getCursos() {
        ArrayList<Curso> lista = new ArrayList<>(cursosPorId.values());
        Collections.sort(lista, new ComparadorPorId());
        return lista;
    }

    public ArrayList<Operacion> getHistorial() {
        return new ArrayList<>(historial);
    }

    public void agregarAlumno(Alumno alumno) {
        if (alumno == null) {
            throw new IllegalArgumentException("El alumno no puede ser nulo.");
        }

        String id = normalizarId(alumno.obtenerId());
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("El ID del alumno no es valido.");
        }
        if (alumnosPorId.containsKey(id)) {
            throw new IllegalArgumentException("Ya existe un alumno con ese ID.");
        }
        alumnosPorId.put(id, alumno);
        registrar(TipoOperacion.REGISTRO_ALUMNO,
                "Se registro el alumno " + alumno.getNombre() + " " + alumno.getApellido() + ".",
                id);
    }

    public void agregarProfesor(Profesor profesor) {
        if (profesor == null) {
            throw new IllegalArgumentException("El profesor no puede ser nulo.");
        }

        String id = normalizarId(profesor.obtenerId());
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("El ID del profesor no es valido.");
        }
        if (profesoresPorId.containsKey(id)) {
            throw new IllegalArgumentException("Ya existe un profesor con ese ID.");
        }

        // [CAMBIO HASHMAP 3: Se elimina la insercion duplicada en ArrayList].
        profesoresPorId.put(id, profesor);
        registrar(TipoOperacion.REGISTRO_PROFESOR,
                "Se registro el profesor con ID " + id + ".");
    }

    public void agregarCurso(Curso curso) {
        if (curso == null) {
            throw new IllegalArgumentException("El curso no puede ser nulo.");
        }

        String id = normalizarId(curso.obtenerId());
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("El ID del curso no es valido.");
        }
        if (cursosPorId.containsKey(id)) {
            throw new IllegalArgumentException("Ya existe un curso con ese ID.");
        }

        cursosPorId.put(id, curso);
        registrar(TipoOperacion.REGISTRO_CURSO,
                "Se registro el curso " + curso.getNombre() + " con ID " + id + ".");
    }

    // [REQUISITO: Static y Final] Metodo utilitario que no depende de un objeto Colegio.
    public static String normalizarId(String id) {
        if (id == null) {
            return null;
        }
        return id.trim().toUpperCase(Locale.ROOT);
    }

    public Alumno buscarAlumnoPorId(String id) {
        String idNormalizado = normalizarId(id);
        if (idNormalizado == null || idNormalizado.isEmpty()) {
            return null;
        }
        return alumnosPorId.get(idNormalizado);
    }

    public Profesor buscarProfesorPorId(String id) {
        String idNormalizado = normalizarId(id);
        if (idNormalizado == null || idNormalizado.isEmpty()) {
            return null;
        }
        return profesoresPorId.get(idNormalizado);
    }

    public Curso buscarCursoPorId(String id) {
        String idNormalizado = normalizarId(id);
        if (idNormalizado == null || idNormalizado.isEmpty()) {
            return null;
        }
        return cursosPorId.get(idNormalizado);
    }

    // Elimina un curso del registro central y conserva el historial.
    public void eliminarCurso(String id) {
        String idNormalizado = normalizarId(id);
        if (idNormalizado == null || idNormalizado.isEmpty()) {
            throw new IllegalArgumentException("El ID del curso es obligatorio.");
        }

        Curso eliminado = cursosPorId.remove(idNormalizado);
        if (eliminado == null) {
            throw new IllegalArgumentException("No existe un curso con ese ID.");
        }

        registrar(TipoOperacion.ELIMINACION_CURSO,
                "Se elimino el curso " + eliminado.getNombre()
                + " con ID " + eliminado.obtenerId() + ".");
    }

    // Elimina un profesor y lo desasigna de los cursos que tenia a su cargo.
    public void eliminarProfesor(String id) {
        String idNormalizado = normalizarId(id);
        if (idNormalizado == null || idNormalizado.isEmpty()) {
            throw new IllegalArgumentException("El ID del profesor es obligatorio.");
        }

        Profesor eliminado = profesoresPorId.get(idNormalizado);
        if (eliminado == null) {
            throw new IllegalArgumentException("No existe un profesor con ese ID.");
        }

        // Primero se quita la asignacion del profesor en todos sus cursos.
        for (Curso curso : cursosPorId.values()) {
            Profesor profesorAsignado = curso.getProfesor();
            if (profesorAsignado != null
                    && idNormalizado.equals(normalizarId(profesorAsignado.obtenerId()))) {
                curso.quitarProfesor();
            }
        }

        // Despues se elimina al profesor del registro central.
        profesoresPorId.remove(idNormalizado);

        // Se conserva el historial anterior y se registra la eliminacion.
        registrar(TipoOperacion.ELIMINACION_PROFESOR,
                "Se elimino el profesor " + eliminado.getNombre() + " "
                + eliminado.getApellido() + " con ID " + eliminado.obtenerId() + ".");
    }

    // Devuelve los cursos en los que esta inscrito un alumno.
    public ArrayList<Curso> obtenerCursosAlumno(String alumnoId) {
        ArrayList<Curso> resultado = new ArrayList<>();
        String id = normalizarId(alumnoId);
        if (id == null || id.isEmpty()) {
            return resultado;
        }
        for (Curso curso : cursosPorId.values()) {
            for (Alumno inscrito : curso.getAlumnos()) {
                if (id.equals(normalizarId(inscrito.obtenerId()))) {
                    resultado.add(curso);
                    break;
                }
            }
        }
        return resultado;
    }

    public ArrayList<Operacion> obtenerHistorialAlumno(String alumnoId) {
        ArrayList<Operacion> resultado = new ArrayList<>();
        String id = normalizarId(alumnoId);
        if (id == null || id.isEmpty()) {
            return resultado;
        }

        for (Operacion operacion : historial) {
            if (id.equals(normalizarId(operacion.getIdAlumno()))) {
                resultado.add(operacion);
            }
        }
        return resultado;
    }

    // [REQUISITO: Polimorfismo] Se ordena una copia de los alumnos por promedio.
    public ArrayList<Alumno> obtenerRankingAlumnos() {
        // [CAMBIO HASHMAP 4: El ranking se obtiene desde el HashMap].
        ArrayList<Alumno> ranking = new ArrayList<>(alumnosPorId.values());
        Collections.sort(ranking);
        return ranking;
    }

    // [REQUISITO: Herencia] [REQUISITO: Excepciones]
    public void inscribirAlumnoEnCurso(String alumnoId, String cursoId) {
        Alumno alumno = buscarAlumnoPorId(alumnoId);
        Curso curso = buscarCursoPorId(cursoId);

        if (alumno == null) {
            throw new IllegalArgumentException("No existe un alumno con ese ID.");
        }
        if (curso == null) {
            throw new IllegalArgumentException("No existe un curso con ese ID.");
        }

        curso.inscribirAlumno(alumno);
        registrar(TipoOperacion.INSCRIPCION,
                "Alumno " + alumno.getNombre() + " " + alumno.getApellido()
                + " inscrito en curso " + curso.getNombre() + ".",
                alumno.obtenerId());
    }

    public void asignarProfesorACurso(String profesorId, String cursoId) {
        Profesor profesor = buscarProfesorPorId(profesorId);
        Curso curso = buscarCursoPorId(cursoId);

        if (profesor == null) {
            throw new IllegalArgumentException("No existe un profesor con ese ID.");
        }
        if (curso == null) {
            throw new IllegalArgumentException("No existe un curso con ese ID.");
        }
        // Curso valida que no tenga un profesor asignado.
        curso.setProfesor(profesor);
        registrar(TipoOperacion.ASIGNACION_PROFESOR,
                "Profesor " + profesor.getNombre() + " asignado al curso " + curso.getNombre() + ".");
    }

    public void registrarNota(String alumnoId, double nota) {
        Alumno alumno = buscarAlumnoPorId(alumnoId);
        if (alumno == null) {
            throw new IllegalArgumentException("No existe un alumno con ese ID.");
        }

        alumno.agregarNotas(nota);
        registrar(TipoOperacion.REGISTRO_NOTA,
                "Se registro la nota " + nota + " para el alumno " + alumno.obtenerId() + ".",
                alumno.obtenerId());
    }

    public void eliminarAlumno(String id) {
        String idNormalizado = normalizarId(id);
        if (idNormalizado == null || idNormalizado.isEmpty()) {
            throw new IllegalArgumentException("Debes indicar un ID de alumno valido.");
        }

        Alumno eliminado = alumnosPorId.get(idNormalizado);
        if (eliminado == null) {
            throw new IllegalArgumentException("No existe un alumno con ese ID.");
        }

        // Primero se quita al alumno de los cursos donde estaba inscrito.
        for (Curso curso : cursosPorId.values()) {
            curso.quitarAlumno(idNormalizado);
        }

        // Despues se elimina del registro central de alumnos.
        alumnosPorId.remove(idNormalizado);

        // Se conserva el historial anterior y se agrega la eliminacion.
        registrar(TipoOperacion.ELIMINACION_ALUMNO,
                "Se elimino el alumno " + eliminado.getNombre() + " "
                + eliminado.getApellido() + ".",
                eliminado.obtenerId());
    }

    // Guarda primero en un archivo temporal para no destruir el archivo anterior si falla.
    public boolean guardar() {
        Path archivo = Paths.get(ARCHIVO_DATOS);
        Path temporal = Paths.get(ARCHIVO_DATOS + ".tmp");
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(temporal.toFile()))) {
            oos.writeObject(this);
            oos.flush();
        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
            try {
                Files.deleteIfExists(temporal);
            } catch (IOException error) {
                System.out.println("No se pudo eliminar el archivo temporal.");
            }
            return false;
        }

        try {
            Files.move(temporal, archivo, StandardCopyOption.REPLACE_EXISTING,
                    StandardCopyOption.ATOMIC_MOVE);
            System.out.println("Datos guardados correctamente.");
            return true;
        } catch (IOException e) {
            try {
                Files.move(temporal, archivo, StandardCopyOption.REPLACE_EXISTING);
                System.out.println("Datos guardados correctamente.");
                return true;
            } catch (IOException error) {
                System.out.println("Error al guardar: " + error.getMessage());
                try {
                    Files.deleteIfExists(temporal);
                } catch (IOException borrarError) {
                    System.out.println("No se pudo eliminar el archivo temporal.");
                }
                return false;
            }
        }
    }

    // [REQUISITO: Persistencia]
    public static Colegio cargar() {
        File archivo = new File(ARCHIVO_DATOS);
        if (!archivo.exists() || archivo.length() == 0) {
            System.out.println("No hay datos guardados.");
            return null;
        }

        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(archivo))) {
            Colegio colegio = (Colegio) ois.readObject();
            if (colegio == null) {
                System.out.println("El archivo no contiene un colegio valido.");
                return null;
            }

            Curso.sincronizarContadorId(colegio.getCursos());
            Alumno.sincronizarContadorId(colegio.getAlumnos()); 
            Profesor.sincronizarContadorId(colegio.getProfesores());

            System.out.println("Datos cargados correctamente.");
            return colegio;
        } catch (IOException e) {
            System.out.println("Error al cargar: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("No se encontro una clase necesaria para cargar los datos.");
        } catch (ClassCastException e) {
            System.out.println("El archivo no contiene datos validos de un colegio.");
        }

        return null;
    }

    // Operaciones generales sin alumno asociado.
    private void registrar(TipoOperacion tipo, String descripcion) {
        historial.add(new Operacion(tipo, descripcion));
    }

    // Operaciones que deben aparecer tambien en el perfil de un alumno.
    private void registrar(TipoOperacion tipo, String descripcion, String alumnoId) {
        historial.add(new Operacion(tipo, descripcion, alumnoId));
    }

    // Compara dos objetos con ID (A1, P3, CUR-2) usando solo la parte numérica del ID.
    private static class ComparadorPorId implements Comparator<Identificable> {

        @Override
        public int compare(Identificable a, Identificable b) {
            return Integer.compare(numeroDeId(a.obtenerId()), numeroDeId(b.obtenerId()));
        }

        private int numeroDeId(String id) {
            return Integer.parseInt(id.replaceAll("\\D+", ""));
        }
    }
}
