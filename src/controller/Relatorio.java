package controller;

import java.awt.Desktop;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;
import model.Trabalho;
import controller.*;
import view.Principal;
import java.nio.file.Path;

public class Relatorio {
    public static void gerarArquivo(String[][] matriz, Path c) {
        String nomeUsuario = System.getProperty("user.name");
        String caminho;
        caminho = c.toString();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(caminho, false));) {
            
            bw.write("Codigo; Categoria; Eixo Tematico; Local; Titulo; Instituicao; Orientador; Estudante 1; Presenca 1; Estudante 2; Presenca 2; Estudante 3; Presenca 3");
            bw.newLine();

            // Percorre cada linha da matriz e junta as colunas com ";"
            for (int i = 0; i < matriz.length; i++) {
                String linha = String.join("; ", matriz[i]);
                bw.write(linha);
                bw.newLine(); // Pula para a próxima linha
            }

            // Garante que tudo foi gravado antes de abrir o arquivo
            bw.flush(); 

            //Desktop.getDesktop().open(new File("C:\\Users\\" + nomeUsuario + "\\OneDrive\\Desktop\\trabalhos_cientificos_ensino_fundamental_venancio_aires.csv"));
        } catch (Exception e) {
            System.out.println("erro" + e); 
        }
    }
}
