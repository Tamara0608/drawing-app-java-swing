package Geometry;

import java.awt.Color;
import java.awt.Graphics;

public class Point extends Shape {
	private int x;
	private int y;

	public Point() {
	}

	public Point(int x, int y) {
		this.x = x;
		this.y = y;
	}

	public Point(int x, int y, boolean selected) {
		this(x, y);
		this.selected = selected;
	}
	public Point(int x, int y, Color outerColor) {
		this(x, y);
		setColor(outerColor);
	}

	public Point(int x, int y, boolean selected, Color outerColor) {
		this(x, y, selected);
		setColor(outerColor);
	}
	public double distance(Point tacka) {
		int a = this.x - tacka.x;
		int b = this.y - tacka.y;
		double distance = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));
		return distance;
	}

	public boolean equals(Object obj) {
		if (obj instanceof Point) {
			if (this.x == ((Point) obj).x && this.y == ((Point) obj).y && this.selected == ((Point) obj).selected) {
				return true;
			}
		}
		return false;
	}

	public boolean contains(int x, int y) {
		Point tackaKlika = new Point(x, y);
		return this.distance(tackaKlika) <= 2;
	}

	public void draw(Graphics g) {
		
		g.setColor(getColor());  
		g.drawLine(x, y - 4, x, y + 4);
		g.drawLine(x - 4, y, x + 4, y);
		
		if (selected) {
			g.drawRect(x-12, y-12, 24, 24);
			
		}
	}

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
		return;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
		return;
	}

	public String toString() {
		return "(" + this.x + ", " + this.y + "), Color: " + getColor();
	}

	@Override
	public void moveTo(int x, int y) {
		this.x = x;
		this.y = y;
	}
	
	@Override
	public Point clone() {
	    Point clone = new Point();
	    clone.setX(this.getX());
	    clone.setY(this.getY());
	    clone.setColor(this.getColor());
	    clone.setSelected(this.isSelected());
	    return clone;
	}

	@Override
	public void moveBy(int x, int y) {
		this.x += x;
		this.y += y;
	}

	@Override
	public int compareTo(Object o) {
		if(o instanceof Point) {
			Point shapeToCompare = (Point)o;
			return (int)this.distance(new Point(0,0))
					- (int)shapeToCompare.distance(new Point(0,0));
		}
		return 0;
	}
}