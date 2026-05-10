package mediator;

public class Main {

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("   HAMBURGUERIA - MEDIATOR");
        System.out.println("==================================\n");

        // Criando o mediador
        CentralPedidos mediator = new CentralPedidos();

        // Criando os setores
        Atendimento atendimento = new Atendimento(mediator);
        Cozinha cozinha = new Cozinha(mediator);
        Entrega entrega = new Entrega(mediator);

        // Registrando setores no mediador
        mediator.adicionarSetor(atendimento);
        mediator.adicionarSetor(cozinha);
        mediator.adicionarSetor(entrega);

        System.out.println("Fluxo de comunicação iniciado...\n");

        // Atendimento envia pedido
        System.out.println("ATENDIMENTO:");
        atendimento.enviar("Novo pedido: X-Bacon");
        System.out.println();

        // Cozinha responde
        System.out.println("COZINHA:");
        cozinha.enviar("Pedido pronto para entrega");
        System.out.println();

        // Entrega responde
        System.out.println("ENTREGA:");
        entrega.enviar("Pedido entregue ao cliente");
        System.out.println();

        System.out.println("==================================");
        System.out.println(" Fluxo finalizado com sucesso!");
        System.out.println("==================================");
    }
}