package UI;

import Entities.Controller.Menu;
import Entities.Enum.MenuOpcoesEnum;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

import java.sql.Timestamp;

public class NovaNotaController extends BaseWindowController {
    @FXML
    private TextArea nomeNovaNota;
    @FXML
    private TextArea conteudoNovaNota;

    private Menu menu;

    public NovaNotaController() {
        menu = new Menu();
    }

    public TextArea getNomeNovaNota() {
        return nomeNovaNota;
    }

    public void setNomeNovaNota(TextArea nomeNovaNota) {
        this.nomeNovaNota = nomeNovaNota;
    }

    public TextArea getConteudoNovaNota() {
        return conteudoNovaNota;
    }

    public void setConteudoNovaNota(TextArea conteudoNovaNota) {
        this.conteudoNovaNota = conteudoNovaNota;
    }

    @FXML
    public void criaNota() {
        System.out.println(nomeNovaNota.getText());
        System.out.println(conteudoNovaNota.getText());
        menu.salvarNota(nomeNovaNota.getText(), conteudoNovaNota.getText());
    }

    @FXML
    public void cancelar() {
        stage.close();
    }
}
