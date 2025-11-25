package entities;

import entities.MovimentoInvalidoException;

public class Robo {
    protected int xHorizontal;
    protected int yVertical;
    protected String cor;
    protected boolean ativo = true;
    protected int movimentosValidos = 0;
    protected int movimentosInvalidos = 0;

    public Robo(String cor) {
        this.cor = cor;
        this.xHorizontal = 0;
        this.yVertical = 0;
    }

    public String mover(String direcao) throws MovimentoInvalidoException {
	
        int novoX = xHorizontal;
        int novoY = yVertical;

        direcao = direcao.toLowerCase();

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

        if (novoX < 0 || novoY < 0 || novoX > 3 || novoY > 3) {
            movimentosInvalidos++;
            throw new MovimentoInvalidoException(direcao + " (fora do tabuleiro)");
        } else {

        xHorizontal = novoX;
        yVertical = novoY;
        movimentosValidos++;

        return cor + " moveu para (" + xHorizontal + "," + yVertical + ")";
        
        }
    }

    public String mover(int codigo) throws MovimentoInvalidoException {
       
    	if (codigo == 1) {
            return mover("up");
        } else if (codigo == 2) {
            return mover("down");
        } else if (codigo == 3) {
            return mover("right");
        } else if (codigo == 4) {
            return mover("left");
        } else {
            movimentosInvalidos++;
            throw new MovimentoInvalidoException("Código inválido: " + codigo);
        }
    }

    public boolean encontrouComida(int comidaHorizontal, int comidaVertical) {
        return this.xHorizontal == comidaHorizontal && this.yVertical == comidaVertical;
    }

    // getters e setters
    public int getXHorizontal() {
        return xHorizontal;
    }

    public void setXHorizontal(int x) {
        this.xHorizontal = x;
    }

    public int getYVertical() {
        return yVertical;
    }

    public void setYVertical(int y) {
        this.yVertical = y;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public int getMovimentosValidos() {
        return movimentosValidos;
    }

    public int getMovimentosInvalidos() {
        return movimentosInvalidos;
    }
}

