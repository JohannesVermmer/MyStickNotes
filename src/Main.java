import Entities.Controller.Menu;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Menu menu = new Menu();

        char opcao = '.';
        while (opcao != '!') {
            //System.out.println(menu.dinamismoOpcoes());
            System.out.print("\nEscolha: ");
            opcao = sc.next().charAt(0);
            menu.setOpcao(opcao);
            menu.processarOpcao();
        }

        sc.close();
    }
}