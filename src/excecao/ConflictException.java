package excecao;

public class ConflictException extends RuntimeException {

    public ConflictException (String mensagem){
        super(mensagem);
    }

    public ConflictException (String mensagem, Throwable causa){
        super(mensagem, causa);
    }
}

//Nesta aula vamos criar uma exception pesonalizada.

//Throwable é uma exceção lançada, podemos dizer que seria a causa.