public class Produto {
    String nome;
    double preco;
    int quantidade;

    public void cadastrar(String nome, double preco, int quantidade ) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
        System.out.println("Produto cadastrado com sucesso!");
        System.out.println(this.toString());
    }
    public void entradaEstoque(int quantidade) {
        this.quantidade += quantidade;
        System.out.println(this.toString());
    }

    public void saidaEstoque(int Quantidade) {
        this.quantidade -= Quantidade;
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
    return "Produto: " + nome +
           " | Preço: R$ " + String.format("%.2f", preco) +
           " | Quantidade em estoque: " + quantidade;
    }   
}
