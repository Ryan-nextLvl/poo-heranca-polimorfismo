package segunda_questão;

public class Main {
    public static void main(String[] args) {
        Cachorro cachorro = new Cachorro("Rex");
        System.out.println(cachorro.caminhar());
        System.out.println(cachorro.late());

        Gato gato = new Gato("Mimi");
        System.out.println(gato.caminhar());
        System.out.println(gato.mia());
    }
}
