package tratamentoExceII;

// RuntimeException para ser não verificada e não precisa declarar o throw no metodo

public class AutenticacaoException extends RuntimeException { 
	
	 public AutenticacaoException() {
	        super("Senha inválida.");
	    }

}
