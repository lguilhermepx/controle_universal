package controle;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import controle.commands.AbrirPortaoCommand;
import controle.commands.Command;
import controle.commands.LigarLuzCommand;
import controle.invokers.ControleRemoto;
import controle.receivers.Luz;
import controle.receivers.PortaoGaragem;

@DisplayName("Testes do Padrão Command - Controle Universal")
class ControleUniversalTest {

    @Test
    @DisplayName("Deve ligar a luz quando o botão for pressionado")
    void deveLigarALuz() {
        Luz luzDaSala = new Luz();
        Command comandoLigar = new LigarLuzCommand(luzDaSala);
        ControleRemoto controle = new ControleRemoto();

        // configura o controle com o comando específico
        controle.setCommand(comandoLigar);

        // garante que começa desligada
        assertFalse(luzDaSala.isLigada(), "A luz deveria iniciar desligada");
        controle.botaoPressionado();
        assertTrue(luzDaSala.isLigada(), "A luz deveria estar ligada após o comando");
    }

    @Test
    @DisplayName("Deve abrir o portão quando o botão for pressionado")
    void deveAbrirPortao() {
        // 1. Arrange
        PortaoGaragem portao = new PortaoGaragem();
        Command comandoAbrir = new AbrirPortaoCommand(portao);
        ControleRemoto controle = new ControleRemoto();

        controle.setCommand(comandoAbrir);

        assertFalse(portao.isAberto(), "O portão deveria iniciar fechado");
        controle.botaoPressionado();
        assertTrue(portao.isAberto(), "O portão deveria estar aberto após o comando");
    }

    @Test
    @DisplayName("Não deve quebrar se o botão for pressionado sem comando (Null Safety)")
    void naoDeveFalharSemComando() {
        ControleRemoto controle = new ControleRemoto();


        // verifica se o metodo executa sem lançar NullPointerException
        assertDoesNotThrow(() -> controle.botaoPressionado(),
                "O controle não deve lançar erro se nenhum comando for definido");
    }
}