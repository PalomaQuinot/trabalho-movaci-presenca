/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.text.Collator;
import java.util.ArrayList;
import java.util.Locale;
import model.Estudante;
import model.Trabalho;

public class ListaEstudantes {

    
    private void adicionar(ArrayList<Estudante> alunos, Estudante estudante) {
        if (estudante != null && estudante.getNome() != null && !estudante.getNome().isBlank()) {
            alunos.add(estudante);
        }
    }
    
    public ArrayList<Estudante> ordenadosPorNome(ArrayList<Trabalho> listaTrabalhos) {
        ArrayList<Estudante> alunos = new ArrayList<>();

        for (Trabalho trabalho : listaTrabalhos) {
            adicionar(alunos, trabalho.getEstudante1());
            adicionar(alunos, trabalho.getEstudante2());
            adicionar(alunos, trabalho.getEstudante3());
        }

        Collator collator = Collator.getInstance(Locale.of("pt", "BR"));
        alunos.sort((a, b) -> collator.compare(a.getNome(), b.getNome()));

        return alunos;
    }

    
}
