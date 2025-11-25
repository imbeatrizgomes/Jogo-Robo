package entities;

import entities.Robo;

public abstract class Obstaculo {
    
	protected int id;
    protected int xHorizontal, yVertical;

    public Obstaculo(int id, int posicaoHorizontal, int posicaoVertical) {
        this.id = id;
        this.xHorizontal = posicaoHorizontal;
        this.yVertical = posicaoVertical;
    }

    public abstract String bater(Robo r);

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getXHorizontal() {
		return xHorizontal;
	}

	public void setXHorizontal(int xHorizontal) {
		this.xHorizontal = xHorizontal;
	}

	public int getYVertical() {
		return yVertical;
	}

	public void setXVertical(int yVertical) {
		this.yVertical = yVertical;
	}

}
