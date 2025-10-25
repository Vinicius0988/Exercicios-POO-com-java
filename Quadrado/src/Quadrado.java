public class Quadrado {
    int lado;

    public Quadrado(int lado) {
        this.lado = lado;
    }

    int calcularArea() {
        int area = this.lado*this.lado;
        return area; 
    }

    int CalcularPerimetro() {
        int perimetro = 4* this.lado;
        return perimetro;
    }

    void imprimir() {
        System.out.println("O lado do quadro e: " + this.lado);
        System.out.println("A area do quadrado e: " + calcularArea());
        System.out.println("O perimetro do quadrado e: " + CalcularPerimetro());
    }
}
