package controller;

import javax.swing.JOptionPane;

public class Avisos {

    public static void selecionarLinha() {
        JOptionPane.showMessageDialog(null, "Selecione um trabalho para marcar presenças", "Selecionar Trabalho", 1);
    }

    public static void presencaRegistrada() {
        JOptionPane.showMessageDialog(null, "Presença registrada com sucesso!", "Presença Registrada", 1);
    }

    public static void presencasSalvas() {
        JOptionPane.showMessageDialog(null, "Presenças salvas com sucesso!", "Presenças Salvas", 1);
    }

    public static void tabelaVaziaParaSalvar() {
        JOptionPane.showMessageDialog(null, "Importe um arquivo para salvar presenças", "Importar Arquivo", 1);
    }

    public static void tabelaVaziaParaVisualizar() {
        JOptionPane.showMessageDialog(null, "Importe um arquivo para visualizar presenças", "Importar Arquivo", 1);
    }
    
    public static void tabelaVaziaParaFiltrar() {
        JOptionPane.showMessageDialog(null, "Importe um arquivo para filtrar trabalhos", "Importar Arquivo", 1);
    }
    public static void tabelaVaziaParaMarcar() {
        JOptionPane.showMessageDialog(null, "Importe um arquivo para marcar presenças", "Importar Arquivo", 1);
    }
}
