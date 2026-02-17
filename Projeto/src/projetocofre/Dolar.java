package projetocofre;

public class Dolar extends Moeda{
	
	public Dolar(double valor) {
		super(valor);
	}

	public double converter() {
		return this.valor * 5.38;
	}

	public void info() {
		 System.out.println("Dolar: " +  this.valor);
	}
}
