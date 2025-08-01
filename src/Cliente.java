import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Cliente {
	
	private String nome;
	
	private int idade;
	
	private String cpf;
	
	private List<Contas> listConstas = new ArrayList<Contas>();

	public Cliente(String nomeCliente, int idadeClient, String cpf) {
		this.nome = nomeCliente;
		this.idade = idadeClient;
		this.cpf = cpf;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getIdade() {
		return idade;
	}

	public void setIdade(int idade) {
		this.idade = idade;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}
	
	public void addConta(Contas conta) {
		listConstas.add(conta);
	}
	
	public int getConta(int numero) {
		
		for (int i = 0; i < listConstas.size() ; i++) {
			
			if(listConstas.get(i).getNumero() == numero) {
				return i;
			}
			
		}
		
		return -1;
		
	}
	
	
	public Contas getRerturnConta(int numero) {
		
		for (int i = 0; i < listConstas.size() ; i++) {
			
			if(listConstas.get(i).getNumero() == numero) {
				return listConstas.get(i);
			}
			
		}
		
		return null;
		
	}
	
	public List<Contas> listarContas(){
		for ( Contas contas : listConstas) {
			System.out.println(contas);
		}
		
		return listConstas;
	}

	@Override
	public int hashCode() {
		return Objects.hash(cpf);
	}
	
	

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Cliente other = (Cliente) obj;
		return Objects.equals(cpf, other.cpf);
	}

	@Override
	public String toString() {
		return "Cliente [nome=" + nome + ", idade=" + idade + ", cpf=" + cpf + ", listConstas=" + listConstas + "]";
	}

	
}
