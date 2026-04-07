package primeira_questão;
public class Main {
    public static void main(String[] args) {

        // Testando Funcionario
        Funcionario f = new Funcionario("Carlos", 3000);
        f.exibeDados();
        System.out.println("Ganho Anual: R$ " + f.ganhoAnual());
        f.addAumento(500);
        System.out.println("Salário após aumento: R$ " + f.salario);

        System.out.println("----------------------------");

        // Testando Tecnico
        Tecnico t = new Tecnico("Ana", 4000, 101, 800);
        t.exibeDados();
        System.out.println("Ganho Anual Técnico: R$ " + t.ganhoAnual());

        System.out.println("----------------------------");

        // Testando Administrativo noturno
        Administrativo a = new Administrativo("João", 3500, 202, "noite", 600);
        a.exibeDados();
        System.out.println("Ganho Anual Administrativo: R$ " + a.ganhoAnual());
    }
}