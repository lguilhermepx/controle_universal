package controle.receivers;

public class Luz {
    private boolean ligada = false;

    public void ligar() {
        this.ligada = true;
        System.out.println("Luz ligada");
    }

    public void desligar() {
        this.ligada = false;
        System.out.println("Luz desligada");
    }

    public boolean isLigada() {
        return ligada;
    }
}