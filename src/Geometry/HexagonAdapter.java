package Geometry;

import java.awt.Color;
import java.awt.Graphics;
import hexagon.Hexagon;

public class HexagonAdapter extends Shape {

	private Hexagon hexagon = new Hexagon(0, 0, 0);

	public HexagonAdapter() {
	}

	public HexagonAdapter(Point center, int radius, Color edgeColor, Color areaColor) {
		this.hexagon = new Hexagon(center.getX(), center.getY(), radius);

		setColor(edgeColor);
		setInnerColor(areaColor);
	}

	@Override
	public void draw(Graphics g) {

		hexagon.setSelected(this.isSelected());
		hexagon.paint(g);
	}

	@Override
	public boolean contains(int x, int y) {
		return hexagon.doesContain(x, y);
	}

	@Override
	public void setSelected(boolean selected) {
		super.setSelected(selected);
		hexagon.setSelected(selected);
	}

	@Override
	public void moveTo(int x, int y) {
		hexagon.setX(x);
		hexagon.setY(y);
	}

	@Override
	public void moveBy(int x, int y) {
		hexagon.setX(hexagon.getX() + x);
		hexagon.setY(hexagon.getY() + y);
	}

	@Override
	public int compareTo(Object o) {
		if (o instanceof HexagonAdapter) {
			return this.hexagon.getR() - ((HexagonAdapter) o).hexagon.getR();
		}
		return 0;
	}

	public HexagonAdapter clone(HexagonAdapter clone) {
		this.hexagon.setX(clone.hexagon.getX());
		this.hexagon.setY(clone.hexagon.getY());
		this.hexagon.setR(clone.hexagon.getR());

		this.setColor(clone.getColor());
		this.setInnerColor(clone.getInnerColor());

		this.setSelected(clone.isSelected());
		return this;
	}

	public void setRadius(int radius) {
		hexagon.setR(radius);
	}

	public int getRadius() {
		return hexagon.getR();
	}

	public int getX() {
		return hexagon.getX();
	}

	public int getY() {
		return hexagon.getY();
	}

	public void setX(int x) {
		hexagon.setX(x);
	}

	public void setY(int y) {
		hexagon.setY(y);
	}

	@Override
	public void setColor(Color color) {
		this.color = color;
		hexagon.setBorderColor(color);
	}

	@Override
	public void setInnerColor(Color innerColor) {
		this.innerColor = innerColor;
		hexagon.setAreaColor(innerColor);
	}

	@Override
	public Color getColor() {
		return hexagon.getBorderColor();
	}

	@Override
	public Color getInnerColor() {
		return hexagon.getAreaColor();
	}

	@Override
	public String toString() {
		return "Hexagon: center=(" + hexagon.getX() + "," + hexagon.getY() + "), radius=" + hexagon.getR() + ", outer="
				+ getColor() + ", inner=" + getInnerColor();
	}
}
