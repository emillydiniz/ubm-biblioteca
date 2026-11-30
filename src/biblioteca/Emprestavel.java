package biblioteca;

public interface Emprestavel {
    int PRAZO_MAXIMO_DIAS = 30; // public static final implícito

    int calcularPrazoDevolucao();
    boolean isDisponivel();
    void emprestar();
    void devolver();
}