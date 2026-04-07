package terceira_questão;

import java.util.LinkedList;
import java.util.Queue;

public class Lavajato {
    private Queue<Atendimento> atendimentos = new LinkedList<>();

    public void atender(String servico, Veiculo veiculo) {
        atendimentos.add(new Atendimento(servico, veiculo));
        System.out.println("Atendimento agendado: " + servico + " | Placa: " + veiculo.getPlaca());
    }

    public void executarProximoServico() {
        Atendimento proximo = atendimentos.poll();
        if (proximo == null) {
            System.out.println("Nenhum atendimento na fila.");
            return;
        }
        System.out.println("Executando serviço: " + proximo.getServico()
                + " | Placa: " + proximo.getVeiculo().getPlaca()
                + " | Cor: " + proximo.getVeiculo().getCor());
    }
}
