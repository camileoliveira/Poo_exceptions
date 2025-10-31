package tratamentoExceII;

public abstract class Conta implements Autenticavel {
	private int agencia;
	private int numConta;
	private double saldo;
	private String senha;

	public Conta(int agencia, int numConta, double saldoInicial, String senha) {
		this.numConta = numConta;
		setAgencia(agencia);
		setSaldo(saldoInicial);
		setSenha(senha);

	}

	public int getAgencia() {
		return agencia;
	};

	public void setAgencia(int agencia) {
		if (agencia <= 0) {
			throw new IllegalArgumentException("A agência não pode ser vazia.");
		}

		this.agencia = agencia;
	};

	public int getNumConta() {
		return numConta;
	};

	public void setNumConta(int numConta) {
	    this.numConta = numConta;
	}

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldoInicial) {
		if (saldoInicial < 0) {
			throw new IllegalArgumentException("Saldo inicial não pode ser negativo.");
		}
		this.saldo = saldoInicial;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		if (senha == null || senha.isEmpty()) {
			throw new IllegalArgumentException("A senha não pode ser vazia.");
		}
		this.senha = senha;
	}

	public void depositar(double valor) {
		if (valor <= 0) {
			throw new IllegalArgumentException("Valor de depósito deve ser positivo.");
		}
		setSaldo(getSaldo () + valor);
	}

	// Verifica se a senha fornecida é igual a senha armazenada
	@Override
	public boolean autenticar(String senha) {
		return this.senha.equals(senha);
	}

	
	public void sacar(double valor, String senha) throws SaldoInsuficienteException {
		if (!autenticar(senha)) {
			throw new AutenticacaoException();
		}

		if (valor <= 0) {
			throw new IllegalArgumentException("Valor de saque deve ser positivo.");
		}
		
		if (valor > this.saldo) {
			throw new SaldoInsuficienteException();
		}
		
		this.saldo = saldo - valor;
	}
	
	
};
