package Geometry;

import java.awt.Color;
import java.awt.Graphics;
import hexagon.Hexagon; 

public class HexagonAdapter extends Shape {

	private Hexagon hexagon; 

	public HexagonAdapter(Point center, int radius, Color edgeColor, Color areaColor) {
		this.hexagon = new Hexagon(center.getX(), center.getY(), radius);
		this.hexagon.setBorderColor(edgeColor);
		this.hexagon.setAreaColor(areaColor);
		
		this.color = edgeColor;
		this.innerColor = areaColor;
	}

	@Override
	public void draw(Graphics g) {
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

	@Override
	public Shape clone() {
		Point center = new Point(hexagon.getX(), hexagon.getY());
		return new HexagonAdapter(center, hexagon.getR(), getColor(), getInnerColor());
	}

	@Override
	public String toString() {
	
		return "Hexagon: center=(" + hexagon.getX() + "," + hexagon.getY() + "), radius=" + hexagon.getR()
		 +
         ", outer=" + getColor() +
         ", inner=" + getInnerColor();
}
 
    public void setRadius(int radius){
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
 
}