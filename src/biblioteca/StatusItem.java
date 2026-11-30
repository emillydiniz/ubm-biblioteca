package biblioteca;

public enum StatusItem {
    DISPONIVEL("Disponível"),
    EMPRESTADO("Emprestado"),
    RESERVADO("Reservado"),
    EM_MANUTENCAO("Em manutenção"),
    EXTRAVIADO("Extraviado");

    private final String descricao;

    StatusItem(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public boolean permiteEmprestimo() {
        return this == DISPONIVEL;
    }
}