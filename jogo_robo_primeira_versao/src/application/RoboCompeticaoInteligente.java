package application;

import java.util.Random;
import java.util.Scanner;

import entities.MovimentoInvalidoException;
import entities.MundoRobo;
import entities.Robo;
import entities.RoboInteligente;

public class RoboCompeticaoInteligente {
    public static void main(String[] args) {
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
            System.out.print("Digite a posição horizontal (X) da comida [0–3]: ");
            comHorizontal = sc.nextInt();
            System.out.print("Digite a posição vertical (Y) da comida [0–3]: ");
            comVertical = sc.nextInt();
        } while (!mundo.posicaoValida(comHorizontal, comVertical));

        mundo.setComidaHorizontal(comHorizontal);
        mundo.setComidaVertical(comVertical);

        boolean normalComeu = false;
        boolean inteligenteComeu = false;

        while (!normalComeu || !inteligenteComeu) {
            System.out.println(mundo.gerarVisualizacao(normal, inteligente));
            
            aguarda(700);

            if (!normalComeu) {
                moverAleatorio(normal, rand);
                if (normal.encontrouComida(mundo.getComidaHorizontal(), mundo.getComidaVertical())) {
                    normalComeu = true;
                    System.out.println(normal.getCor() + " encontrou o alimento!");
                }
            }

            if (!inteligenteComeu) {
                moverAleatorio(inteligente, rand);
                if (inteligente.encontrouComida(mundo.getComidaHorizontal(), mundo.getComidaVertical())) {
                    inteligenteComeu = true;
                    System.out.println(inteligente.getCor() + " encontrou o alimento!");
                }
            }
        }

        System.out.println(mundo.gerarVisualizacao(normal, inteligente));
        System.out.println("\nAmbos os robôs encontraram o alimento!");
        System.out.println(normal.getCor() + ": " + normal.getMovimentosValidos() + " válidos | " +
                           normal.getMovimentosInvalidos() + " inválidos");
        System.out.println(inteligente.getCor() + ": " + inteligente.getMovimentosValidos() + " válidos | " +
                           inteligente.getMovimentosInvalidos() + " inválidos");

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
