package questao03;

public class Caminhao implements Transporte {
    @Override
    public double calcularCusto(double peso) {
        return peso * 5.0;
    }
}
