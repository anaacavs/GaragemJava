package fag;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import fag.objetos.Carro;

public class Principal {

	static List<Carro> garagem = new ArrayList<>();
	static Scanner scan = new Scanner(System.in);


	public static void main(String[] args) {
	mostrarMenu();
}
	
	public static void mostrarMenu() {
		int escolhaUsuario = 0;
		do {
			System.out.println("\n\n---------- Garagem de Carros: -------------------");
			System.out.println("1 - Cadastrar Novo Carro");
			System.out.println("2 - Listar Carros");
			System.out.println("3 - Remover Carro de uma Vaga");
			System.out.println("4 - Filtrar Carros");
			System.out.println("0 - Sair do sistema");
			System.out.println("\nSelecione a Opção desejada:");
			escolhaUsuario = scan.nextInt();
			scan.nextLine();
			validarEscolha(escolhaUsuario);
		} while (escolhaUsuario != 0);
	}
	
	private static void validarEscolha(int escolha) {
		switch (escolha) {
		case 1:
			CadastrarCarro();
			break;
		case 2:
			ListarCarros();
			break;
		case 3:
			RemoverCarro();
			break;
		case 4:
			FiltrarCarro();
			break;
		case 0:
			System.out.println("Sistema encerrado!");
			break;

		default:
			System.out.println("Informe uma opção válida!");
			break;
		}
	}

	public static void FiltrarCarro() {
		System.out.println("\nFiltrar por:");
		System.out.println("1 - Modelo");
		System.out.println("2 - Cor");
		System.out.println("0 - Retornar ao menu principal");
		System.out.print("Escolha uma opção: ");
		int opcao = scan.nextInt();
		scan.nextLine();
		
		switch (opcao) {
		case 1:
			FiltrarPorModelo();
			break;
		case 2:
			FiltrarPorCor();
			break;
		case 0:
			System.out.println("Retornando ao menu principal...");
			break;
		default:
			System.out.println("Opção inválida!");
			break;
		}
	 while (opcao != 0);
}
	
	public static void FiltrarPorModelo() {
		System.out.print("Informe o modelo a ser buscado: ");
		String modelo = scan.nextLine().toLowerCase();

		boolean encontrado = false;
			for (int i = 0; i < garagem.size(); i++) {
				Carro carro = garagem.get(i);
				if (carro.getModelo().toLowerCase().contains(modelo)) {
				System.out.printf("Vaga %d - Modelo: %s | Cor: %s\n", i, carro.getModelo(), carro.getCor());
				encontrado = true;
			}
		}
		if (!encontrado) {
			System.out.println("Nenhum carro encontrado com esse modelo.");
		}
	}

	public static void FiltrarPorCor() {
		System.out.print("Informe a cor a ser buscada: ");
		String cor = scan.nextLine().toLowerCase();

		boolean encontrado = false;
		for (int i = 0; i < garagem.size(); i++) {
			Carro carro = garagem.get(i);
			if (carro.getCor().toLowerCase().contains(cor)) {
				System.out.printf("Vaga %d - Modelo: %s | Cor: %s\n", i, carro.getModelo(), carro.getCor());
				encontrado = true;
			}
		}
		if (!encontrado) {
			System.out.println("Nenhum carro encontrado com essa cor.");
		}
	}

	public static void RemoverCarro() {
		System.out.print("Informe o número da vaga do carro que deseja remover: ");
		ListarCarros(); 
		int vagaRemover = scan.nextInt();
		scan.nextLine();
		
		if (vagaRemover >= 0 && vagaRemover < garagem.size()) {
			Carro removido = garagem.remove(vagaRemover);
			System.out.printf("Carro: %s, %s  - Removido da vaga %d!\n", removido.getModelo(),removido.getCor(), vagaRemover);
		} else {
			System.out.println("Nenhum carro encontrado nessa vaga!");
			RemoverCarro ();
		}
	}

	public static void ListarCarros() {
		System.out.println("\nLista de Carros: ");
		for (int i = 0; i < garagem.size(); i++) {
			System.out.printf("\nVaga: %d - ", i);
			garagem.get(i).mostrarDetalhes();
		}
		System.out.println("\n");
	}
		
	public static void CadastrarCarro() {
		Carro carro = new Carro (); 
		
		System.out.println("Informe o Modelo do Carro: ");
		carro.setModelo(scan.nextLine());
		
		System.out.println("Informe a Cor do Carro:");
		carro.setCor(scan.nextLine());

		garagem.add(carro);

		int vaga = garagem.size() - 1;
		
		System.out.printf("Carro cadastrado!\n Vaga: %d\n", vaga);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}