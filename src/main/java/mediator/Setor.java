package mediator;

public abstract class Setor {

    protected Mediator mediator;

    public Setor(Mediator mediator) {
        this.mediator = mediator;
    }

    public void enviar(String mensagem) {
        mediator.enviarMensagem(mensagem, this);
    }

    public abstract void receber(String mensagem);
}