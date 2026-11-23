/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.ArrayList;
import model.Estudante;

/**
 *
 * @author paloma
 */
public class MapaTrabalhos {

    public static ArrayList<Estudante> converterParaLista(String[][] matriz) {

        int linhas = matriz.length;

        // itera sobre a matriz e cria os objetos trabalho 
        for (int i = 0; i < linhas; i++) {
            System.out.println(matriz[linhas][6]);
            System.out.println(matriz[linhas][7]);
            System.out.println(matriz[linhas][8]);
            System.out.println(matriz[linhas][9]);
            System.out.println(matriz[linhas][10]);
            System.out.println(matriz[linhas][11]);
            System.out.println(matriz[linhas][12]);
            System.out.println(matriz[linhas][0]);
            System.out.println(matriz[linhas][1]);
            System.out.println(matriz[linhas][2]);
            System.out.println(matriz[linhas][3]);
            System.out.println(matriz[linhas][4]);
            System.out.println(matriz[linhas][5]);
        }

        return null;
    }

}
