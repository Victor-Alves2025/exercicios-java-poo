import java.util.ArrayList;

public class Pedido {
    private ArrayList<ItemPedido> itens = new ArrayList<>();

    public void adicionarItem(Produto p, int q) {
        itens.add(new ItemPedido(p, q));
    }

    public double valorTotal() {
        double soma = 0;
        for (ItemPedido ip : itens) soma += ip.getSubtotal();
        return soma;
    }

    public void imprimirResumo() {
        System.out.println("Resumo do pedido:");
        for (ItemPedido ip : itens) System.out.println(" - " + ip);
        System.out.println("Total: R$" + valorTotal());
    }
}
