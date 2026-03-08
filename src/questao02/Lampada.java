package questao02;

public class Lampada extends Dispositivo implements Controle {
    public Lampada(int id, String local) {
        super(id, local);
    }

    @Override
    public void ligar() {
        System.out.println("Lâmpada "+ getId() + " do " + getLocal() + " ligada");
    }

    @Override
    public void desligar() {
        System.out.println("Lâmpada " + getId() + " do" + getLocal() + " desligada");
    }
}
