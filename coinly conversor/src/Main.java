import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SearchCoin searchCoin = new SearchCoin();
        Conversion conversion = new Conversion();

        System.out.println("=== Conversor de Moedas ===");

        int option = 0;

        while (option != 7) {
            System.out.println("\nEscolha uma opção:");
            System.out.println("1. USD -> BRL");
            System.out.println("2. BRL -> USD");
            System.out.println("3. EUR -> BRL");
            System.out.println("4. BRL -> EUR");
            System.out.println("5. USD -> EUR");
            System.out.println("6. EUR -> USD");
            System.out.println("7. Sair");

            System.out.print("\nOpção: ");
            option = sc.nextInt();

            if (option == 7) {
                System.out.println("Encerrando o programa.");
                break;
            }

            System.out.print("Digite o valor que deseja converter: ");
            double amount = sc.nextDouble();

            switch (option) {
                case 1 -> conversion.showConversion("USD", "BRL", amount, searchCoin);
                case 2 -> conversion.showConversion("BRL", "USD", amount, searchCoin);
                case 3 -> conversion.showConversion("EUR", "BRL", amount, searchCoin);
                case 4 -> conversion.showConversion("BRL", "EUR", amount, searchCoin);
                case 5 -> conversion.showConversion("USD", "EUR", amount, searchCoin);
                case 6 -> conversion.showConversion("EUR", "USD", amount, searchCoin);
                default -> System.out.println("Opção inválida. Tente novamente.");
            }
        }

        sc.close();
    }
}
