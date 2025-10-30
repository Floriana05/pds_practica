package universidad.materias;

public class MateriaImpl implements Materia{
    String nombre;
    public MateriaImpl (String nombre){
        this.nombre=nombre;
    }

    public String getNombre(){
        return nombre;
    }
    
    
}
