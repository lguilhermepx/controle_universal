package controle.invokers;

import controle.commands.Command;

public class ControleRemoto {
    private Command slot;

    public void setCommand(Command command) {
        this.slot = command;
    }

    public void botaoPressionado() {
        if (slot != null) {
            slot.execute();
        }
    }
}