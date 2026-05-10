package mediator;

import org.junit.jupiter.api.Test;

public class MediatorTest {

    @Test
    void deveExecutarFluxoSemErro() {

        // Criando mediador
        CentralPedidos mediator = new CentralPedidos();

        // Criando setores
        Atendimento atendimento =
                new Atendimento(mediator);

        Cozinha cozinha =
                new Cozinha(mediator);

        Entrega entrega =
                new Entrega(mediator);

        // Registrando setores
        mediator.adicionarSetor(atendimento);
        mediator.adicionarSetor(cozinha);
        mediator.adicionarSetor(entrega);

        // Executando comunicação
        atendimento.enviar("Pedido Teste");

        cozinha.enviar("Pedido pronto");

        entrega.enviar("Pedido entregue");
    }
}