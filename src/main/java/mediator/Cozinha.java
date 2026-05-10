package mediator;

public class Cozinha extends Setor {

    public Cozinha(Mediator mediator) {
        super(mediator);
    }

    @Override
    public void receber(String mensagem) {
        System.out.println("Cozinha recebeu: " + mensagem);
    }
}