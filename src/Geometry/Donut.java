package Geometry;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Shape;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;

import java.awt.Graphics;

public class Donut extends Circle {
	private int innerRadius; 
	
	public Donut() {
	}

	public Donut(Point center, int radius, int innerRadius) {
		super(center, radius);
		this.innerRadius = innerRadius;
	}

	public Donut(Point center, int radius, int innerRadius, boolean selected) {
		super(center, radius, selected);
		this.innerRadius = innerRadius;
	}
	public Donut(Point center, int radius, int innerRadius, boolean selected, Color color) {
		this(center, radius, innerRadius, selected);
		setColor(color);
	}

	public Donut(Point center, int radius, int innerRadius, Color color, Color innerColor) {
		this(center, radius, innerRadius);
		setColor(color);
		setInnerColor(innerColor);
	}

	public Donut(Point center, int radius, int innerRadius, boolean selected, Color color, Color innerColor) {
		this(center, radius, innerRadius, selected, color);
		setInnerColor(innerColor);
	}

	public double area() {
		return super.area() - innerRadius * innerRadius * Math.PI;
	}

	public double circumference() {
		return super.circumference() + 2 * innerRadius * Math.PI;
	}

	public boolean equals(Object obj) {
		if (obj instanceof Donut) {
			Donut pomocna = (Donut) obj;
			if (getCenter().equals(pomocna.getCenter()) && getRadius() == pomocna.getRadius()
					&& innerRadius == pomocna.getInnerRadius())
				return true;
			else
				return false;
		} else
			return false;
	}

	public boolean contains(int x, int y) {
		return super.contains(x, y) && getCenter().distance(new Point(x, y)) >= innerRadius;
	}

	public boolean contains(Point p) {
		return this.contains(p.getX(), p.getY());
	}
	
	@Override
	public void fill(Graphics g) {
	    Graphics2D g2d = (Graphics2D) g;

	    Shape outer = new Ellipse2D.Double(
	        getCenter().getX() - getRadius(),
	        getCenter().getY() - getRadius(),
	        getRadius() * 2,
	        getRadius() * 2
	    );

	    Shape inner = new Ellipse2D.Double(
	        getCenter().getX() - innerRadius,
	        getCenter().getY() - innerRadius,
	        innerRadius * 2,
	        innerRadius * 2
	    );

	    Area ring = new Area(outer);
	    ring.subtract(new Area(inner));   

	    g2d.setColor(getInnerColor());    
	    g2d.fill(ring);
	}

	@Override
	public void draw(Graphics g) {
		
		fill(g); 
		
		g.setColor(color);
		g.drawOval(getCenter().getX()-innerRadius,
				getCenter().getY()-innerRadius,
				2*innerRadius, 2*innerRadius);
		
		if (isSelected()) {
			g.setColor(Color.BLUE);
			g.drawRect(getCenter().getX() - 2, getCenter().getY() - 2, 4, 4);
			g.drawRect(getCenter().getX() - innerRadius - 2, getCenter().getY() - 2, 4, 4);
			g.drawRect(getCenter().getX() + innerRadius - 2, getCenter().getY() - 2, 4, 4);
			g.drawRect(getCenter().getX() - 2, getCenter().getY() - innerRadius - 2, 4, 4);
			g.drawRect(getCenter().getX() - 2, getCenter().getY() + innerRadius - 2, 4, 4);
			g.setColor(Color.black);
		}
		
	}

	public int getInnerRadius() {
		return innerRadius;
	}

	public void setInnerRadius(int innerRadius) {
		this.innerRadius = innerRadius;
	}

	public String toString() {
		return super.toString() + ", Inner Radius: " + innerRadius;
	}

	@Override
	public int compareTo(Object obj) {
		if (obj instanceof Donut) {
			Donut shapeToCompare = (Donut) obj;
			return (int) (this.area() - shapeToCompare.area());
		}
		return 0;
	}

	public Donut clone(Donut clone) {
	    
	    this.getCenter().setX(clone.getCenter().getX());
	    this.getCenter().setY(clone.getCenter().getY());
	    this.getCenter().setColor(clone.getCenter().getColor());
	    this.getCenter().setSelected(clone.getCenter().isSelected());
	    
	    this.setRadius(clone.getRadius());      // Spoljašnji r
	    this.setInnerRadius(clone.getInnerRadius()); // Unutrašnji r
	    this.setColor(clone.getColor());
	    this.setInnerColor(clone.getInnerColor());
	    this.setSelected(clone.isSelected());
	    
	    return this;
	}
}