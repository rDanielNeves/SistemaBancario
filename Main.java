import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o nome do titular: ");
        String nome = scanner.nextLine();
        Conta conta = new Conta(nome);

        int opcao;

        do{
            System.out.println("\n -Menu-");
            System.out.println("1 - Ver saldo");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("0 - Sair");
            System.out.println("Escolha: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    conta.exibirSaldo();
                    break;

                case 2:
                    System.out.println("Valor para depositar: ");
                    double deposito = scanner.nextDouble();
                    conta.depositar(deposito);
                    break;

                case 3:
                    System.out.println("Valor para sacar: ");
                    double saque = scanner.nextDouble();
                    conta.sacar(saque);
                    break;
            }
        } while (opcao != 0);
        System.out.println("Obrigado por usar o sistema!");
        
        scanner.close();
    }
}