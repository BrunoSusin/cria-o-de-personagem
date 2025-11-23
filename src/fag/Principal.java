package fag;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import fag.objetos.Personagens;

public class Principal {

	static List<Personagens> jogo = new ArrayList<>();
	 static Scanner scan = new Scanner(System.in);

	public static void main(String[] args) {
		popularJogo();
		mostrarMenu();
	}
	
	public static void mostrarMenu () {
		int escolha = 10000;
		do {
		System.out.println("-----MENU-----");
		System.out.println("1 - Cadastrar Personagem");
		System.out.println("2 - Listar personagens");
		System.out.println("3 - Atualizar personagem");
		System.out.println("4 - Remover personagem");
		System.out.println("0 - Sair");
		escolha = scan.nextInt();
		scan.nextLine();
		validarEscolha(escolha);
		}while(escolha != 0);
	}
	
	public static void validarEscolha (int escolha) {
		switch (escolha) {
		case 1:
			cadastrarPersonagem();
			break;
			
		case 2:
			mostrarPersonagens();
			break;
			
		case 3:
			editarPersonagem();
			break;
			
		case 4: 
			removerPersonagem();
			break;
	
			
		case 0:
			System.out.println("Muito obrigado por utilizar meu sistema!");
		default:
			
			if (escolha !=0 ) {
				System.out.println("Selecione uma opção válida");
			break;
		}
		}
	
	}
	
	public static void removerPersonagem() {
		mostrarPersonagens();
		System.out.println("Qual personagem deseja remover? (Posição)");
		int escolha = scan.nextInt();
		scan.nextLine();
		if (escolha>jogo.size()) {
			System.out.println("O personagem não foi encotrado");
			return;
		}
		Personagens personagemExcluido = jogo.get(escolha - 1);
		jogo.remove(escolha -1);
		System.out.printf("O personagem %s foi removido com sucesso!\n", personagemExcluido.getNome());
	}
	
	private static void editarPersonagem() {
		mostrarPersonagens();
		System.out.println("Escolha a posição do personagem que deseja editar: ");
		int escolhaUsuario = scan.nextInt() - 1;
		scan.nextLine();
		if (escolhaUsuario >= 0 && escolhaUsuario < jogo.size()) {
			Personagens personagem = jogo.get(escolhaUsuario);
			
			System.out.println("Selecione a propriedade a ser editada");
			System.out.println("1 - ID");
			System.out.println("2 - Nome");
			System.out.println("3 - Classe");
			System.out.println("4 - Nivel");
			System.out.println("5 - Cancelar edição");
			int escolha = scan.nextInt();
			scan.nextLine();
			switch (escolha) {
			case 1:
				System.out.println("Informe o novo ID:");
				personagem.setId(scan.nextInt());
				break;
			case 2:
				System.out.println("Informe o nome do personagem:");
				personagem.setNome(scan.nextLine());
				scan.nextLine();
				break;
			case 3:
				System.out.println("Informe a nova classe do personagem:");
				personagem.setClasse(scan.nextLine());
				break;
			case 4: 
				System.out.println("Informe o novo nivel do personagem:");
				personagem.setNivel(scan.nextInt());
				break;
			case 5 :
				mostrarMenu();
				break;
			default:
				System.out.println("Opção inválida!");
				break;
			}
			
			jogo.set(escolhaUsuario, personagem);
			
			System.out.println("Personagem alterado com sucesso!");
		} else {
			System.out.println("Informe um personagem válido");
			editarPersonagem();
		}
	}
	
	public static void mostrarPersonagens () {
		for (int i = 0; i < jogo.size(); i++) {
			System.out.printf("Posição: %d - ",i+1);
			jogo.get(i).mostrarResumo();
		}
	}
	public static void cadastrarPersonagem () {
		Personagens personagem = new Personagens ();
		System.out.println("Informe o ID : ");
		personagem.setId(scan.nextInt());
		scan.nextLine();
		System.out.println("Informe o nome : ");
		personagem.setNome(scan.nextLine());
		System.out.println("Informe o classe : ");
		personagem.setClasse(scan.nextLine());
		System.out.println("Informe o nivel : ");
		personagem.setNivel(scan.nextInt());
		jogo.add(personagem);
		System.out.println("O personagem foi adicionado no jogo");
		
	}
	
	public static void popularJogo () {
		Personagens personagemUm = new Personagens(1, "Bruno", "mago", 40, true);
		Personagens personagemDois = new Personagens(22, "Leide", "Tank", 200, false);
		Personagens personagemTres = new Personagens(24, "Cleber", "Lutador", 350, true);

		jogo.add(personagemUm);
		jogo.add(personagemDois);
		jogo.add(personagemTres);
		
	}


	
}
