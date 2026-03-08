package questao01;

public class RegistroPonto {
    private String nomeProfessor;
    private double horasTrabalhadas;

    public void registrar(double horas) {
        if (horas > 0) {
            this.horasTrabalhadas += horas;
            System.out.println(getHorasTrabalhadas());
        } else {
            System.out.println("O saldo não pode ser negativo!");
        }
    }

    public void registrar(double horas, String justificativa) {
        if (horas > 0) {
            this.horasTrabalhadas += horas;
            System.out.println(getHorasTrabalhadas() + ": " + justificativa);
        } else {
            System.out.println("O saldo não pode ser negativo!");
        }
    }

    public String getHorasTrabalhadas() {
        return horasTrabalhadas + "h";
    }
}