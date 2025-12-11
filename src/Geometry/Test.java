package Geometry;

import java.util.Scanner;

public class Test {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Point prvaTackaTest = new Point();
		Point drugaTacka = new Point();
		Point point1 = new Point();
		Point point2 = new Point();
		Line line1 = new Line();
		Point tacka = new Point();

		System.out.println(prvaTackaTest.getX());

		prvaTackaTest.setX(50);

		System.out.println(prvaTackaTest.getX());
		System.out.println(drugaTacka.getX());

		drugaTacka.setX(60);

		System.out.println(drugaTacka.getX());
		System.out.print("Unesite x koridinate takce: ");

		tacka.setX(sc.nextInt());

		System.out.print("Unesite y kordinate tacke: ");

		tacka.setY(sc.nextInt());

		System.out.println("Tacka ima kordinate x: " + tacka.getX() + " y: " + tacka.getY());
		System.out.println(prvaTackaTest.distance(drugaTacka));

		point1.setX(20);
		point1.setY(20);
		point2.setX(20);
		point2.setY(20);
		point1.setX(point2.getY());
		// System.out.println(line1.getStartPoint().getX());
		line1.setStartPoint(point1);
		line1.setEndPoint(point2);

		System.out.println(line1.getStartPoint().getX());
		System.out.println(line1.getStartPoint().getY());
		System.out.println(line1.getEndPoint().getX());
		System.out.println(line1.getEndPoint().getY());

		line1.getEndPoint().setY(23);

		System.out.println(line1.getEndPoint().getY());
		System.out.println(point2.getY());

		line1.getStartPoint().setX(line1.getEndPoint().getY());
		line1.getEndPoint().setX((int) line1.length() - (line1.getStartPoint().getX() + line1.getStartPoint().getY()));

		Rectangle rect = new Rectangle();
		Circle circle = new Circle();

		rect.setPoint(tacka);

		rect.getPoint().setX(10);
		rect.getPoint().setY(15);

		circle.setCenter(rect.getPoint());
		circle.getCenter().setX(rect.area() - line1.getStartPoint().getY());

		Point newPoint = new Point(10, 15);

		System.out.println(newPoint);
		System.out.println(line1);

		int a = 4;
		int b = 4;

		System.out.println(a == b);

		Point newPoint2 = new Point(10, 15);

		System.out.println(newPoint == newPoint2);
		System.out.println(newPoint.equals(newPoint2));
		System.out.println(newPoint.equals(line1));
		System.out.println(rect);
		System.out.println(circle);

		Donut donut1 = new Donut(newPoint, 50, 45);
	

		System.out.println(donut1);

		// Shape shape1 = new Shape(); --> ovo nije mogice
		Shape shape1 = new Point(50, 60);

		System.out.println(shape1.isSelected());
		System.out.println(((Point) shape1).getX());

		sc.close();
	}

}