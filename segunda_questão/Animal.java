package segunda_questão;

public class Animal {
    private String nome;
    private String raca;

    public Animal() {}

    public Animal(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public String getRaca() {
        return raca;
    }

    public String caminhar() {
        return nome + " está caminhando.";
    }
}
