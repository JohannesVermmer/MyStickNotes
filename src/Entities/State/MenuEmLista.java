package Entities.State;

import Entities.Enum.EstadoMenuEnum;
import Entities.Controller.Menu;

public class MenuEmLista implements EstadoMenu {

    public static final MenuEmLista INSTANCE = new MenuEmLista();

    private MenuEmLista(){}

    @Override
    public void processarOpcaoEstado(Menu menu, char opcao) throws Exception {
       switch (opcao) {
           case '1':
               menu.deletarNota();
               menu.setEstado(MenuEmLista.INSTANCE, EstadoMenuEnum.LISTA);
               break;
           case '2':
               //
               menu.editarNota();
               menu.setEstado(MenuInicial.INSTANCE, EstadoMenuEnum.INICIAL);
               break;
           case '0':
               menu.setEstado(MenuInicial.INSTANCE, EstadoMenuEnum.INICIAL);
       }
    }
}
