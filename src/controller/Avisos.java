package controller;

import javax.swing.JOptionPane;

public class Avisos {

    public static void selecionarLinha() {
        JOptionPane.showMessageDialog(null, "Selecione um trabalho para marcar presenças", "Selecionar Trabalho", 1);
    }
    public static void presencaRegistrada() {
        JOptionPane.showMessageDialog(null, "Presença registrada com sucesso!", "Presença Registrada", 1);
    }
}
