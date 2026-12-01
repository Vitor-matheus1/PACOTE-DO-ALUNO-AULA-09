public class AprovacaoPedido {
    public static void main(String[] args) {
        int estoque = 5;

        if (estoque > 0) {
            System.out.println("Pedido aprovado! Produto disponível em estoque.");
        } else {
            System.out.println("Pedido recusado! Produto esgotado.");
        }
    }
}
