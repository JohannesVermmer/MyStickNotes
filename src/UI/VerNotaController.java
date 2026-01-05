package UI;

import Entities.Model.Nota;
import javafx.fxml.FXML;

import javafx.scene.control.TextArea;

public class VerNotaController extends BaseWindowController{

    @FXML
    private TextArea nomeNota;
    @FXML
    private TextArea conteudoNota;

    private Nota nota;

    public void setNota(Nota nota) {
        this.nota = nota;
        nomeNota.setText(nota.getNome());
        conteudoNota.setText(nota.getConteudo());
        nomeNota.setEditable(false);
        conteudoNota.setEditable(false);
    }

}
