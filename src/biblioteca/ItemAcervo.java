package biblioteca;

import java.util.Objects;

public abstract class ItemAcervo implements Emprestavel, Comparable<ItemAcervo> {
    private final String titulo;
    private final int anoPublicacao;
    private StatusItem status;
    private static int totalItens = 0;

    public ItemAcervo(String titulo) {
        this(titulo, 0);
    }

    public ItemAcervo(String titulo, int anoPublicacao) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Titulo obrigatorio");
        }
        if (anoPublicacao < 0) {
            throw new IllegalArgumentException("Ano invalido: " + anoPublicacao);
        }
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
        this.status = StatusItem.DISPONIVEL;
        totalItens++;
    }

    public abstract String getTipo();
    
    @Override
    public abstract int calcularPrazoDevolucao();

    @Override
    public boolean isDisponivel() {
        return status == StatusItem.DISPONIVEL;
    }

    @Override
    public void emprestar() {
        if (isDisponivel()) {
            this.status = StatusItem.EMPRESTADO;
        }
    }

    @Override
    public void devolver() {
        this.status = StatusItem.DISPONIVEL;
    }

    public void registrarExtravio() {
        this.status = StatusItem.EXTRAVIADO;
        System.out.println(titulo + " registrado como extraviado");
    }

    public void exibirFicha() {
        System.out.println("Tipo    : " + getTipo());
        System.out.println("Titulo  : " + titulo);
        System.out.println("Ano     : " + anoPublicacao);
        System.out.println("Status  : " + status.getDescricao());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ItemAcervo outro = (ItemAcervo) obj;
        return titulo.equals(outro.titulo) && anoPublicacao == outro.anoPublicacao;
    }

    @Override
    public int hashCode() {
        return Objects.hash(titulo, anoPublicacao);
    }

    @Override
    public int compareTo(ItemAcervo outro) {
        int porTitulo = titulo.compareTo(outro.titulo);
        if (porTitulo != 0) {
            return porTitulo;
        }
        return Integer.compare(anoPublicacao, outro.anoPublicacao);
    }

    @Override
    public String toString() {
        return titulo + " (" + anoPublicacao + ")";
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public StatusItem getStatus() {
        return status;
    }

    public static int getTotalItens() {
        return totalItens;
    }
}