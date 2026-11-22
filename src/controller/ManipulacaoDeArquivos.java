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
    public String[][] importarCSV(Path caminho)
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
        try (BufferedReader leitorContagem =
                Files.newBufferedReader(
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
        matriz = new String[quantidadeRegistros]
                           [QUANTIDADE_COLUNAS];

        // SEGUNDA LEITURA: preencher a matriz
        try (BufferedReader leitorDados =
                Files.newBufferedReader(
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
                for (coluna = 0;
                        coluna < QUANTIDADE_COLUNAS;
                        coluna++) {
                    
                    matriz[linha][coluna] = dados[coluna].trim();
                }

                linha++;
            }
        }

        // ================================
        // SAÍDA DE DADOS
        // ================================

        return matriz;
    }
    }
    

