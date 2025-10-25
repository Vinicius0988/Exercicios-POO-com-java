public class Triangulo {
    double A;
    Double B;
    Double C;


    public double CalcularP() {
        double P = (A+B+C)/2;
        return P;
    }

    public double CalcularArea() {
        double P = CalcularP();
        double area = Math.sqrt(P*(P-A)*(P-B)*(P-C));
        return area;
    }
}
