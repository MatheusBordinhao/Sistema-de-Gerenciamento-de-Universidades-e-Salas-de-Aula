package AtividadeAvaliativa;

public class Universidade {
	private String nome;
	protected SalaDeAula[] salas;

	public Universidade(String nome, int quantidadeSalas) {
		this.nome = nome;
		this.salas = new SalaDeAula[quantidadeSalas];
	}

	public String getNome() {
		return nome;
	}

	public SalaDeAula[] getSalas() {
		return salas;
	}

	public boolean insereSala(SalaDeAula sala) {
		for (int i = 0; i < salas.length; i++) {
			if (salas[i] == null) {
				salas[i] = sala;
				return true;
			}
		}
		return false;
	}

	public SalaDeAula reservaSala(int quantidadeAlunos) {
		for (SalaDeAula sala : salas) {
			if (sala != null && !sala.isReservado() && sala.getCapacidade() >= quantidadeAlunos) {
				sala.setReservado(true);
				return sala;
			}
		}
		return null;
	}

	public void imprimeSalas() {
		for (SalaDeAula sala : salas) {
			if (sala != null) {
				System.out.println(sala);
			}
		}
	}

	public void imprimeSalasDisponiveis() {
		for (SalaDeAula sala : salas) {
			if (sala != null && !sala.isReservado()) {
				System.out.println(sala);
			}
		}
	}

	public SalaDeAula maiorSala() {
		SalaDeAula maior = null;
		for (SalaDeAula sala : salas) {
			if (sala != null && !sala.isReservado()) {
				if (maior == null || sala.getCapacidade() > maior.getCapacidade()) {
					maior = sala;
				}
			}
		}
		return maior;
	}

	@Override
	public String toString() {
		return "Universidade: " + nome;
	}
}
