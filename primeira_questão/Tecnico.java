package primeira_questão;
public class Tecnico extends Assistente {
    private double bonus;

    public Tecnico(String nome, double salario, int matricula, double bonus) {
        super(nome, salario, matricula);
        this.bonus = bonus;
    }

    public double getBonus() { return bonus; }
    public void setBonus(double bonus) { this.bonus = bonus; }

    @Override
    public double ganhoAnual() {
        return (salario + bonus) * 12;
    }
}