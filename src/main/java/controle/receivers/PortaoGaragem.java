package controle.receivers;

public class PortaoGaragem {
    private boolean aberto = false;

    public void abrir() {
        this.aberto = true;
        System.out.println("Portão abrindo");
    }

    public void fechar() {
        this.aberto = false;
        System.out.println("Portão fechando");
    }

    public boolean isAberto() {
        return aberto;
    }
}