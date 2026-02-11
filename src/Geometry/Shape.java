package Geometry;

import java.awt.Color;
import java.awt.Graphics;
import java.io.Serializable;

public abstract class Shape implements Moveable, Comparable, Serializable  {
	
	private static final long serialVersionUID = 1L;
	protected boolean selected;
	protected Color color;
	protected Color innerColor;

	public Shape() {
		 this.color = Color.BLACK;
		    this.innerColor = Color.WHITE;
	}
	public Shape(boolean selected) {
		this.selected = selected;
	}

	public abstract void draw(Graphics g);

	public abstract boolean contains(int x, int y);
	public abstract String toString();

	public boolean isSelected() {
		return selected;
	}

	public void setSelected(boolean selected) {
		this.selected = selected;
	}
	public Color getColor() {
		return color;
	}
	public void setColor(Color color) {
		this.color = color;
	}
	public Color getInnerColor() {
		return innerColor;
	}
	public void setInnerColor(Color innerColor) {
		this.innerColor = innerColor;
	}
	public void fill(Graphics g) {
		// TODO Auto-generated method stub
		
	}
	
}