package application;

import java.util.Scanner;

import entities.MovimentoInvalidoException;
import entities.MundoRobo;
import entities.Robo;

public class RoboManual {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MundoRobo mundo = new MundoRobo();

        System.out.print("Digite a cor do robô: ");
        String cor = sc.nextLine();

        Robo robo = new Robo(cor);

        int comHorizontal, comVertical;
        do {
            System.out.print("Digite a posição horizontal X da comida [0–3]: ");
            comHorizontal = sc.nextInt();
            System.out.print("Digite a posição vertical Y da comida [0–3]: ");
            comVertical = sc.nextInt();
        } while (!mundo.posicaoValida(comHorizontal, comVertical));

        mundo.setComidaHorizontal(comHorizontal);
        mundo.setComidaVertical(comVertical);

        while (!robo.encontrouComida(comHorizontal, comVertical)) {
        	System.out.println(mundo.gerarVisualizacao(robo));
        	System.out.println("1 - Up");
        	System.out.println("2 - Down");
        	System.out.println("3 - Right");
        	System.out.println("4 - Left");
        	System.out.println("Mover: ");
            int mov = sc.nextInt();

            try {
                String mensagem = robo.mover(mov);
                System.out.println(mensagem);
            } catch (MovimentoInvalidoException exception) {
                System.out.println(exception.getMessage());
            }
        }

        System.out.println(mundo.gerarVisualizacao(robo));
        System.out.println("O robô encontrou o alimento!");
        System.out.println("\n=== RESULTADOS ===");
        System.out.println(robo.getCor() + " = válidos: " + robo.getMovimentosValidos() +
                           " | inválidos: " + robo.getMovimentosInvalidos());

        sc.close();
    }
}
