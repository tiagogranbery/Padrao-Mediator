package mediator;

import java.util.ArrayList;
import java.util.List;

public class CentralPedidos implements Mediator {

    private List<Setor> setores = new ArrayList<>();

    public void adicionarSetor(Setor setor) {
        setores.add(setor);
    }

    @Override
    public void enviarMensagem(String mensagem, Setor remetente) {

        for (Setor setor : setores) {

            if (setor != remetente) {
                setor.receber(mensagem);
            }
        }
    }
}