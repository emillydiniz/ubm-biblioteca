package biblioteca;

public class Jornal extends ItemAcervo {
    private String dataEdicao;
    private String editoria;

    public Jornal(String titulo, int ano, String dataEdicao, String editoria) {
        super(titulo, ano);
        this.dataEdicao = dataEdicao;
        this.editoria = editoria;
    }

    @Override
    public String getTipo() {
        return "Jornal";
    }

    @Override
    public int calcularPrazoDevolucao() {
        return 1; // 1 dia de prazo
    }

    @Override
    public void exibirFicha() {
        super.exibirFicha();
        System.out.println("Data    : " + dataEdicao);
        System.out.println("Editoria: " + editoria);
    }

    public String getDataEdicao() {
        return dataEdicao;
    }

    public String getEditoria() {
        return editoria;
    }
}