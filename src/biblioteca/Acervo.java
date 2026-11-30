package biblioteca;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Acervo {
    private final List<ItemAcervo> itens = new ArrayList<>();

    public void adicionar(ItemAcervo item) {
        itens.add(item);
    }

    public boolean remover(ItemAcervo item) {
        return itens.remove(item);
    }

    public boolean contem(ItemAcervo item) {
        return itens.contains(item);
    }

    public int tamanho() {
        return itens.size();
    }

    public ItemAcervo buscarPorTitulo(String titulo) {
        for (ItemAcervo item : itens) {
            if (item.getTitulo().equalsIgnoreCase(titulo)) {
                return item;
            }
        }
        return null;
    }

    public void ordenarPorTitulo() {
        Collections.sort(itens);
    }

    public void ordenarPorAno() {
        Comparator<ItemAcervo> porAno = (a, b) -> Integer.compare(a.getAnoPublicacao(), b.getAnoPublicacao());
        Collections.sort(itens, porAno);
    }

    public Map<String, Integer> contarPorTipo() {
        Map<String, Integer> contagem = new HashMap<>();
        for (ItemAcervo item : itens) {
            String tipo = item.getTipo();
            contagem.put(tipo, contagem.getOrDefault(tipo, 0) + 1);
        }
        return contagem;
    }

    public List<ItemAcervo> getItens() {
        return new ArrayList<>(itens);
    }

    public void exibirResumo() {
        for (ItemAcervo item : itens) {
            System.out.println(item + " | " + item.calcularPrazoDevolucao() + " dias");
        }
    }
}