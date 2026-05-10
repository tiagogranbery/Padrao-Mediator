package mediator;

public class Entrega extends Setor {

    public Entrega(Mediator mediator) {
        super(mediator);
    }

    @Override
    public void receber(String mensagem) {
        System.out.println("Entrega recebeu: " + mensagem);
    }
}