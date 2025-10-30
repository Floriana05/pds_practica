package universidad.alumnos;

public class AlumnoImpl implements Alumno {
    String nombre;
    public AlumnoImpl (String nombre){
        this.nombre=nombre;
    }

    public String getNombre(){
        return nombre;
    }
    
}
