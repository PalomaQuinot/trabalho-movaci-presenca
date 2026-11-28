/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.ArrayList;
import model.Trabalho;

/**
 *
 * @author nicol
 */
public class Estatisticas {

    public int totalPresentes(ArrayList<Trabalho> listaTrabalhos) {
        int presentes = 0;

        for (Trabalho trabalho : listaTrabalhos) {
            presentes += trabalho.getPresentes();
        }

        return presentes;
    }

    public int totalAlunos(ArrayList<Trabalho> listaTrabalhos) {
        return listaTrabalhos.size() * 3;
    }

    public int totalAusentes(ArrayList<Trabalho> listaTrabalhos) {
        return totalAlunos(listaTrabalhos) - totalPresentes(listaTrabalhos);
    }

    public double percentualPresentes(ArrayList<Trabalho> listaTrabalhos) {
        int totalPresentes = totalPresentes(listaTrabalhos);
        System.out.println("presentes: "+totalPresentes);
        int totalAlunos = totalAlunos(listaTrabalhos);
        System.out.println("alunos: "+totalAlunos);

        return (double) (totalPresentes *100) / totalAlunos ;
    }

}
