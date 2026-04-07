package quarta_questão;

public class Ingresso {
    protected double valor;

    public Ingresso(double valor) {
        this.valor = valor;
    }

    public void imprimeValor() {
        System.out.printf("Valor: R$ %.2f%n", valor);
    }
}
