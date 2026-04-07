package quarta_questão;

public class CamaroteSuperior extends VIP {
    private double adicionalSuperior;

    public CamaroteSuperior(double valor, double adicional, double adicionalSuperior) {
        super(valor, adicional);
        this.adicionalSuperior = adicionalSuperior;
    }

    public double getValorIngresso() {
        return valor + adicional + adicionalSuperior;
    }
}
