package Geometry;

import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.Iterator;

import javax.swing.JFrame;
import javax.swing.JPanel;


public class Drawing extends JPanel {

	private static final long serialVersionUID = 1L;

	public static void main(String[] args) {
		JFrame frame = new JFrame("Iscrtavanje oblika");
		frame.setSize(800, 600);
		Drawing drawing = new Drawing();
		frame.getContentPane().add(drawing);
		frame.setVisible(true);
	}
	
	public Drawing() {

	}
	
	public void paint(Graphics g) {
		Shape shape1 = new Point(50,60);
		Shape shape2 = new Line(new Point(50,20), new Point(70,60));
		shape1.draw(g);
		g.setColor(Color.RED);
		shape1.draw(g);
		g.setColor(Color.green);
		shape2.draw(g);
		
		System.out.println(((Line)shape2).length());
		//Vezbe 8
		Point p81=new Point(50,60);
		Shape r81=new Rectangle(p81,150,200);
		Shape c81=new Circle(p81,50);
		ArrayList<Shape> shapes =new ArrayList<Shape>();
	shapes.add(p81);
	shapes.add(r81);
	shapes.add(c81);
	Iterator<Shape> it=shapes.iterator(); 	
	g.setColor(Color.yellow);
	while(it.hasNext()) {
		Shape tempShape=it.next();
		tempShape.draw(g);
		tempShape.moveBy(10, 0);
		tempShape.draw(g);
	} 
	//izuzeci 
	try {
	((Circle)c81).setRadius(-50); 
	} catch (Exception e) {
		//e.printStackTrace();
		System.out.println(e.getMessage());
	} finally {
		System.out.println("Finally - Da li cu se izvrsiti?");
	}
	System.out.println("Da li cu se izvrsiti?");
	//selekcija 
	Point p82=new Point(200,200, true);
	p82.draw(g);
	c81.draw(g);

	}	
	

}