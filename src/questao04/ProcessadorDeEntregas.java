package questao04;

public class ProcessadorDeEntregas {
    public void finalizarEntrega(Transporte t, double peso) {
        double custo = t.calcularFrete(peso);
        System.out.println("FInalizando entrega. Custo do frete: R$"+ custo);
    }
}
