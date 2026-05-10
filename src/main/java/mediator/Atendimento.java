package mediator;

public class Atendimento extends Setor {

    public Atendimento(Mediator mediator) {
        super(mediator);
    }

    @Override
    public void receber(String mensagem) {
        System.out.println("Atendimento recebeu: " + mensagem);
    }
}