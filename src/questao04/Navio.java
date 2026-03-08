package questao04;

public class Navio implements Transporte{
    @Override
    public double calcularFrete(double peso) {
        return peso * 2.0;
    }
}
