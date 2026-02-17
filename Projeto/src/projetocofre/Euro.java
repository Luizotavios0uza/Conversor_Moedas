package projetocofre;

public class Euro extends Moeda {

	public Euro(double valor) {
		super(valor);
	}

	public double converter() {
		return this.valor * 6.23;
	}

	public void info() {
		 System.out.println("Euro: " +  this.valor);
	}
}
