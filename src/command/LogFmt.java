package command;

import java.awt.Color;
import Geometry.*;

public class LogFmt {
	private LogFmt() {
	}

	public static String c(Color col) {
		if (col == null)
			return "NONE";
		return String.format("#%02X%02X%02X", col.getRed(), col.getGreen(), col.getBlue());
	}

	public static String kind(Shape sh) {
		if (sh instanceof Donut)
			return "DONUT";
		if (sh instanceof Circle)
			return "CIRCLE";
		if (sh instanceof Rectangle)
			return "RECT";
		if (sh instanceof Line)
			return "LINE";
		if (sh instanceof Point)
			return "POINT";
		if (sh instanceof HexagonAdapter)
			return "HEXAGON";
		return "SHAPE";
	}

	public static String id(Shape sh) {
		if (sh instanceof Point p)
			return "PT(" + p.getX() + "," + p.getY() + ")";
		if (sh instanceof Line l)
			return "LN(" + l.getStartPoint().getX() + "," + l.getStartPoint().getY() + ")";
		if (sh instanceof Rectangle r)
			return "RE(" + r.getPoint().getX() + "," + r.getPoint().getY() + ")";
		if (sh instanceof Donut d)
			return "DO(" + d.getCenter().getX() + "," + d.getCenter().getY() + ")";
		if (sh instanceof Circle c)
			return "CI(" + c.getCenter().getX() + "," + c.getCenter().getY() + ")";
		if (sh instanceof HexagonAdapter h)
			return "HEX(" + h.getX() + "," + h.getY() + ")";
		return "SHAPE_ID";
	}

	public static String data(Shape sh) {
		if (sh instanceof Point p) {
			return String.format("x:%d,y:%d,edge:%s", p.getX(), p.getY(), c(p.getColor()));
		}
		if (sh instanceof Line l) {
			return String.format("x1:%d,y1:%d,x2:%d,y2:%d,edge:%s", l.getStartPoint().getX(), l.getStartPoint().getY(),
					l.getEndPoint().getX(), l.getEndPoint().getY(), c(l.getColor()));
		}
		if (sh instanceof Rectangle r) {
			return String.format("x:%d,y:%d,w:%d,h:%d,edge:%s,fill:%s", r.getPoint().getX(), r.getPoint().getY(),
					r.getWidth(), r.getHeight(), c(r.getColor()), c(r.getInnerColor()));
		}
		if (sh instanceof Donut d) {
			return String.format("cx:%d,cy:%d,r:%d,ir:%d,edge:%s,fill:%s", d.getCenter().getX(), d.getCenter().getY(),
					d.getRadius(), d.getInnerRadius(), c(d.getColor()), c(d.getInnerColor()));
		}
		if (sh instanceof Circle c) {
			return String.format("cx:%d,cy:%d,r:%d,edge:%s,fill:%s", c.getCenter().getX(), c.getCenter().getY(),
					c.getRadius(), c(c.getColor()), c(c.getInnerColor()));
		}
		if (sh instanceof HexagonAdapter h) {
			return String.format("cx:%d,cy:%d,r:%d,edge:%s,fill:%s", h.getX(), h.getY(), h.getRadius(), c(h.getColor()),
					c(h.getInnerColor()));
		}
		return "no_data";
	}

	public static String draw(Shape sh) {
		if (sh instanceof Point)
			return "( . )";
		if (sh instanceof Line)
			return "/---/";
		if (sh instanceof Rectangle)
			return "[___]";
		if (sh instanceof Donut)
			return "( O )";
		if (sh instanceof Circle)
			return "(   )";
		if (sh instanceof HexagonAdapter)
			return "<_H_>";
		return "[?]";
	}
}