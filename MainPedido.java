public class MainPedido {
    public static void main(String[] args) {
        Produto p1 = new Produto("Teclado", 120.0);
        Produto p2 = new Produto("Mouse", 60.0);
        Pedido pedido = new Pedido();
        pedido.adicionarItem(p1, 1);
        pedido.adicionarItem(p2, 2);
        pedido.imprimirResumo();
    }
}
