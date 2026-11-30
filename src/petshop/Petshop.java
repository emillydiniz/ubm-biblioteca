package petshop;

public class PetShop {
    public static void main(String[] args) {
        Cachorro meuCachorro = new Cachorro();
        meuCachorro.cor = "branco";
        meuCachorro.peso = 15;

        Gato gatoDaVizinha = new Gato();
        gatoDaVizinha.cor = "malhado";
        gatoDaVizinha.peso = 5;

        meuCachorro.comer();
        meuCachorro.enterrarosso(); // herdado de Animal / só o Cachorro sabe

        gatoDaVizinha.subirEmArvore(); // só o Gato sabe

        // Polimorfismo: a MESMA chamada, comportamentos diferentes
        Animal a1 = meuCachorro;
        Animal a2 = gatoDaVizinha;
        
        a1.fazerSom(); // Au au!
        a2.fazerSom(); // Miau!
    }
}