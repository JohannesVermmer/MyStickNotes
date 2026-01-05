package Entities.State;

import Entities.Controller.Menu;

public interface EstadoMenu {

    public void processarOpcaoEstado(Menu menu, char opcao) throws Exception;
}
