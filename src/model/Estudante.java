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
    private boolean presenca;
    
    public Estudante (String nome, boolean presenca){
        super.nome = nome;
        this.presenca = presenca;
    }

    public boolean getPresenca() {
        return presenca;
    }

    public void setPresenca(boolean presenca) {
        this.presenca = presenca;
    }

    @Override
    public String toString() {
        return "Estudante{" + "presenca=" + presenca + '}';
    }
    
}
