package biblioteca;

public enum StatusItem {
    DISPONIVEL("Disponível"),
    EMPRESTADO("Emprestado"),
    EXTRAVIADO("Extraviado");

    private final String descricao;

    StatusItem(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}