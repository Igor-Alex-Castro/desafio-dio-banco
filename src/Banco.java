import java.util.ArrayList;
import java.util.List;

public class Banco {

	private String nome;

	private List<Cliente> listaCliente;

	public Banco(String nome) {
		// TODO Auto-generated constructor stub
		this.nome = nome;
		listaCliente = new ArrayList<Cliente>();
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public void addCliente(Cliente cliente) {
		if (listaCliente.contains(cliente)) {
			System.out.println("Cliente ja existente");
		} else {
			listaCliente.add(cliente);
		}
		;

	}

	public List<Cliente> listCliente() {

		if (listaCliente.size() == 0) {
			System.out.println("Nenhum cliente cadastrado");
		} else {
			for (Cliente c : listaCliente) {
				System.out.println(c);
			}
		}
		
		return listaCliente;
	}
	
	public List<Cliente> returnListaCliente() {

		return listaCliente;
	}

	public int encontreCliente(String cpf) {

		for (int i = 0; i < listaCliente.size(); i++) {
			if (listaCliente.get(i).getCpf().equals(cpf)) {
				return i;
			}
		}

		return -1;
	}

	public void delete(Cliente cliente) {
		for (Cliente c : listaCliente) {

			if (c.getCpf() == cliente.getCpf()) {
				listaCliente.remove(c);
				System.out.println("Deletado com sucesso");
				break;
			} else {
				System.out.println("Nenhum usuario encontrado");

			}
		}
	}

	public void atualizaCliente(Cliente cliente) {
		for (int i = 0; i <= listaCliente.size(); i++) {
			if (listaCliente.get(i).getCpf() == cliente.getCpf()) {
				listaCliente.set(i, cliente);
				System.out.println("Atualizado com sucesso");
				break;
			} else {
				System.out.println("Nenhum usuario encontrado");
			}

		}
	}

	@Override
	public String toString() {
		return "Banco [nome=" + nome + ", listaCliente=" + listaCliente + "]";
	}

}
