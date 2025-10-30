package universidad.cursos;

import java.util.HashSet;

import universidad.alumnos.Alumno;
import universidad.aulas.Aula;
import universidad.materias.Materia;

public class Virtual implements Curso{

    private HashSet<Alumno> alumnos =new HashSet<>();
    private Materia materia;
    private Aula aula;
    

    @Override
    public int cantidadMaximaDeAlumnos(){
        return 3;
    }
    
    @Override
    public HashSet<Alumno> alumnos(){
        return alumnos;
    }

    @Override
    public void agregarAlumno(Alumno unAlumno){
        if(alumnos.size()<cantidadMaximaDeAlumnos()){
            alumnos.add(unAlumno);
        } 
        else{
            System.out.println("Excede la cantidad de alumnos");
        }
    }

    @Override
    public Materia materia(){
        return materia;
    }

    @Override
    public void asignarMateria(Materia unaMateria){
        this.materia=unaMateria;

    }

    @Override
    public void asignarAula(Aula unAula){
        this.aula=unAula;
    }

    @Override
    public Aula aulaAsignada(){
        return aula;
    }
    
    
}
