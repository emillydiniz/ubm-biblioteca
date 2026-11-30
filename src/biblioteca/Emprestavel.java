package biblioteca;

public interface Emprestavel {
    int PRAZO_MAXIMO_DIAS = 30;

    int calcularPrazoDevolucao();
    boolean isDisponivel();
    boolean estaDisponivel();
    void emprestar(Usuario usuario);
    void devolver();
}