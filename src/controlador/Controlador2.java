/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.util.List;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JDesktopPane;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.Timer;
import view.Quizzes;
import view.telaIntroducao;
import view.telaCreditos;
import view.telaFalhou;
import modelo.Pergunta;
import view.telaVitoria;

/**
 *
 * @author Discentes
 */
public class Controlador2 {
    
    
    private JDesktopPane jDesktopPane1;
    private JButton jButtonCome, jButtonIntro, jButtonCredi;

    private Component[] componentesMenu;
    private JPanel painelAtual;

    // Construtor
    public Controlador2(JDesktopPane desktop, JButton come, JButton intro, JButton credi) {

        this.jDesktopPane1 = desktop;
        this.jButtonCome = come;
        this.jButtonIntro = intro;
        this.jButtonCredi = credi;

        componentesMenu = desktop.getComponents();
        
    }

    // Abrir tela Começar


    // Abrir tela Introdução
    public void AbrirTelaIntro() {

        for (Component componente : componentesMenu) {
            componente.setVisible(false);
        }

        if (painelAtual != null) {
            jDesktopPane1.remove(painelAtual);
        }

        Dimension resolucao = jDesktopPane1.getSize();
        telaIntroducao tela2 = new telaIntroducao(this);

        tela2.setSize(resolucao);
        tela2.setLocation(0, 0);

        jDesktopPane1.add(tela2);
        tela2.setVisible(true);

        painelAtual = tela2;

        jDesktopPane1.revalidate();
        jDesktopPane1.repaint();
    }

    // Abrir tela Créditos
        public void AbrirTelaCredi() {

            for (Component componente : componentesMenu) {
                componente.setVisible(false);
            }

            if (painelAtual != null) {
                jDesktopPane1.remove(painelAtual);
            }

            Dimension resolucao = jDesktopPane1.getSize();
            telaCreditos tela3 = new telaCreditos(this);

            tela3.setSize(resolucao);
            tela3.setLocation(0, 0);

            jDesktopPane1.add(tela3);
            tela3.setVisible(true);

            painelAtual = tela3;

            jDesktopPane1.revalidate();
            jDesktopPane1.repaint();
        }
    

    // Abrir tela Falhou
    public void AbrirTelaFalhou() {

        if (painelAtual != null) {
            jDesktopPane1.remove(painelAtual);
        }

        Dimension resolucao = jDesktopPane1.getSize();
        telaFalhou tela4 = new telaFalhou(this);

        tela4.setSize(resolucao);
        tela4.setLocation(0, 0);

        jDesktopPane1.add(tela4);
        tela4.setVisible(true);

        painelAtual = tela4;

        jDesktopPane1.revalidate();
        jDesktopPane1.repaint();
    }

    // Retornar ao menu principal

    public void AbrirTelaCome() {

        for (Component componente : componentesMenu) {
            componente.setVisible(false);
        }

        if (painelAtual != null) {
            jDesktopPane1.remove(painelAtual);
        }
        
        
        carregarPergunta();
        indiceR = 0;
        
        Dimension resolucao = jDesktopPane1.getSize();
            Quizzes tela = new Quizzes(this);

        tela.setSize(resolucao);
            tela.setLocation(0, 0);

            jDesktopPane1.add(tela);
            tela.setVisible(true);

            painelAtual = tela;

            if (!listaPergunta.isEmpty()) {
                tela.ExibirPergun(listaPergunta.get(indiceR), indiceR + 1);
            }
            
            
            jDesktopPane1.revalidate();
            jDesktopPane1.repaint();
                
            
    }
    
    private List<Pergunta> listaPergunta;
    private int indiceR = 0;
    
