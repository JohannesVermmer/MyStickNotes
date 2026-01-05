package Entities.Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class DeletarNotaService {

    public void deletaNota() throws IOException {
        Path pasta = Paths.get("C:\\Users\\Kevin Cesar\\IdeaProjects\\Remocao\\src\\Saida");

        try (DirectoryStream<Path> stream = Files.newDirectoryStream(pasta)) {
            String caminhoEArquivo = pasta  + "\\texte.txt";
            System.out.print("Arquivo '%s' deletado com sucesso!");
            Files.deleteIfExists(Path.of(caminhoEArquivo));
        }
    }
}
