package entities;

import entities.Bomba;
import entities.Obstaculo;
import entities.Robo;
import entities.Rocha;

public class MundoRobo {
    private int tamanho = 4;
    private int comidaHorizontal, comidaVertical; // posição da comida
    private Obstaculo[][] obstaculos = new Obstaculo[tamanho][tamanho]; // matriz de obstáculos

    // Verifica se a posição é válida (0 a 3)
    public boolean posicaoValida(int xHorizontal, int yVertical) {
        return xHorizontal >= 0 && xHorizontal < tamanho && yVertical >= 0 && yVertical < tamanho;
    }

    // Adiciona obstáculo ao mundo
    public void addObstaculo(Obstaculo obstaculo) {
    	int x = obstaculo.getXHorizontal();
        int y = obstaculo.getYVertical();

        if (posicaoValida(x, y)) {
            obstaculos[x][y] = obstaculo;
        }
    }

    // Remove obstáculo (ex: bomba que explodiu)
    public void removerObstaculo(Obstaculo obstaculo) {
        int x = obstaculo.getXHorizontal();
        int y = obstaculo.getYVertical();
        obstaculos[x][y] = null;
    }

    // Retorna obstáculo em determinada posição
    public Obstaculo getObstaculo(int xHorizontal, int yVertical) {
        if (!posicaoValida(xHorizontal, yVertical)) {
            return null;
        }
        return obstaculos[xHorizontal][yVertical];
    }

    public String gerarVisualizacao(Robo robo) {
        StringBuilder sb = new StringBuilder("\n");
        for (int j = tamanho - 1; j >= 0; j--) {
            for (int i = 0; i < tamanho; i++) {
                boolean temRobo = robo.isAtivo() &&
                                  robo.getXHorizontal() == i &&
                                  robo.getYVertical() == j;

                if (temRobo) {
                    sb.append("[").append(robo.getCor().charAt(0)).append("]");
                } else if (comidaHorizontal == i && comidaVertical == j) {
                    sb.append("[X]");
                } else if (obstaculos[i][j] instanceof Bomba) {
                    sb.append("[B]");
                } else if (obstaculos[i][j] instanceof Rocha) {
                    sb.append("[R]");
                } else {
                    sb.append("[·]");
                }
            }
            sb.append("\n");
        }
        sb.append("\n");
        return sb.toString();
    }
    
    public String gerarVisualizacao(Robo robo1, Robo robo2) {
        StringBuilder sb = new StringBuilder("\n");
        for (int j = tamanho - 1; j >= 0; j--) {
            for (int i = 0; i < tamanho; i++) {
                boolean robo1Aqui = robo1.isAtivo() &&
                                    robo1.getXHorizontal() == i &&
                                    robo1.getYVertical() == j;
                boolean robo2Aqui = robo2.isAtivo() &&
                                    robo2.getXHorizontal() == i &&
                                    robo2.getYVertical() == j;

                if (robo1Aqui && robo2Aqui) {
                    sb.append("[").append(robo1.getCor().charAt(0)).append(robo2.getCor().charAt(0)).append("]");
                } else if (robo1Aqui) {
                    sb.append("[").append(robo1.getCor().charAt(0)).append("]");
                } else if (robo2Aqui) {
                    sb.append("[").append(robo2.getCor().charAt(0)).append("]");
                } else if (comidaHorizontal == i && comidaVertical == j) {
                    sb.append("[🍎]");
                } else if (obstaculos[i][j] instanceof Bomba) {
                    sb.append("[💣]");
                } else if (obstaculos[i][j] instanceof Rocha) {
                    sb.append("[🪨]");
                } else {
                    sb.append("[·]");
                }
            }
            sb.append("\n");
        }
        sb.append("\n");
        return sb.toString();
    }

	public int getComidaHorizontal() {
		return comidaHorizontal;
	}

	public void setComidaHorizontal(int comidaHorizontal) {
		this.comidaHorizontal = comidaHorizontal;
	}

	public int getComidaVertical() {
		return comidaVertical;
	}

	public void setComidaVertical(int comidaVertical) {
		this.comidaVertical = comidaVertical;
	}

	public Obstaculo[][] getObstaculos() {
		return obstaculos;
	}

	public void setObstaculos(Obstaculo[][] obstaculos) {
		this.obstaculos = obstaculos;
	}

	public int getTamanho() {
		return tamanho;
	}
}


