package questao03;

public class CalculadoraFrete {
    public void calcular(Transporte t, double peso) {
        System.out.println("Frete: " + t.calcularCusto(peso));
    }
}
