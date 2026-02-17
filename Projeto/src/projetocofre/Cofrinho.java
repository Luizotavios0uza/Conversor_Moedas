package projetocofre;
import java.util.ArrayList;
public class Cofrinho {
	
	private ArrayList<Moeda> listaMoedas = new ArrayList<>();
	/* Função para adicionar moedas */
	public void adicionar(Moeda moeda) {
		listaMoedas.add(moeda);
	}
	/* Função para remover moedas */
	public void remover(Moeda moeda) {
		 if (moeda == null) {
		        System.out.println("Moeda inválida!");
		        return;
		    }
		 /* Iteração em todas as moedas adicionadas na lista  */
		 for (Moeda m : listaMoedas) {
		 if (m.getClass() == m.getClass() && m.valor == m.valor) {
	            listaMoedas.remove(m);
	            System.out.println("Moeda removida com sucesso!");
	            return;
	        }
		 }
	}
	public void listagemMoedas() {
		if(listaMoedas.isEmpty()) {
			System.out.println("Cofre vazio!");
		}
		else {
			for(Moeda m : listaMoedas) {
			      m.info();
			}
		}
	}
	// Conversão de todas as moedas para real //
	public double totalConvertido() {
        double total = 0;
        for (Moeda m : listaMoedas) {
            total += m.converter();
        }
        return total;
    }
}
