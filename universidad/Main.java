package universidad;

import java.util.HashSet;

import universidad.creators.CreadorPresencial;
import universidad.creators.CreadorVirtual;
import universidad.creators.CursoCreator;
import universidad.cursos.Curso;
import universidad.materias.MateriaImpl;
import universidad.materias.Materia;
import universidad.alumnos.Alumno;
import universidad.alumnos.AlumnoImpl;
import universidad.aulas.Aula;
import universidad.aulas.AulaImpl;

public class Main {

    public static void main(String[] args) {

        CursoCreator creadorPresencial = new CreadorPresencial();
        CursoCreator creadorVirtual = new CreadorVirtual();


        Curso cursoPresencial = creadorPresencial.crear();
        Curso cursoVirtual = creadorVirtual.crear();

        Materia materia1= new MateriaImpl("Matematica");
        Materia materia2= new MateriaImpl("Literatura");

        Aula aula1= new AulaImpl(123);
        Aula aula2= new AulaImpl(426);

        Alumno alumno1 =new AlumnoImpl("Juan");
        Alumno alumno2 =new AlumnoImpl("Pedro");
        Alumno alumno3 =new AlumnoImpl("Santi");
        Alumno alumno4 =new AlumnoImpl("Flori");

        cursoPresencial.asignarAula(aula1);
        cursoPresencial.asignarMateria(materia2);

        cursoVirtual.asignarAula(aula2);
        cursoVirtual.asignarMateria(materia1);

        cursoPresencial.agregarAlumno(alumno1);
        cursoPresencial.agregarAlumno(alumno2);
        cursoPresencial.agregarAlumno(alumno3);

        cursoVirtual.agregarAlumno(alumno3);
        cursoVirtual.agregarAlumno(alumno1);
        cursoVirtual.agregarAlumno(alumno2);
        cursoVirtual.agregarAlumno(alumno4);

        System.out.println("Curso presencial");
        System.out.println("Materia: " + cursoPresencial.materia().getNombre());
        System.out.println("Aula: " + cursoPresencial.aulaAsignada().getNumero());
        for (Alumno alumno : cursoPresencial.alumnos()) {
            System.out.print(alumno.getNombre() + " ");
        }
        System.out.println();
        System.out.println("Capacidad máxima: " + cursoPresencial.cantidadMaximaDeAlumnos());
        System.out.println();

        System.out.println("Curso virtual");
        System.out.println("Materia: " + cursoVirtual.materia().getNombre());
        System.out.println("Aula: " + cursoVirtual.aulaAsignada().getNumero());
        for (Alumno alumno : cursoVirtual.alumnos()) {
            System.out.print(alumno.getNombre() + " ");
        }
        System.out.println();
        System.out.println("Capacidad máxima: " + cursoVirtual.cantidadMaximaDeAlumnos());








    }

}

