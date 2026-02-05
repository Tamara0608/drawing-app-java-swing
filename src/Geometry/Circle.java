package Geometry;

import java.awt.Color;
import java.awt.Graphics;

public class Circle extends Shape {
	private Point center;
	private int radius;

	public Circle() {
		
		  this.center = new Point();
	}

	public Circle(Point center, int radius) {
		this.center = center;
		this.radius = radius;
	}

	public Circle(Point center, int radius, boolean selected) {
		this.center = center;
		this.radius = radius;
		this.selected = selected;
	}
	public Circle(Point center, int radius, Color color, Color innerColor) {
		this(center, radius);
		setColor(color);
		setInnerColor(innerColor);
	}

	public Circle(Point center, int radius, boolean selected, Color color) {
		this(center, radius, selected);
		setColor(color);
	}

	public Circle(Point center, int radius, boolean selected, Color color, Color innerColor) {
		this(center, radius, selected, color);
		setInnerColor(innerColor);
	}

	public boolean equals(Object obj) {
		if (obj instanceof Circle) {
			if (this.center == ((Circle) obj).center && this.radius == ((Circle) obj).radius
					&& this.selected == ((Circle) obj).selected) {
				return true;
			}
		}
		return false;
	}

	public boolean contains(int x, int y) {
		Point tackaKlika = new Point(x, y);
		return (this.center.distance(tackaKlika) <= this.radius);
	}

	public boolean contains(Point tackaKlika) {
		return (this.center.distance(tackaKlika) <= this.radius);
	}

	public double area() {
		return Math.pow(radius, 2) * Math.PI;
	}

	public double circumference() {
		return 2 * radius * Math.PI;
	}
	public void fill(Graphics g) {
		g.setColor(getInnerColor());
		g.fillOval(this.center.getX() - radius + 1, this.center.getY() - radius + 1, radius * 2 - 2, radius * 2 - 2);
	}

	@Override
	public void draw(Graphics g) {
		g.setColor(color);
		g.drawOval(center.getX()-radius,
				center.getY()-radius,
				2*radius, 2*radius);
		
		if (isSelected()) {
			g.setColor(Color.BLUE);
			g.drawRect(center.getX() - 2, center.getY() - 2, 4, 4);
			g.drawRect(center.getX() - radius - 2, center.getY() - 2, 4, 4);
			g.drawRect(center.getX() + radius - 2, center.getY() - 2, 4, 4);
			g.drawRect(center.getX() - 2, center.getY() - radius - 2, 4, 4);
			g.drawRect(center.getX() - 2, center.getY() + radius - 2, 4, 4);
			g.setColor(Color.black);
		}
		fill(g);
	}

	public Point getCenter() {
		return center;
	}

	public void setCenter(Point center) {
		this.center = center;
	}

	public int getRadius() {
		return radius;
	}

	public void setRadius(int radius) {
	    this.radius = radius;
	}


	public String toString() {
		return "Ceter point: " + this.center + ", Radius: " + this.radius+ 
		           ", Edge color: " + getColor() + ", Inner color: " + getInnerColor();
	}

	@Override
	public void moveTo(int x, int y) {
		center.moveTo(x, y);
	}

	@Override
	public void moveBy(int x, int y) {
		center.moveBy(x, y);
	}

	@Override
	public int compareTo(Object obj) {
		if(obj instanceof Circle) {
			Circle shapeToCompare = (Circle)obj;
			return (int)(this.area() - shapeToCompare.area());
		}
		return 0;
	}
	
	@Override
	public Circle clone() {
	    
	    Circle clone = new Circle();
	   
	    clone.getCenter().setX(this.getCenter().getX());
	    clone.getCenter().setY(this.getCenter().getY());
	    clone.getCenter().setColor(this.getCenter().getColor());
	    clone.getCenter().setSelected(this.getCenter().isSelected());
	    
	    clone.setRadius(this.getRadius());
	    clone.setColor(this.getColor());
	    clone.setInnerColor(this.getInnerColor());
	    clone.setSelected(this.isSelected());

	    return clone;
	}
	
}
