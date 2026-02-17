package projetocofre;

public class Real extends Moeda{
	// Construtor de classe para Real //
	public Real(double valor) {
		super(valor);
	}

	public double converter() {
		return this.valor;
	}

	public void info() {
		 System.out.println("Real: " +  this.valor);
	}
}
