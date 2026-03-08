package questao02;

public abstract class Dispositivo {
    private int id;
    private String local;

    public Dispositivo(int id, String local) {
        this.id = id;
        this.local = local;
    }

    public String getLocal() {
        return local;
    }

    public int getId() {
        return id;
    }
}
