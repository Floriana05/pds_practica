package universidad.creators;

import universidad.cursos.Curso;
import universidad.cursos.Virtual;

public class CreadorVirtual implements CursoCreator{

    @Override
    public Curso crear(){
        return new Virtual();

    }
    
}
