package tratamentoExceII;

public class ContaEspecial extends Conta {
	public double limite;
	public double juros;

	public ContaEspecial(int agencia, int numConta, double saldoInicial, String senha, double limite, double juros) {
		super(agencia, numConta, saldoInicial, senha); // chama o construtor da superclasse
		
		if(limite <= 0) {
			 throw new IllegalArgumentException("Limite negativo");
		};
		
		this.limite = limite;
		
		if(juros <= 0) {
			 throw new IllegalArgumentException("Taxa negativo");
		};
		this.juros = juros;
		
	};
	
	public void debitarJuros() {
		if(getSaldo() <= 0) {
			double valorJuros = getSaldo() * juros; 
			setSaldo(getSaldo() + valorJuros);
		}
	};
	
	@Override
	public void sacar(double valor, String senha) throws SaldoInsuficienteException {
		if (!autenticar(senha)) {
			throw new AutenticacaoException();
		}

		if (valor <= 0) {
			throw new IllegalArgumentException("Valor de saque deve ser positivo.");
		}
		
		double saldoDisponivelParaSaque = getSaldo() + limite;
		if (valor > saldoDisponivelParaSaque) {
			throw new SaldoInsuficienteException();
		}
		 setSaldo(getSaldo() - valor);
	}
	
	
	

}
