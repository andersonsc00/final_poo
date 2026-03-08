package questao03;

public class Navio implements Transporte {
    @Override
    public double calcularCusto(double peso) {
        return peso * 2.0;
    }
}
