public class ClassificacaoCliente {
    public static void main(String[] args) {
        double valorCompras = 2500.00;

        if (valorCompras >= 5000.00) {
            System.out.println("Categoria: Cliente Ouro");
        } else if (valorCompras >= 2000.00) {
            System.out.println("Categoria: Cliente Prata");
        } else {
            System.out.println("Categoria: Cliente Bronze");
        }
    }
}
