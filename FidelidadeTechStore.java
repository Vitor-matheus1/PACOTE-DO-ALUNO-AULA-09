import java.util.Scanner;

public class FidelidadeTechStore {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite o valor acumulado de compras do cliente (R$): ");
        double valorAcumulado = leitor.nextDouble();

        String categoria;

        if (valorAcumulado > 5000.00) {
            categoria = "Ouro";
        } else if (valorAcumulado > 2000.00) {
            categoria = "Prata";
        } else {
            categoria = "Bronze";
        }

        System.out.println("--- Resultado da Análise TechStore ---");
        System.out.printf("Valor acumulado: R$ %.2f%n", valorAcumulado);
        System.out.println("Categoria atribuída: Cliente " + categoria);

        leitor.close();
    }
}
