package Entities.Controller;

import Entities.Enum.EstadoMenuEnum;
import Entities.Model.Nota;
import Entities.Service.*;
import Entities.State.EstadoMenu;
import Entities.State.MenuInicial;

import java.io.IOException;
import java.util.Calendar;
import java.util.Date;

public class Menu {
    private String pathComArquivo;
    private String pathPasta;
    private Character opcao;

    private EstadoMenuEnum estadoSemantico;
    private EstadoMenu estadoAtual;
    private Nota nota;
    private CriarNotaService criarNotaService;
    private ListarNotas listarNotas;
    private EditarNotas editarNotas;
    DeletarNotaService deletarNotaService;

    public Menu() {
        gerarNomeDeNota();
        this.nota = new Nota();
        this.estadoAtual = MenuInicial.INSTANCE; // Inicia no menu inicial por padrão.
        this.criarNotaService = new CriarNotaService();
        this.listarNotas = new ListarNotas();
        this.editarNotas = new EditarNotas();
        this.deletarNotaService = new DeletarNotaService();
        this.estadoSemantico = EstadoMenuEnum.INICIAL;
    }

    public Character getOpcao() {
        return opcao;
    }

    public void setOpcao(char opcao) {
        this.opcao = opcao;
    }

    public CriarNotaService getCriarNota() {
        return criarNotaService;
    }

    public void setEstado(EstadoMenu estadoAtual, EstadoMenuEnum estadoSemantico) {
        this.estadoAtual = estadoAtual;
        this.estadoSemantico = estadoSemantico;
    }

    public Nota getNota() {
        return nota;
    }

    public String getPathComArquivo() {
        return pathComArquivo;
    }

    public void setPathComArquivo(String pathComArquivo) {
        this.pathComArquivo = pathComArquivo;
    }

    public String getPathPasta() {
        return pathPasta;
    }

    public void setPathPasta(String pathPasta) {
        this.pathPasta = pathPasta;
    }

    //public String dinamismoOpcoes() {
    //    switch (estadoSemantico) {
    //        case EstadoMenuEnum.INICIAL:
    //            return  "[1] Novo - [2] Listar Notas";
    //        case EstadoMenuEnum.LISTA:
    //            return  "[1] Deletar - [2] Editar - [0] Menu inicial";
    //        case EstadoMenuEnum.EDICAO:
    //            return  "[1] Salvar - [2] Cancelar";
    //    }
//
    //    return "[1] Novo - [2] Listar Notas"; // Default
    //}

    public ListarNotas getListarNotas() {
        return listarNotas;
    }

    public void gerarNomeDeNota() {
        StringBuilder sb = new StringBuilder();
        Calendar cal = Calendar.getInstance();
        Date date = new Date();
        cal.setTime(date);

        sb.append("C:\\Users\\Kevin Cesar\\IdeaProjects\\MyStickNotes\\src\\Saida\\")
                .append("nota_")
                .append(cal.get(Calendar.DATE))
                .append("-")
                .append(cal.get(Calendar.HOUR_OF_DAY))
                .append("-"+cal.get(Calendar.MILLISECOND))
                .append(".txt");

        setPathComArquivo(sb.toString());
        setPathPasta("C:\\Users\\Kevin Cesar\\IdeaProjects\\MyStickNotes\\src\\Saida\\");
    }

    public void deletarNota() throws IOException {
        deletarNotaService.deletaNota();
    }

    public void salvarNota(String nomeNota, String conteudoNota) { // Faz parte do processo de criação e edição de nota
        Nota nota = new Nota(nomeNota, conteudoNota);
        criarNotaService.salvaNota(pathComArquivo, nota);
    }

    public void processarOpcao() throws Exception {
        estadoAtual.processarOpcaoEstado(this, opcao);
    }

    // Lista
    public void listarNotas() {
        listarNotas.listar();
    }

    public void editarNota() throws Exception {
        editarNotas.editar(pathPasta, this);
    }
}