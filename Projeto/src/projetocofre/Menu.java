package projetocofre;

import java.util.Scanner;

public class Menu {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		int num = 0;
		Cofrinho cofrinho = new Cofrinho();
		/* Menu de seleção do cofrinho */
		while (num != 5) {
            System.out.println("/----- COFRINHO -----/");
            System.out.println("1 - Adicionar moeda");
            System.out.println("2 - Remover moeda");
            System.out.println("3 - Listar moedas");
            System.out.println("4 - Total convertido para Real");
            System.out.println("5 - Sair");
            System.out.print("Opção: ");
            num = input.nextInt();
            switch(num) {
            case 1:
                System.out.println("/--- Escolha o tipo de moeda ---/");
                System.out.println("1- Dolar");
                System.out.println("2- Euro");
                System.out.println("3- Real");
                System.out.print("Opção: ");
                int tipoAdicionar = input.nextInt();
                System.out.println("Valor: ");
                double valorint = input.nextDouble();

                Moeda add = null;
                /* Seleção de moedas para adição */
                if (tipoAdicionar == 1) add = new Dolar(valorint); 
                else if (tipoAdicionar == 2) add = new Euro(valorint); 
                else if (tipoAdicionar == 3) add = new Real(valorint); 
                
                else {
                	System.out.println("Escolha inválida");
                }
                cofrinho.adicionar(add);
                System.out.println("Moeda adicionada!");
                break;
            case 2 :
            	/* Seleção de moedas para remoção */
            	System.out.println("/--- Remover moeda ---/");
                System.out.println("1 - Dolar");
                System.out.println("2 - Euro");
                System.out.println("3 - Real");
                System.out.print("Opção: ");
                int tipoRemover = input.nextInt();
                System.out.println("Valor: ");
                double valorRemover = input.nextDouble();
                // Especificação de qual moeda vai ser removida //
                Moeda remove = null;
                if (tipoRemover == 1) remove = new Dolar(valorRemover); 
                else if (tipoRemover == 2) remove = new Euro(valorRemover); 
                else if (tipoRemover == 3) remove = new Real(valorRemover);
                else {
                	System.out.println("Moeda não encontrada");
                }
                cofrinho.remover(remove);
                break;
            case 3:
                System.out.println("Moedas no cofrinho:");
                cofrinho.listagemMoedas();
                break;
            case 4:
                System.out.println(
                        "Total convertido para Real: R$ " + cofrinho.totalConvertido()
                    );
                    break;
            case 5:
                System.out.println("Saindo...");
                break;
                
            default: 
            	System.out.println("Número inválido!");
            }
		}
		input.close();
	}

}
