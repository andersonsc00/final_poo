package questao04;

public class Caminhao implements Transporte{
    @Override
    public double calcularFrete(double peso) {
        return peso * 5.0;
    }
}
