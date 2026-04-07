package quarta_questão;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Ingresso ===");
        Ingresso ingresso = new Ingresso(50.0);
        ingresso.imprimeValor();

        System.out.println("\n=== Normal ===");
        Normal normal = new Normal(30.0);
        normal.imprimeValor();
        normal.imprimeNormal();

        System.out.println("\n=== VIP ===");
        VIP vip = new VIP(100.0, 50.0);
        vip.imprimeValor();
        System.out.printf("Valor VIP: R$ %.2f%n", vip.getValorVIP());

        System.out.println("\n=== Camarote Inferior ===");
        CamaroteInferior inferior = new CamaroteInferior(150.0, 75.0, "Setor A - Fila 1");
        inferior.imprimeValor();
        System.out.printf("Valor VIP: R$ %.2f%n", inferior.getValorVIP());
        inferior.imprimeLocalizacao();

        System.out.println("\n=== Camarote Superior ===");
        CamaroteSuperior superior = new CamaroteSuperior(150.0, 75.0, 100.0);
        superior.imprimeValor();
        System.out.printf("Valor VIP: R$ %.2f%n", superior.getValorVIP());
        System.out.printf("Valor Ingresso Total: R$ %.2f%n", superior.getValorIngresso());
    }
}
