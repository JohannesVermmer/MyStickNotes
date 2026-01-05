package Entities.State;

import Entities.Controller.Menu;

public class MenuEmEdicao implements EstadoMenu {

    public static final MenuEmEdicao INSTANCE = new MenuEmEdicao();

    @Override
    public void processarOpcaoEstado(Menu menu, char opcao) {

    }
}
