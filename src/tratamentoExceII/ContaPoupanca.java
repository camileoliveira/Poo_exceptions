package tratamentoExceII;

public class ContaPoupanca extends Conta {
	public double perRendimento;
	
	 
	public ContaPoupanca(int agencia, int numConta, double saldoInicial, String senha, double percRendimento) {
	    super(agencia, numConta, saldoInicial, senha);

	    if (percRendimento <= 0) {
	        throw new IllegalArgumentException("Percentual de rendimento deve ser maior que 0");
	    }

	    this.perRendimento = percRendimento; // atribui corretamente ao atributo
	}
	
	 public void calcularRendimento() {
	        if (perRendimento < 0) {
	            throw new IllegalStateException("Percentual de rendimento inválido.");
	        }

	        double rendimento = getSaldo() * perRendimento;
	        depositar(rendimento);
	    }

}

