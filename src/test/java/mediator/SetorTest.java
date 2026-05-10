package mediator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SetorTest {

    @Test
    void deveCriarSetoresCorretamente() {

        CentralPedidos mediator =
                new CentralPedidos();

        Atendimento atendimento =
                new Atendimento(mediator);

        Cozinha cozinha =
                new Cozinha(mediator);

        Entrega entrega =
                new Entrega(mediator);

        assertNotNull(atendimento);
        assertNotNull(cozinha);
        assertNotNull(entrega);
    }
}