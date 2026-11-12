/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author paloma
 */
public class Estudante extends Pessoa {
    private int presenca;
    
    public Estudante (String nome, int presenca){
        super.nome = nome;
        this.presenca = presenca;
    }

    public int getPresenca() {
        return presenca;
    }

    public void setPresenca(int presenca) {
        this.presenca = presenca;
    }

    @Override
    public String toString() {
        return "Estudante{" + "presenca=" + presenca + '}';
    }
    
}
