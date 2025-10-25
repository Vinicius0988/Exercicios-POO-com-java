import java.util.*;


public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        Triangulo T1 = new Triangulo();
        Triangulo T2 = new Triangulo();

        System.out.println("Digite os 3 lados do triangulo EX: A,B,C");
        T1.A = sc.nextDouble();
        T1.B = sc.nextDouble();
        T1.C = sc.nextDouble();

        System.out.println("Digite os 3 lados do 2º triangulo EX: A,B,C");
        T2.A = sc.nextDouble();
        T2.B = sc.nextDouble();
        T2.C = sc.nextDouble();

        if (T1.CalcularArea()>T2.CalcularArea()) {
            System.out.println("O triangulo 1 tem a maior area");
        } else {
            System.out.println("O triangulo 2 tem a maior area");
        }
    }
}
