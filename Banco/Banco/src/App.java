import java.util.*;


public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        Banco minhaConta = new Banco();

        boolean rodando = true; 

        System.out.println("---- Inicio do Programa ----");

        while (rodando) {
           System.out.println(
            "------------------------------------\n" +
            "Qual operacao deseja realizar?\n" +
            "Digite 1 para Registrar\n" +
            "Digite 2 para Sacar\n" +
            "Digite 3 para Depositar\n" +
            "Digite 4 para Status da conta" +
            "Digite 5 para Sair");

            int opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Digite o nº da conta");
                    int numeroconta = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Digite seu nome");
                    String nome = sc.nextLine();
                    System.out.println("Digite o deposito inicial (opconal)");
                    double saldo = sc.nextDouble();
                    minhaConta.registar(numeroconta, nome, saldo);
                    break;
                case 2:
                    System.out.println("Digite o valor que gostara de sacar");
                    double valorSacado = sc.nextDouble();
                    minhaConta.sacar(valorSacado);
                    break;
                case 3:
                    System.out.println("Digite o  valor que gostaria de depositar");
                    double valorDepositado = sc.nextDouble();
                    minhaConta.depositar(valorDepositado);
                    break;
                case 4:
                    System.out.println(minhaConta);
                    break;
                case 5:
                    rodando = false;
                    System.out.println("---- Fim do Programa ----");
                    break;
                default:
                    System.out.println("Operacao invalida. Tente novamente.");
            }
        }
        sc.close();
    }
}
