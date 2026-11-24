/*
Autor: Prof. Daniel Pezzi
Data: 22/10/2026
Ação: Classe responsável pelo controle de arquivo CSV.
 */
package controller;

import java.awt.List;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import model.Estudante;
import model.Orientador;
import model.Pessoa;
import model.Trabalho;

public class ManipulacaoDeArquivos {

    // ================================
    // VARIÁVEIS E CONSTANTES
    // ================================
    private static final int QUANTIDADE_COLUNAS = 13;

    // ================================
    // IMPORTAÇÃO DO ARQUIVO CSV
    // ================================
    public ArrayList importarCSV(Path caminho)
            throws IOException {

        // ================================
        // VARIÁVEIS E CONSTANTES
        // ================================
        BufferedReader leitor;
        String linhaDados;
        String[] dados;
        String[][] matriz;
        int quantidadeRegistros;
        int linha;
        int coluna;
        int numeroLinha;

        // ================================
        // INICIALIZAÇÕES
        // ================================
        quantidadeRegistros = 0;

        // ================================
        // PROCESSAMENTO
        // ================================
        // PRIMEIRA LEITURA: contar os registros
        try (BufferedReader leitorContagem
                = Files.newBufferedReader(
                        caminho, StandardCharsets.UTF_8)) {

            // Descartar o cabeçalho
            leitorContagem.readLine();

            while ((linhaDados = leitorContagem.readLine())
                    != null) {

                if (!linhaDados.trim().isEmpty()) {
                    quantidadeRegistros++;
                }
            }
        }

        // Criar a matriz com 13 colunas
        ArrayList<Trabalho> listaTrabalhos = new ArrayList<>();

        // SEGUNDA LEITURA: preencher a matriz
        try (BufferedReader leitorDados
                = Files.newBufferedReader(
                        caminho, StandardCharsets.UTF_8)) {

            // Descartar o cabeçalho
            leitorDados.readLine();

            linha = 0;
            numeroLinha = 1;

            while ((linhaDados = leitorDados.readLine())
                    != null) {

                numeroLinha++;

                if (linhaDados.trim().isEmpty()) {
                    continue;
                }

                // Separar os campos do registro
                dados = linhaDados.split(";", -1);

                // Validar a quantidade de campos
                if (dados.length != QUANTIDADE_COLUNAS) {
                    throw new IOException(
                            "A linha " + numeroLinha
                            + " possui " + dados.length
                            + " campos. Eram esperados "
                            + QUANTIDADE_COLUNAS + "."
                    );
                }

                // Preenche a linha da matriz 
                int codigo = Integer.parseInt(dados[0].trim());
                int categoria = Integer.parseInt(dados[1].trim());
                int eixoTematico = Integer.parseInt(dados[2].trim());
                int localExposicao = Integer.parseInt(dados[3].trim());
                String titulo = dados[4].trim();
                String instituicao = dados[5].trim();
                String orientador = dados[6].trim();
                Orientador objetoOrientador = new Orientador(orientador);
                String estudante1 = dados[7].trim();
                boolean presenca1 = validaPresenca(dados[8].trim());
                System.out.println(dados[8].trim());
                System.out.println(presenca1);
                Estudante objetoEstudante1 = new Estudante(estudante1, presenca1);
                String estudante2 = dados[9].trim();
                boolean presenca2 = validaPresenca(dados[10].trim());
                Estudante objetoEstudante2 = new Estudante(estudante2, presenca2);
                String estudante3 = dados[11].trim();
                boolean presenca3 = validaPresenca(dados[12].trim());
                Estudante objetoEstudante3 = new Estudante(estudante3, presenca3);

                Trabalho trabalho = new Trabalho(codigo, categoria, eixoTematico, localExposicao, titulo, instituicao,
                        objetoOrientador, objetoEstudante1, objetoEstudante2, objetoEstudante3);

                listaTrabalhos.add(trabalho);

                linha++;
            }
        }
        for (Trabalho t : listaTrabalhos) {
            System.out.println(t.getCodigo());
        }
        // ================================
        // SAÍDA DE DADOS
        // ================================
        return listaTrabalhos;
    }

    public boolean validaPresenca(String presenca) {

        if (presenca.equals("0")) {
            return false;
        }
        
        return true;
    }

}
