package Geometry;

import java.awt.Color;
import java.awt.Graphics;

public class Line extends Shape {
	private Point startPoint;
	private Point endPoint;

	public Line() {
		
	    this.startPoint = new Point();
	    this.endPoint = new Point();
	}

	public Line(Point startPoint, Point endPoint) {
		this.startPoint = startPoint;
		this.endPoint = endPoint;
	}

	public Line(Point startPoint, Point endPoint, boolean selected) {
		this.startPoint = startPoint;
		this.endPoint = endPoint;
		this.selected = selected;
	}

	public Line(Point startPoint, Point endPoint, Color color) {
		this(startPoint, endPoint);
		setColor(color);
	}

	public Line(Point startPoint, Point endPoint, boolean selected, Color color) {
		this(startPoint, endPoint, selected);
		setColor(color);
	}

	public double length() {
		return startPoint.distance(endPoint);
	}

	public boolean equals(Object obj) {
		if (obj instanceof Line) {
			if (this.startPoint == ((Line) obj).startPoint && this.endPoint == ((Line) obj).endPoint
					&& this.selected == ((Line) obj).selected) {
				return true;
			}
		}
		return false;
	}

	public boolean contains(int x, int y) {
		Point tackaKlika = new Point(x, y);
		return this.startPoint.distance(tackaKlika) + this.endPoint.distance(tackaKlika) - length() <= 2;
	}

	@Override
	public void draw(Graphics g) {
		g.setColor(color);
		g.drawLine(startPoint.getX(), startPoint.getY(), endPoint.getX(), endPoint.getY());

		if (isSelected()) {
			g.setColor(Color.BLUE);
			g.drawRect(startPoint.getX() - 2, startPoint.getY() - 2, 4, 4);
			g.drawRect(endPoint.getX() - 2, endPoint.getY() - 2, 4, 4);
			g.setColor(Color.black);
		}
	}

	public Point getStartPoint() {
		return startPoint;
	}

	public void setStartPoint(Point startPoint) {
		this.startPoint = startPoint;
	}

	public Point getEndPoint() {
		return endPoint;
	}

	public void setEndPoint(Point endPoint) {
		this.endPoint = endPoint;
	}

	public String toString() {
		return this.startPoint + " --> " + this.endPoint + ", Color: " + getColor();
	}

	@Override
	public void moveTo(int x, int y) {
		// ostavljeno ovako jer bismo u suprotnom od linije doblili tacku
	}

	@Override
	public void moveBy(int x, int y) {
		startPoint.moveBy(x, y);
		endPoint.moveBy(x, y);
	}

	@Override
	public int compareTo(Object obj) {
		if (obj instanceof Line) {
			Line shapeToCompare = (Line) obj;
			return (int) (this.length() - shapeToCompare.length());
		}
		return 0;
	}
	
	@Override
	public Line clone() {
		Line copy = new Line();

		copy.getStartPoint().setX(this.getStartPoint().getX());
		copy.getStartPoint().setY(this.getStartPoint().getY());
		copy.getStartPoint().setColor(this.getStartPoint().getColor());
		copy.getStartPoint().setSelected(this.getStartPoint().isSelected());

		copy.getEndPoint().setX(this.getEndPoint().getX());
		copy.getEndPoint().setY(this.getEndPoint().getY());
		copy.getEndPoint().setColor(this.getEndPoint().getColor());
		copy.getEndPoint().setSelected(this.getEndPoint().isSelected());

		copy.setColor(this.getColor());
		copy.setSelected(this.isSelected());

		return copy;
	}
}