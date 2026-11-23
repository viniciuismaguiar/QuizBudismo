/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author vinic
 */
public class Pergunta {
    
    private String enunciado;
    private String[] alternativas;
    private int respostaCorreta;


    public Pergunta(String enunciado, String[] alternativas, int respostaCorreta, String categoria) {
        this.enunciado = enunciado;
        this.alternativas = alternativas;
        this.respostaCorreta = respostaCorreta;

    }
    
    
    
    public String getEnunciado(){ return enunciado;};
    public String[] getAlternativas(){ return alternativas;};
    public int getRespostaCorreta(){ return respostaCorreta;};
   
}
