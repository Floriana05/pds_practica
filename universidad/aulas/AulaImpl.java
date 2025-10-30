package universidad.aulas;

public class AulaImpl implements Aula{
    int numero;
    public AulaImpl (int numero){
        this.numero=numero;
    }

    public int getNumero(){
        return numero;
    }
}
