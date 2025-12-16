package controle.commands;

import controle.receivers.PortaoGaragem;

public class AbrirPortaoCommand implements Command {
    private PortaoGaragem portao;

    public AbrirPortaoCommand(PortaoGaragem portao) {
        this.portao = portao;
    }

    @Override
    public void execute() {
        portao.abrir();
    }
}