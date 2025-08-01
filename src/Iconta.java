
public interface Iconta {

	
	 void sacar(double valor);
	
	 void depositar(double valor);
	
	 void transferir(Contas contaDestino, double valor);
	 
	 void imprimirExtrao();

	void transferir(Contas contaOrigem, Contas contaDestino, double valor);
	
}