   public void carregarPergunta(){
       listaPergunta = new ArrayList<>();
       
       listaPergunta.add(new Pergunta(
          "Em que região histórica nasceu Siddhartha Gautama?", new String[]{"Nepal / Índia", "Japão", "China", "Tailândia"}, 0, ""
       ));
       
        listaPergunta.add(new Pergunta( "Qual das opções representa uma das Quatro Nobres Verdades?", 
            new String[]{"Dalai Lama", "Siddhartha Gautama", "Xi Jinping", "Obama"}, 1, ""));
        
        listaPergunta.add(new Pergunta(
            "Qual das opções representa uma das Quatro Nobres Verdades?",
            new String[]{"Nirvana", "Wi-Fi", "Paz", "Samsara"}, 0, ""
        ));
        
        listaPergunta.add(new Pergunta(
            "Qual das opções representa uma das Quatro Nobres Verdades?",
            new String[]{"Um pé de feijão mágico", "Um carvalho milena", "Uma árvore de abacate mofado", "Uma árvore Bodhi"}, 3, ""
        ));
        
        listaPergunta.add(new Pergunta(
            "Qual das opções representa uma das Quatro Nobres Verdades?",
            new String[]{"O Manual do Lego Perdido", "Os Dez Mandamentos de Ferro", "As Quatro Nobres Verdades", "A Teoria da Relatividade"}, 2, ""
        ));
        
        listaPergunta.add(new Pergunta(
            "Qual das opções representa uma das Quatro Nobres Verdades?",
            new String[]{"Japão", "Índia", "Russia", "China"}, 1, ""
        ));
        
        listaPergunta.add(new Pergunta(
            "Qual das opções representa uma das Quatro Nobres Verdades?",
            new String[]{"Darma", "Sorte no Amor", "Bluetooth", "Karma"}, 3, ""
        ));
        
        listaPergunta.add(new Pergunta(
            "Qual das opções representa uma das Quatro Nobres Verdades?",
            new String[]{"Caminho do Meio", "Atalho Secreto do Mario Bros", "Linha de Chegada", "Via Crucis"}, 0, ""
        ));
        
        listaPergunta.add(new Pergunta(
            "Qual das opções representa uma das Quatro Nobres Verdades?",
            new String[]{"Galinha", "O Dragão de Komodo", "A Flor de Lótus", "A Fênix flamejante"}, 2, ""
        ));
        
        listaPergunta.add(new Pergunta(
            "Qual das opções representa uma das Quatro Nobres Verdades?",
            new String[]{"Dormir assistindo novela", "A Meditação", "Corrida de obstáculos", "Xadrez 4D"}, 1, ""
        ));
   
   }
    
   public void respostaCorreta() {
        if(indiceR == listaPergunta.size() -1){
            vitoria();
        }else{
            indiceR++;
            if(painelAtual instanceof Quizzes){}
                ((Quizzes) painelAtual).ExibirPergun(listaPergunta.get(indiceR), indiceR + 1);
        } 
    }
   
  public void respostaErrada() {
    if (painelAtual != null) {
        jDesktopPane1.remove(painelAtual);
    }

    // 2. Cria a tela de falha
    telaFalhou telaGameOver = new telaFalhou(this);

    // 3. Redimensiona e posiciona
    Dimension resolucao = jDesktopPane1.getSize();
    telaGameOver.setSize(resolucao);
    telaGameOver.setLocation(0, 0);

    // 4. Adiciona ao jDesktopPanel
    jDesktopPane1.add(telaGameOver);
    jDesktopPane1.moveToFront(telaGameOver); // ⚠️ Garante que a tela fique visível por cima
    telaGameOver.setVisible(true);

    // 5. Atualiza o painel ativo
    painelAtual = telaGameOver;

    // 6. Força a atualização da interface
    jDesktopPane1.revalidate();
    jDesktopPane1.repaint();
}
   
   
   
    public void vitoria(){
            if (painelAtual != null) {
            jDesktopPane1.remove(painelAtual);
            }
            
            
            
            Dimension resolucao = jDesktopPane1.getSize();
            telaVitoria tela4 = new telaVitoria(this);
            
            tela4.setSize(resolucao);
            tela4.setLocation(0, 0);
            
            jDesktopPane1.add(tela4);
            tela4.setVisible(true);
            
            
            painelAtual = tela4;
            
            jDesktopPane1.revalidate();
            jDesktopPane1.repaint();
            
        }
    
    
       public void voltar(JPanel painel) {

        if (painel == painelAtual &&
            painel.getParent() == jDesktopPane1) {

            jDesktopPane1.remove(painel);
            painelAtual = null;

            for (Component componente : componentesMenu) {
                componente.setVisible(true);
            }

            jDesktopPane1.revalidate();
            jDesktopPane1.repaint();
        }
    }
   
}

