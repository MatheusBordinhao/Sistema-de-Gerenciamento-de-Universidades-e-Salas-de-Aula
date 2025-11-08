package AtividadeAvaliativa;

public class Particular extends Universidade {
	private double mensalidade;

	public Particular(String nome, int quantidadeSalas, double mensalidade) {
		super(nome, quantidadeSalas);
		this.mensalidade = mensalidade;
	}

	public double getMensalidade() {
		return mensalidade;
	}

	@Override
	public String toString() {
		return super.toString() + " (Particular - Mensalidade: R$" + mensalidade + ")";
	}
}
