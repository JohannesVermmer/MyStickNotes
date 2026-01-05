package Entities.Service;

import Entities.Model.Nota;
import javafx.fxml.FXML;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class ListarNotas {

    private List<Nota> notas = new ArrayList<>();
    private Nota nota;
    public ListarNotas() {
        this.nota = new Nota();
    }

    public List<Nota> listar() {
        Path pastaDiretorio = Paths.get("C:\\Users\\Kevin Cesar\\IdeaProjects\\MyStickNotes\\src\\Saida");
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(pastaDiretorio)) {
            for (Path arquivo : stream) {
                if (! Files.isDirectory(arquivo)) {
                    List<String> linhas = Files.readAllLines(arquivo);

                    if (linhas.isEmpty()) continue;

                    String nome = linhas.get(0);
                    String conteudo = String.join("\n", linhas.subList(1, linhas.size()));

                    Nota nota = new Nota(nome, conteudo);

                    notas.add(nota);
                }
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return notas;
    }
}
