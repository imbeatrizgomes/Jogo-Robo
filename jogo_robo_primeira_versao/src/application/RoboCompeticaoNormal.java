package application;

import java.util.Random;
import java.util.Scanner;

import entities.MovimentoInvalidoException;
import entities.MundoRobo;
import entities.Robo;

public class RoboCompeticaoNormal {
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        MundoRobo mundo = new MundoRobo();

        System.out.print("Digite a cor do robô 1: ");
        String cor1 = sc.nextLine();
        Robo robo1 = new Robo(cor1);

        System.out.print("Digite a cor do robô 2: ");
        String cor2 = sc.nextLine();
        Robo robo2 = new Robo(cor2);

        int comHorizontal, comVertical;
        do {
            System.out.print("Digite a posição horizontal X da comida [0–3]: ");
            comHorizontal = sc.nextInt();
            System.out.print("Digite a posição vertical Y da comida [0–3]: ");
            comVertical = sc.nextInt();
        } while (!mundo.posicaoValida(comHorizontal, comVertical));

        mundo.setComidaHorizontal(comHorizontal);
        mundo.setComidaVertical(comVertical);

        while (true) {
            System.out.println(mundo.gerarVisualizacao(robo1, robo2));
            
            aguarda(700);

            // robô 1 se move
            moverAleatorio(robo1, rand);
            if (robo1.encontrouComida(mundo.getComidaHorizontal(), mundo.getComidaVertical())) {
                System.out.println(mundo.gerarVisualizacao(robo1, robo2));
                System.out.println(robo1.getCor() + " encontrou o alimento!");
                break;
            }

            // robô 2 se move
            moverAleatorio(robo2, rand);
            if (robo2.encontrouComida(mundo.getComidaHorizontal(), mundo.getComidaVertical())) {
                System.out.println(mundo.gerarVisualizacao(robo1, robo2));
                System.out.println(robo2.getCor() + " encontrou o alimento!");
                break;
            }
        }

        System.out.println("\n=== RESULTADOS ===");
        System.out.println(robo1.getCor() + " = válidos: " + robo1.getMovimentosValidos() +
                           " | inválidos: " + robo1.getMovimentosInvalidos());
        System.out.println(robo2.getCor() + " = válidos: " + robo2.getMovimentosValidos() +
                           " | inválidos: " + robo2.getMovimentosInvalidos());

        sc.close();
    }

    private static void moverAleatorio(Robo robo, Random rand) {
        String[] movs = {"up", "down", "right", "left"};
        String direcao = movs[rand.nextInt(4)];
        try {
            String mensagem = robo.mover(direcao);
            System.out.println(mensagem);
        } catch (MovimentoInvalidoException exception) {
            System.out.println(exception.getMessage());
        }
    }
    
    private static void aguarda(int tempo) {
        long inicio = System.currentTimeMillis();
        while (System.currentTimeMillis() - inicio < tempo) {
        }
    }
}