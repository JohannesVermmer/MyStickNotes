package Entities.Service;

import Entities.Controller.Menu;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class EditarNotas {

    private String nomeNota = "texte.txt"; // Nome da nota a ser editada baseada no nome do arquvo '.txt'

    public EditarNotas(){}

    public String getNomeNota() {
        return nomeNota;
    }

    public void setNomeNota(String nomeNota) {
        this.nomeNota = nomeNota;
    }

    public void editar(String pathPasta, Menu menu) throws Exception { // Edita o conteúdo
        if (! verificaExistenciaDeNota(nomeNota)) {
            throw new Exception("O arquivo precisa existir para ser editado.");
        } else {
            try (BufferedReader bw = new BufferedReader(new FileReader(pathPasta + "\\" + nomeNota))) {
                StringBuilder sb = new StringBuilder();

                bw.lines().forEach(l -> sb.append(l).append("\n")); // Enquanto tiver linha com conteúdo, é adicionado ao sb.

                System.out.println(sb); // ---> Exibe o conteúdo da nota escolhida.
                System.out.println("Abaixo os novos dados da mesma nota.");

                //menu.criarNovaNota("Novo nome da nota", "Novo conteúdo da nota");
                //menu.salvarNota();

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private boolean verificaExistenciaDeNota(String nomeNota) {
        Path pastaDiretorio = Paths.get("C:\\Users\\Kevin Cesar\\IdeaProjects\\Remocao\\src\\Saida\\", nomeNota);
        return Files.exists(pastaDiretorio) && Files.isRegularFile(pastaDiretorio);
    }
}
