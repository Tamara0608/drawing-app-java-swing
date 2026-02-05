package Geometry;

import java.awt.Color;
import java.awt.Graphics;

public class Rectangle extends Shape {
	private Point point;
	private int width;
	private int height;
	
	public Rectangle() {
	}

	public Rectangle(Point point, int width, int height) {
		this.point = point;
		this.width = width;
		this.height = height;
	}

	public Rectangle(Point point, int width, int height, boolean selected) {
		this.point = point;
		this.width = width;
		this.height = height;
		this.selected = selected;
	}
	public Rectangle(Point upperLeftPoint, int width, int height, Color color, Color innerColor) {
		this(upperLeftPoint, width, height);
		setColor(color);
		setInnerColor(innerColor);
	}

	public Rectangle(Point upperLeftPoint, int width, int height, boolean selected, Color color) {
		this(upperLeftPoint, width, height, selected);
		setColor(color);
	}

	public Rectangle(Point upperLeftPoint, int width, int height, boolean selected, Color color, Color innerColor) {
		this(upperLeftPoint,  width,  height, selected, color);
		setInnerColor(innerColor);
	}

	public boolean equals(Object obj) {
		if (obj instanceof Rectangle) {
			if (this.point == ((Rectangle) obj).point && this.width == ((Rectangle) obj).width
					&& this.height == ((Rectangle) obj).height && this.selected == ((Rectangle) obj).selected) {
				return true;
			}
		}
		return false;
	}

	public boolean contains(int x, int y) {
		return (x >= this.point.getX() && x <= this.point.getX() + width && y >= this.point.getY()
				&& y <= this.point.getY() + height);
	}

	public boolean contains(Point tackaKlika) {
		return (tackaKlika.getX() >= this.point.getX() && tackaKlika.getX() <= this.point.getX() + width
				&& tackaKlika.getY() >= this.point.getY() && tackaKlika.getY() <= this.point.getY() + height);
	}

	public int area() {
		return width * height;
	}

	public int circumference() {
		return 2 * width + 2 * height;
	}

	public void draw(Graphics g) {
		g.setColor(color);
		g.drawRect(point.getX(), point.getY(), width, height);
		if (isSelected()) {
			g.setColor(Color.blue);
			g.drawRect(point.getX() - 2, point.getY() - 2, 4, 4);
			g.drawRect(point.getX() + width - 2, point.getY() - 2, 4, 4);
			g.drawRect(point.getX() - 2, point.getY() + height - 2, 4, 4);
			g.drawRect(point.getX() + width - 2, point.getY() + height - 2, 4, 4);
			g.setColor(Color.black);
		}
		fill(g);
	}

	@Override
	public void fill(Graphics g) {
		g.setColor(innerColor);
		g.fillRect(this.point.getX() + 1, this.point.getY() + 1, width - 1, height - 1);
	}

	public Point getPoint() {
		return point;
	}

	public void setPoint(Point point) {
		this.point = point;
	}

	public int getWidth() {
		return width;
	}

	public void setWidth(int width) {
		this.width = width;
	}

	public int getHeight() {
		return height;
	}

	public void setHeight(int height) {
		this.height = height;
	}

	public String toString() {
		return "Upper left point: " + this.point + ", Width: " + this.width + ", Height: " + this.height
				+ ", Edge color: " + getColor() + ", Inner color: " + getInnerColor();
	}

	@Override
	public void moveTo(int x, int y) {
		point.moveTo(x, y);
	}

	@Override
	public void moveBy(int x, int y) {
		point.moveBy(x, y);
	}

	@Override
	public int compareTo(Object obj) {
		if(obj instanceof Rectangle) {
			Rectangle shapeToCompare = (Rectangle)obj;
			return this.area() - shapeToCompare.area();
		}
		return 0;
	}
	
	@Override
	public Rectangle clone() {
	    Rectangle clone = new Rectangle();
	    
	    clone.setPoint(new Point());
	    
	    clone.getPoint().setX(this.getPoint().getX());
	    clone.getPoint().setY(this.getPoint().getY());
	    clone.getPoint().setColor(this.getPoint().getColor());
	    clone.getPoint().setSelected(this.getPoint().isSelected());
	    
	    clone.setWidth(this.getWidth());
	    clone.setHeight(this.getHeight());
	    clone.setColor(this.getColor());
	    clone.setInnerColor(this.getInnerColor());
	    clone.setSelected(this.isSelected());
	    
	    return clone;
	}
}
