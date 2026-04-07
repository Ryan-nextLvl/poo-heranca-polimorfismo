package terceira_questão;

public class Main {
    public static void main(String[] args) {
        CarroDePasseio carro = new CarroDePasseio();
        carro.setCor("Vermelho");
        carro.setPlaca("ABC-1234");

        Motocicleta moto = new Motocicleta();
        moto.setCor("Preto");
        moto.setPlaca("XYZ-5678");

        Caminhonete caminhonete = new Caminhonete();
        caminhonete.setCor("Branco");
        caminhonete.setPlaca("DEF-9999");

        Lavajato lavajato = new Lavajato();
        lavajato.atender("Lavagem completa", carro);
        lavajato.atender("Lavagem simples", moto);
        lavajato.atender("Polimento", caminhonete);

        System.out.println();
        lavajato.executarProximoServico();
        lavajato.executarProximoServico();
        lavajato.executarProximoServico();
    }
}
