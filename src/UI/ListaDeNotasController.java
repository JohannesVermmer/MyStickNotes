package UI;

import Entities.Controller.Menu;
import Entities.Model.Nota;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

import java.io.IOException;

public class ListaDeNotasController extends BaseWindowController {

    @FXML
    private ListView<Nota> listViewNotas;
    private Menu menu;

    VerNotaController verNotaController;

    public ListaDeNotasController() {
        this.menu = new Menu();
        this.verNotaController = new VerNotaController();
    }

    @FXML
    public void initialize() {
        carregarNotas();

       listViewNotas.setOnMouseClicked(mouseEvent -> {
           if (mouseEvent.getClickCount() == 2) {
               Nota notaSelecionada = listViewNotas.getSelectionModel().getSelectedItem();
               if (notaSelecionada != null) {
                   try {
                       abrirNota(notaSelecionada, notaSelecionada.getNome(), notaSelecionada.getConteudo());
                   } catch (Exception e) {
                       throw new RuntimeException(e);
                   }
               }
           }
       });
    }

    private void abrirNota(Nota nota, String nome, String conteudo) throws Exception {
        FXMLLoader loader =
                new FXMLLoader(getClass().getResource("/UI/VerNotaView.fxml"));
        Parent root = loader.load();

        VerNotaController controller = loader.getController();
        controller.setNota(nota);

        Stage stage = new Stage();
        stage.setTitle(nome);
        controller.genericStyleWindow(stage, root);
        controller.habilitarDrag(root);
        stage.show();
    }

    private void carregarNotas() {
        menu = new Menu();

        ObservableList<Nota> notas =
                FXCollections.observableArrayList(
                        menu.getListarNotas().listar()
                );
        listViewNotas.setItems(notas);
    }

    @FXML
    private void atualizarLista() {
        carregarNotas();
    }

    @FXML
    private void novaNota() throws IOException {
        FXMLLoader loader =
                new FXMLLoader(getClass().getResource("/UI/novaNotaView.fxml"));
        Parent root = loader.load();

        NovaNotaController controller = loader.getController();

        Stage stage = new Stage();
        stage.setTitle("Nova nota");
        controller.genericStyleWindow(stage, root);
        controller.habilitarDrag(root);
        stage.show();

    }
}
