package application;

import java.util.Random;
import java.util.Scanner;

import entities.Bomba;
import entities.MovimentoInvalidoException;
import entities.MundoRobo;
import entities.Obstaculo;
import entities.Robo;
import entities.RoboInteligente;
import entities.Rocha;

public class RoboObstaculos {
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        MundoRobo mundo = new MundoRobo();

        System.out.print("Digite a cor do robô normal: ");
        String corNormal = sc.nextLine();
        Robo normal = new Robo(corNormal);

        System.out.print("Digite a cor do robô inteligente: ");
        String corInteligente = sc.nextLine();
        RoboInteligente inteligente = new RoboInteligente(corInteligente);

        int comHorizontal, comVertical;
        do {
            System.out.print("Digite a posição horizontal X da comida [0–3]: ");
            comHorizontal = sc.nextInt();
            System.out.print("Digite a posição vertical Y da comida [0–3]: ");
            comVertical = sc.nextInt();
        } while (!mundo.posicaoValida(comHorizontal, comVertical));
        
        mundo.setComidaHorizontal(comHorizontal);
        mundo.setComidaVertical(comVertical);

        //Bombas
        System.out.print("Quantas bombas deseja adicionar? ");
        int qtdBombas = sc.nextInt();
        for (int i = 0; i < qtdBombas; i++) {
            int bombaX, bombaY;
            do {
                System.out.println("\nBomba " + (i + 1) + ":");
                System.out.print("Digite a posição X [0–3]: ");
                bombaX = sc.nextInt();
                System.out.print("Digite a posição Y [0–3]: ");
                bombaY = sc.nextInt();
            } while (!mundo.posicaoValida(bombaX, bombaY) || (bombaX == comHorizontal && bombaY == comVertical));
            mundo.addObstaculo(new Bomba(i, bombaX, bombaY));
        }

        //Rochas
        System.out.print("Quantas rochas deseja adicionar? ");
        int qtdRochas = sc.nextInt();
        for (int i = 0; i < qtdRochas; i++) {
            int rochaX, rochaY;
            do {
                System.out.println("\nRocha " + (i + 1) + ":");
                System.out.print("Digite a posição X [0–3]: ");
                rochaX = sc.nextInt();
                System.out.print("Digite a posição Y [0–3]: ");
                rochaY = sc.nextInt();
            } while (!mundo.posicaoValida(rochaX, rochaY) || (rochaX == comHorizontal && rochaY == comVertical));
            mundo.addObstaculo(new Rocha(i, rochaX, rochaY));
        }

        while (true) {
            System.out.println(mundo.gerarVisualizacao(normal, inteligente));
            
            aguarda(700);

            if (normal.isAtivo()) {
            	moverRobo(mundo, normal, rand);
            }
            if (inteligente.isAtivo()) {
            	moverRobo(mundo, inteligente, rand);
            }

            if (normal.encontrouComida(mundo.getComidaHorizontal(), mundo.getComidaVertical())) {
                System.out.println(normal.getCor() + " encontrou o alimento!");
                break;
            } else if (inteligente.encontrouComida(mundo.getComidaHorizontal(), mundo.getComidaVertical())) {
                System.out.println(inteligente.getCor() + " encontrou o alimento!");
                break;
            } else if (!normal.isAtivo() && !inteligente.isAtivo()) {
                System.out.println("Ambos explodiram!");
                break;
            }
        }

        System.out.println(mundo.gerarVisualizacao(normal, inteligente));
        System.out.println("\n=== RESULTADOS ===");
        System.out.println(normal.getCor() + " = válidos: " + normal.getMovimentosValidos() +
                           " | inválidos: " + normal.getMovimentosInvalidos());
        System.out.println(inteligente.getCor() + " = válidos: " + inteligente.getMovimentosValidos() +
                           " | inválidos: " + inteligente.getMovimentosInvalidos());

        sc.close();
    }

    private static void moverRobo(MundoRobo mundo, Robo robo, Random rand) {
        String[] direcoes = {"up", "down", "right", "left"};
        String direcao = direcoes[rand.nextInt(4)];

        int antesX = robo.getXHorizontal();
        int antesY = robo.getYVertical();

        try {
            String mensagem = robo.mover(direcao);
            System.out.println(mensagem);
        } catch (MovimentoInvalidoException exception) {
            System.out.println(exception.getMessage());
            return;
        }

        if (mundo.posicaoValida(robo.getXHorizontal(), robo.getYVertical())) {
            Obstaculo obs = mundo.getObstaculo(robo.getXHorizontal(), robo.getYVertical());
            if (obs != null) {
                String mensagemObstaculo = obs.bater(robo);
                
                System.out.println(mensagemObstaculo);

                if (obs instanceof Rocha) {
                    robo.setXHorizontal(antesX);
                    robo.setYVertical(antesY);
                }
                if (obs instanceof Bomba) {
                    mundo.removerObstaculo(obs);
                }
            }
        }
    }
    
    private static void aguarda(int tempo) {
        long inicio = System.currentTimeMillis();
        while (System.currentTimeMillis() - inicio < tempo) {
        }
    }
}