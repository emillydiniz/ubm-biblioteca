package biblioteca;

public class SalaEstudo implements Emprestavel {
    private String identificacao;
    private StatusItem status;

    public SalaEstudo(String identificacao) {
        this.identificacao = identificacao;
        this.status = StatusItem.DISPONIVEL;
    }

    @Override
    public int calcularPrazoDevolucao() {
        return 1; // empréstimo diário
    }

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

    public void exibirDados() {
        System.out.println("Sala    : " + identificacao);
        System.out.println("Status  : " + status.getDescricao());
    }

    public String getIdentificacao() {
        return identificacao;
    }
}