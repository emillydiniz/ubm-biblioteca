package petshop;

public class Cachorro extends Animal {
    public void enterrarosso() {
        System.out.println("enterrando o osso...");
    }

    @Override
    public void fazerSom() {
        System.out.println("Au au!");
    }
}