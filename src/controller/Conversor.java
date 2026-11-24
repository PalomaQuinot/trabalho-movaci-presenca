/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * @author paloma
 */
public class Conversor {
    
    public static String obterCategoria(int codigo) {

        switch (codigo) {
            case 1:
                return "Fundamental 1";
            case 2:
                return "Fundamental 2";
            default:
                return "Código inválido";
        }
    }

    public static String obterEixoTematico(int codigo) {

        switch (codigo) {
            case 1:
                return "Ciências da Natureza e suas tecnologias";
            case 2:
                return "Ciências Humanas e suas tecnologias";
            case 3:
                return "Linguagens, Códigos e suas tecnologias";
            case 4:
                return "Matemática e suas tecnologias";
            default:
                return "Código inválido";
        }
    }

    public static String obterLocalExposicao(int codigo) {

        switch (codigo) {
            case 1:
                return "Bloco Oficinas 1";
            case 2:
                return "Bloco Oficinas 2";
            case 3:
                return "Tenda 1";
            case 4:
                return "Tenda 2";
            case 5:
                return "Bloco Convivência";
            default:
                return "Código inválido";
        }
    }

    
}
