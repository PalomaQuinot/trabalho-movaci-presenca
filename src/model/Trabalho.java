/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;

/**
 *
 * @author paloma
 */
public class Trabalho {

    int codigo, categoria, eixoTematico, localExposicao;
    String titulo, instituicao;
    Estudante estudante1, estudante2, estudante3;
    Orientador orientador;

    public Trabalho(int codigo, int categoria, int eixoTematico,
            int localExposicao, String titulo, String instituicao,
            Orientador orientador, Estudante estudante1, Estudante estudante2, Estudante estudante3
    ) {
        this.codigo = codigo;
        this.categoria = categoria;
        this.eixoTematico = eixoTematico;
        this.localExposicao = localExposicao;
        this.titulo = titulo;
        this.instituicao = instituicao;
        this.orientador = orientador;
        this.estudante1 = estudante1;
        this.estudante2 = estudante2;
        this.estudante3 = estudante3;
    }

    public int getCodigo() {
        return codigo;
    }

    public int getCategoria() {
        return categoria;
    }

    public int getEixoTematico() {
        return eixoTematico;
    }

    public int getLocalExposicao() {
        return localExposicao;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getInstituicao() {
        return instituicao;
    }

    public Estudante getEstudante1() {
        return this.estudante1;
    }

    public Estudante getEstudante2() {
        return this.estudante2;
    }

    public Estudante getEstudante3() {
        return this.estudante3;
    }

    public int getPresentes() {
        int presentes = 0;
        if (estudante1.getPresenca()) {
            presentes++;
        }
        if (estudante2.getPresenca()) {
            presentes++;
        }
        if (estudante3.getPresenca()) {
            presentes++;
        }
        
        return presentes;
    }

    public String getOrientador() {
        return orientador.getNome();
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public void setCategoria(int categoria) {
        this.categoria = categoria;
    }

    public void setEixoTematico(int eixoTematico) {
        this.eixoTematico = eixoTematico;
    }

    public void setLocalExposicao(int localExposicao) {
        this.localExposicao = localExposicao;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setInstituicao(String instituicao) {
        this.instituicao = instituicao;
    }

    public void setEstudante1(Estudante estudante1) {
        this.estudante1 = estudante1;
    }

    public void setEstudante2(Estudante estudante2) {
        this.estudante2 = estudante2;
    }

    public void setEstudante3(Estudante estudante3) {
        this.estudante3 = estudante3;
    }

    public void setOrientador(Orientador orientador) {
        this.orientador = orientador;
    }

    @Override
    public String toString() {
        return "Trabalho{" + "codigo=" + codigo + ", categoria=" + categoria + ", eixoTematico=" + eixoTematico + ", localExposicao=" + localExposicao + ", titulo=" + titulo + ", instituicao=" + instituicao + ", estudante1=" + estudante1 + ", estudante2=" + estudante2 + ", estudante3=" + estudante3 + ", orientador=" + orientador + '}';
    }

}
