package AtividadeAvaliativa;

public class SalaDeAula {
	private String identificacao;
	private int capacidade;
	private boolean reservado;

	public SalaDeAula(String identificacao, int capacidade, boolean reservado) {
		this.identificacao = identificacao;
		this.capacidade = capacidade;
		this.reservado = reservado;
	}

	public String getIdentificacao() {
		return identificacao;
	}

	public int getCapacidade() {
		return capacidade;
	}

	public boolean isReservado() {
		return reservado;
	}

	public void setReservado(boolean reservado) {
		this.reservado = reservado;
	}

	@Override
	public String toString() {
		return "Sala " + identificacao + " | Capacidade: " + capacidade + " | Reservado: " + reservado;
	}
}
