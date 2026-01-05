package Entities.State;

import Entities.Enum.EstadoMenuEnum;
import Entities.Controller.Menu;

public class MenuInicial implements EstadoMenu {

    public static final MenuInicial INSTANCE = new MenuInicial();

    private MenuInicial() {
    }

    @Override
    public void processarOpcaoEstado(Menu menu, char opcao) {
        switch (opcao) {
            case '1': // Criar nova notaz
                menu.setEstado(MenuInicial.INSTANCE, EstadoMenuEnum.INICIAL);
                //menu.criarNovaNota(menu.getNota().getNome(), menu.getNota().getConteudo());
                //menu.salvarNota(); // Salvar nota Nova...
                break;
            case '2': // Listar
                menu.listarNotas();
                menu.setEstado(MenuEmLista.INSTANCE, EstadoMenuEnum.LISTA);
                break;
        }
    }
}
