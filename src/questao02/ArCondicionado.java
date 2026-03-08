package questao02;

public class ArCondicionado extends Dispositivo implements Controle {
    public ArCondicionado(int id, String local) {
        super(id, local);
    }

    @Override
    public void ligar() {
        System.out.println("ar-condicionado " + getId() + " do" + getLocal() + " ligado");
    }

    @Override
    public void desligar() {
        System.out.println("Ar-condicionado " + getId() + "do " + getLocal() + " desligado");
    }
}
