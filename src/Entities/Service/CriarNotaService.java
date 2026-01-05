package Entities.Service;

import Entities.Model.Nota;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class CriarNotaService {
    private Nota nota;

    public CriarNotaService() {
        this.nota = new Nota();
    }

    public Nota getNota() {
        return nota;
    }

    public void salvaNota(String path, Nota nota) {
        StringBuilder sbNew = new StringBuilder();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
            sbNew.append(nota.getNome()).append('\n');
            sbNew.append(nota.getConteudo());
            bw.write(sbNew.toString());
        } catch (IOException e) {
            System.out.println("Erro ao salvar o arquivo: " + e.getMessage());
        }
    }
}