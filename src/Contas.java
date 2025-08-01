
public abstract class Contas implements Iconta {
	
	protected int agencia;
	protected int numero;
	protected double saldo;
	
	
	private static final int AGENCIA_PADRAO = 1;
	
	
	private static int SEQUENCIAL = 1;
	
	
	public  Contas() {
		this.agencia = Contas.AGENCIA_PADRAO;
		this.numero = SEQUENCIAL++;
	}

	public int getAgencia() {
		return agencia;
	}

	public int getNumero() {
		return numero;
	}

	public double getSaldo() {
		return saldo;
	}

	@Override
	public void sacar(double valor) {
		if(this.saldo <= 0) {
			System.out.println("Não pode sacar, não tem saldo");
		}else if (valor <=0 ) {
			System.out.println("O valor do saque deve ser positivo");
		}
		else if((this.saldo - valor) < 0 ) {
			System.out.println("Saldo insuficiente, consulte sua conta");
		}else {
			this.saldo -= valor;
		}
		
	}

	@Override
	public void depositar(double valor) {
		if(valor > 0) {
			this.saldo += valor;
		}else {
			System.out.println("Valor de deposito deve ser maior que zero");
		}
		
	}

	@Override
	public void transferir(Contas contaOrigem, Contas contaDestino, double valor) {

		contaOrigem.sacar(valor);
		contaDestino.depositar(valor);
	}
	
	protected void imprimirAtributos() {
		System.out.println(String.format("Agencia: %d", this.agencia));
		System.out.println(String.format("Agencia: %d", this.numero));
		System.out.println(String.format("Agencia: %.2f", this.saldo));
	}

	@Override
	public String toString() {
		return "Contas [agencia=" + agencia + ", numero=" + numero + ", saldo=" + saldo + "]";
	}
	
	
	
}
