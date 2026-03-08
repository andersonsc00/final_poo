package questao02;

public class SensorPresenca extends Dispositivo{
    public SensorPresenca(int id, String local) {
        super(id, local);
    }

    public void lerDados() {
        System.out.println("Sensor " + getId() + " localizado no " + getLocal());
    }

}
