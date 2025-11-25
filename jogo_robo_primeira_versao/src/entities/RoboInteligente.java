package entities;

import java.util.Random;

public class RoboInteligente extends Robo {
   
	private String ultimoMovInvalido = "";

    public RoboInteligente(String cor) {
        super(cor);
    }

    @Override
    public String mover(String direcao) throws MovimentoInvalidoException {
        Random rand = new Random();
        String[] movimentos = {"up", "down", "right", "left"};
        StringBuilder mensagens = new StringBuilder();

        while (true) {
            // evita repetir o mesmo movimento inválido
            if (direcao.equals(ultimoMovInvalido)) {
                direcao = movimentos[rand.nextInt(4)];
            }

            int novoX = xHorizontal;
            int novoY = yVertical;

            if (direcao.equals("up")) {
                novoY += 1;
            } else if (direcao.equals("down")) {
                novoY -= 1;
            } else if (direcao.equals("right")) {
                novoX += 1;
            } else if (direcao.equals("left")) {
                novoX -= 1;
            } else {
                movimentosInvalidos++;
                throw new MovimentoInvalidoException("Movimento inválido: " + direcao);
            }

            //verifica se saiu do tabuleiro
            if (novoX < 0 || novoY < 0 || novoX > 3 || novoY > 3) {
                movimentosInvalidos++;
                ultimoMovInvalido = direcao;
                mensagens.append(cor)
                         .append(" tentou mover para '").append(direcao)
                         .append("' mas saiu do tabuleiro!\n");
                direcao = movimentos[rand.nextInt(4)];
                continue;
            } else {

            // movimento válido
            xHorizontal = novoX;
            yVertical = novoY;
            movimentosValidos++;
            ultimoMovInvalido = "";

            mensagens.append(cor).append(" (inteligente) moveu para (").append(xHorizontal).append(", ").append(yVertical).append(")\n");

            break;
          }
            
        }

        return mensagens.toString();
    }

}

