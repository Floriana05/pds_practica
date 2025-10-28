package universidad.creators;

import universidad.cursos.Curso;
import universidad.cursos.Presencial;

public class CreadorPresencial implements CursoCreator{
    @Override
    public Curso crear(){
        return new Presencial();

    }
    
}
