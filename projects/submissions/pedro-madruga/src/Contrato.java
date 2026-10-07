public class Contrato {
    private double salarioBase;
    private int duracaoMeses;

    public Contrato(double salarioBase, int duracaoMeses) {
        if (salarioBase <= 0) {
            throw new IllegalArgumentException("O salário base deve ser maior que zero.");
        }
        if (duracaoMeses <= 0) {
            throw new IllegalArgumentException("A duração do contrato deve ser de no mínimo 1 mês.");
        }
        this.salarioBase = salarioBase;
        this.duracaoMeses = duracaoMeses;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public int getDuracaoMeses() {
        return duracaoMeses;
    }
}