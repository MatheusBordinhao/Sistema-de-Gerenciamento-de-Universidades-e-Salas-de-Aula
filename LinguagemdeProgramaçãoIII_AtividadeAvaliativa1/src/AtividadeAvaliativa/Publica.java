package AtividadeAvaliativa;

public class Publica extends Universidade {
    private String estado;

    public Publica(String nome, int quantidadeSalas, String estado) {
        super(nome, quantidadeSalas);
        this.estado = estado;
    }

    public String getEstado() {
        return estado;
    }

    @Override
    public String toString() {
        return super.toString() + " (Pública - Estado: " + estado + ")";
    }
}
