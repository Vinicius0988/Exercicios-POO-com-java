import java.util.*;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        Produto P1 = new Produto();

        boolean rodando = true; 

        System.out.println("---- Inicio do Programa ----");

        while (rodando) {
           System.out.println(
            "------------------------------------\n" +
            "Qual operacao deseja realizar?\n" +
            "Digite 1 para cadastrar\n" +
            "Digite 2 para Adicionar\n" +
            "Digite 3 para Retirar\n" +
            "Digite 4 para Status da conta\n" +
            "Digite 5 para Sair");

            int opcao = sc.nextInt();

            switch (opcao) {
                case 1: 
                    sc.nextLine();
                    System.out.println("Digite o nome do produto");
                    String nome = sc.nextLine();
                    System.out.println("Digite o valor do produto");
                    double preco = sc.nextDouble();
                    System.out.println("Digite a quantidade");
                    int quantidade = sc.nextInt();
                    P1.cadastrar(nome, preco, quantidade);
                    break;
                case 2:
                    System.out.println("Digite a quantidade que deseja adicionar");
                    quantidade = sc.nextInt();
                    P1.entradaEstoque(quantidade);
                    break;
                case 3:
                    System.out.println("Digite a quantidade que deseja retirar");
                    quantidade = sc.nextInt();
                    P1.saidaEstoque(quantidade);
                    break;
                case 4:
                    System.out.println(P1);
                    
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
