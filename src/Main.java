import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
	
	static Scanner scanner = new Scanner(System.in);
	static	List<Banco> listaBancos = new ArrayList<Banco>();
	private static int indexOf;
	
	public static void main(String[] args) {
	
		
		boolean sair = false;
		
		
		
		do{
			System.out.println("[1] - Cadastre um banco");
			System.out.println("[2] - Cadastre cliente");
			System.out.println("[3] - Liste clientes");
			System.out.println("[4] - Criar conta cliente");
			System.out.println("[5] - Atualiza cliente");
			System.out.println("[6] - Oprecações no banco");
			System.out.println("[7] - Sair");
			
			int opcaoMenu = scanner.nextInt();
			
			if(opcaoMenu == 1) {
				cadastroBanco();
			}else if(opcaoMenu == 2) {
				cadastroCliente();
			}else if(opcaoMenu == 3) {
				listaCliente();
			
			}else if(opcaoMenu == 4) {
				criarConta();	
			}else if(opcaoMenu == 5) {
				AtualizaCliente();
			}else if(opcaoMenu == 6) {
			     operacoesBanco();
			}else if(opcaoMenu == 7) {
				sair = true;
			}
			
		} while(sair != true);
		
	}
	
	private static void operacoesBanco() {
		listaBanco();
		System.out.print("O cliente é de qual banco? ");
		String nomeBanco1 = scanner.next();
		int posBanco1 = encontreBanco(nomeBanco1);
		
		if(posBanco1 == -1) {
			System.out.println("Nenhum banco encontrado");
		}else {
			listaBancos.get(posBanco1).listCliente();
			System.out.println("Cpf do cliente para criação da conta");
			String cpf = scanner.next();
			
			int posCliente = listaBancos.get(posBanco1).encontreCliente(cpf);
			
			if(posCliente == -1) {
				System.out.println("Nenhum cliente encontrado");
			}else {
				
				Cliente cliente = 	listaBancos.get(posBanco1).listCliente().get(posCliente);
				
				
				System.out.println("[1] - sacar");
				System.out.println("[2] - depositar");
				System.out.println("[3] - transferir");
				
				int opcaoMenu = scanner.nextInt();
				
				if(opcaoMenu == 1) {
					cliente.listarContas();
					System.out.println("Numero da conta que deseja sacar: ");
					int numeroConta = scanner.nextInt();
					
					System.out.println("Valor do saque");
					Double saque = scanner.nextDouble();
					
					if(cliente.getConta(numeroConta) == -1) {
						System.out.println("Nenhuma conta encontrada com esse numero");
					}else {
						Contas conta = cliente.getRerturnConta(numeroConta);  
						conta.sacar(saque);
					}
					
				
				}else if(opcaoMenu == 2) {
					System.out.println("Numero da conta que deseja sacar: ");
					
					int numeroConta = scanner.nextInt();
					
					System.out.println("Valor do deposito: ");
					Double deposito = scanner.nextDouble();
					
					if(cliente.getConta(numeroConta) == -1) {
						System.out.println("Nenhuma conta encontrada com esse numero");
					}else {
						Contas conta = cliente.getRerturnConta(numeroConta);  
						conta.depositar(deposito);
					}
				}else if(opcaoMenu == 3) {
					System.out.println("Conta de que deseja tirar o dinheiro: ");
					
					int numeroContaOrigem = scanner.nextInt();
					
					System.out.println("Conta de que deseja colocar o dinheiro: ");
					int numeroContaDestino = scanner.nextInt();
					
					System.out.println("Valor do transferencia: ");
					Double transferencia = scanner.nextDouble();
					
					if((cliente.getConta(numeroContaOrigem) == -1) && (cliente.getConta(numeroContaDestino ) == -1)){
						
						System.out.println("Nenhuma conta encontrada com esse numero");
					}else {
						Contas contaOrigem = cliente.getRerturnConta(numeroContaOrigem);
						Contas contaDestino = cliente.getRerturnConta(numeroContaDestino );
						contaOrigem.transferir(contaOrigem, contaDestino, transferencia );
					}
				}
				
				
				
			}
		}
		
	}

	private static void criarConta() {
		listaBanco();
		System.out.print("O cliente é de qual banco? ");
		String nomeBanco1 = scanner.next();
		int posBanco1 = encontreBanco(nomeBanco1);
		
		if(posBanco1 == -1) {
			System.out.println("Nenhum banco encontrado");
		}else {
			listaBancos.get(posBanco1).listCliente();
			System.out.println("Cpf do cliente para criação da conta");
			String cpf = scanner.next();
			
			int posCliente = listaBancos.get(posBanco1).encontreCliente(cpf);
			
			if(posCliente == -1) {
				System.out.println("Nenhum cliente encontrado");
			}else {
				Cliente cliente = 	listaBancos.get(posBanco1).returnListaCliente().get(posCliente);
				System.out.println("[1] - Conta corrente");
				System.out.println("[2] - Conta poupança");
				
				int opcaoMenu = scanner.nextInt();
				if(opcaoMenu == 1) {
					listaBancos.get(posBanco1).returnListaCliente().get(posCliente).addConta(new ContaCorrente());
				}else if(opcaoMenu == 2) {
					listaBancos.get(posBanco1).returnListaCliente().get(posCliente).addConta(new ContaPoupanca());
				}
				
			}
		}
		
		
	}

	private static void AtualizaCliente() {
		
		
		
		listaBanco();
		System.out.print("O cliente é de qual banco? ");
		String nomeBanco1 = scanner.next();
		int posBanco1 = encontreBanco(nomeBanco1);
		
		if(posBanco1 == -1) {
			System.out.println("Nenhum banco encontrado");
		}else {
			listaBancos.get(posBanco1).listCliente();
			System.out.println("Cpf do cliente para criação da conta");
			String cpf = scanner.next();
			
			int posCliente = listaBancos.get(posBanco1).encontreCliente(cpf);
			
			if(posCliente == -1) {
				System.out.println("Nenhum cliente encontrado");
			}else {
				Cliente cliente = 	listaBancos.get(posBanco1).listCliente().get(posCliente);
				System.out.println("O que deseja atualizar");
				
				System.out.println("[1] - nome");
				System.out.println("[2] - idade");
				System.out.println("[3] - cpf");
				
				int opcaoMenu = scanner.nextInt();
				if(opcaoMenu == 1) {
					System.out.println("Nome atualizado? ");
					String nomeCliente = scanner.next();
					cliente.setNome(nomeCliente);
					
				}else if(opcaoMenu == 2){
					System.out.println("Idade atualizada? ");
					int idadeClient = scanner.nextInt();
					cliente.setIdade(idadeClient);
				}else if(opcaoMenu == 3) {
					System.out.println("Cpf atualizado? ");
					String cpf2 = scanner.next();
					cliente.setCpf(cpf2);
				}
				
				
				
			}
		}
		// TODO Auto-generated method stub
		
	
		
	}

	public static void cadastroBanco() {
		
		System.out.println("Digite o nome do banco");
		String nomeBacno = scanner.next();
		
		Banco banco = new Banco(nomeBacno);
		listaBancos.add(banco);
	}
	
	public static void listaBanco() {
		
		if(listaBancos.size() > 0) {
			for (Banco banco : listaBancos) {
				System.out.println(banco.getNome());
			}
		}else {
			System.out.println("Nenhum banco cadastrado");
		}
		
	}
	
	
	public static int encontreBanco(String nome) {
		
		for (int i = 0; i < listaBancos.size(); i++) {
			if(listaBancos.get(i).getNome().equalsIgnoreCase(nome)) {
				return i;
			}
		}
		
		return -1;
	}
	
	public static void cadastroCliente() {
		listaBanco();
		System.out.print("Qual banco deseja cadastrar o cliente? ");
		String nomeBanco = scanner.next();
		int posBanco = encontreBanco(nomeBanco);
		
		if(posBanco == -1) {
			System.out.println("Nenhum banco encontrado");
		}else {
			
			System.out.println("Nome cliente: ");
			String nomeCliente = scanner.next();
			
			System.out.print("Idade cliente: ");
			int idadeClient = scanner.nextInt();
			
			System.out.println("Cpf cliente: ");
			String cpf = scanner.next();
			
			Cliente cliente = new Cliente(nomeCliente, idadeClient, cpf );
			
			listaBancos.get(posBanco).addCliente(cliente);

		}
		
	}
		
		public static void listaCliente() {
			listaBanco();
			System.out.print("Qual banco deseja listar clientes: ");
			String nomeBanco1 = scanner.next();
			int posBanco1 = encontreBanco(nomeBanco1);
			
			if(posBanco1 == -1) {
				System.out.println("Nenhum banco encontrado");
			}else {

				listaBancos.get(posBanco1).listCliente();
			}
		}
}

