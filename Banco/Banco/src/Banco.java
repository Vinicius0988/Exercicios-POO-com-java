public class Banco {
    private int numeroconta;
    private String nome;
    private double saldo;

    public void sacar(double valorSacado) {
        int taxa = 5;
        double saldoFinal = this.saldo - taxa - valorSacado;
        this.saldo = saldoFinal;
        System.out.println("Saque realizado! Saldo atual: " + saldo);
    }

    public void depositar(double valorDepositado) {
        double saldoFinal = this.saldo + valorDepositado;
        this.saldo = saldoFinal;
        System.out.println("Depósito realizado! Saldo atual: " + saldo);
    }

    public void registar(int numeroconta, String nome, double saldo) {
        this.nome = nome;
        this.numeroconta = numeroconta;
        this.saldo = saldo;
        System.out.println("Conta registrada com sucesso!");
    }

    @Override
    public String toString() {
    return "Conta nº: " + numeroconta +
           " | Titular: " + nome +
           " | Saldo: R$ " + String.format("%.2f", saldo);
    }
}