/*package Geometry;

import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;

import javax.swing.JOptionPane;
import javax.swing.JPanel;

import controller.DrawingController;
import model.DrawingModel;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class PnlDrawing extends JPanel {

	private static final long serialVersionUID = 1L;
	//private String currentTool = null;
	//private Color innerColor;
	//private Color outerColor;
	//private Point startPoint;
	//private int rectangleWidth;
	//private int rectangleHeight;
	//private int circleRadius;
	//private int donutOuterRadius;
	//private int donutInnerRadius;
	private DrawingModel model;
	private DrawingController controller;



	public PnlDrawing(DrawingModel model, DrawingController controller) {
	    this.model = model;
	    this.controller = controller;

	    addMouseListener(new MouseAdapter() {
	        @Override
	        public void mouseClicked(MouseEvent e) {
	            controller.handleMouseClick(e);
	        }
	    });
	} }

	/*private void addShape(int x, int y) {
		switch (currentTool) {
		case "Point":
			model.getShapes().add(new Point(x, y, outerColor));
			break;
		case "Line":
			if (startPoint == null) {
				startPoint = new Point(x, y);
			} else {
				model.getShapes().add(new Line(startPoint, new Point(x, y), outerColor));
				startPoint = null;
			}
			break;
		case "Rectangle":
			if (rectangleWidth > 0 && rectangleHeight > 0) {
				model.getShapes().add(new Rectangle(new Point(x, y), rectangleWidth, rectangleHeight, outerColor, innerColor));
			} else {
				JOptionPane.showMessageDialog(this, "Rectangle width and height must be greater than 0.", "Warning",
						JOptionPane.WARNING_MESSAGE);
			}
			break;
		case "Circle":
			if (circleRadius > 0) {
				model.getShapes().add(new Circle(new Point(x, y), circleRadius, outerColor, innerColor));
			} else {
				JOptionPane.showMessageDialog(this, "Circle radius must be greater than 0.", "Warning",
						JOptionPane.WARNING_MESSAGE);
			}
			break;
		case "Donut":
			if (donutInnerRadius > 0 && donutOuterRadius > donutInnerRadius) {
				model.getShapes().add(new Donut(new Point(x, y), donutOuterRadius, donutInnerRadius, outerColor, innerColor));
			} else {
				JOptionPane.showMessageDialog(this,
						"Donut inner radius must be greater than 0 and outer radius must be greater than inner radius.",
						"Warning", JOptionPane.WARNING_MESSAGE);
			}
			break;
		default:
			break;
		}
	}

	private void selectShape(int x, int y) {
		Shape shapeToSelect = null;
		for (int i = model.getShapes().size() - 1; i >= 0; i--) {
			Shape shape = model.getShapes().get(i);
			if (shape.contains(x, y)) {
				shapeToSelect = shape;
				break;
			}
		}
		if (shapeToSelect != null) {
			if (model.getSelectedShape() == shapeToSelect) {
				shapeToSelect.setSelected(false);
				model.setSelectedShape(null);
			} else {
				if (model.getSelectedShape() != null) {
					model.getSelectedShape().setSelected(false);
				}
				shapeToSelect.setSelected(true);
				model.setSelectedShape(shapeToSelect);
			}
		} else {
			if (model.getSelectedShape() != null) {
				model.getSelectedShape().setSelected(false);
				model.setSelectedShape(null);
			}
		}
	}
	public void deleteSelectedShape() {
		if (model.getSelectedShape() != null) {
			int response = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete the selected shape?",
					"Confirm Deletion", JOptionPane.YES_NO_OPTION);
			if (response == JOptionPane.YES_OPTION) {
				model.getShapes().remove(model.getSelectedShape());
				model.setSelectedShape(null);
				repaint();
			}
		} else {
			JOptionPane.showMessageDialog(this, "No shape selected for deletion.", "Warning",
					JOptionPane.WARNING_MESSAGE);
		}
	} */

	/*public void modifySelectedShape() {
		if (model.getSelectedShape() != null) {
			if (model.getSelectedShape() instanceof Donut) {
				Donut donut = (Donut) model.getSelectedShape();
				DlgDonutDraw dlgDonut = new DlgDonutDraw();
				dlgDonut.getTxtX().setEnabled(true);
				dlgDonut.getTxtX().setText(String.valueOf(donut.getCenter().getX()));
				dlgDonut.getTxtY().setEnabled(true);
				dlgDonut.getTxtY().setText(String.valueOf(donut.getCenter().getY()));
				dlgDonut.getTxtInner().setText(String.valueOf(donut.getInnerRadius()));
				dlgDonut.getTxtOuter().setText(String.valueOf(donut.getRadius()));
				dlgDonut.getBtnInnerColor().setEnabled(true);
				dlgDonut.getBtnOuterColor().setEnabled(true);
				dlgDonut.getBtnInnerColor().setBackground(donut.getInnerColor());
				dlgDonut.getBtnOuterColor().setBackground(donut.getColor());
				dlgDonut.setVisible(true);
				if (dlgDonut.isConfirm()) {
					donut.setCenter(new Point(Integer.parseInt(dlgDonut.getTxtX().getText()),
							Integer.parseInt(dlgDonut.getTxtY().getText())));
					donut.setColor(dlgDonut.getBtnOuterColor().getBackground());
					donut.setInnerColor(dlgDonut.getBtnInnerColor().getBackground());
					try {
						donut.setRadius(Integer.parseInt(dlgDonut.getTxtOuter().getText()));
						donut.setInnerRadius(Integer.parseInt(dlgDonut.getTxtInner().getText()));

					} catch (Exception e) {
						JOptionPane.showMessageDialog(this, "Radiuses must be greater than 0.", "Error",
								JOptionPane.ERROR_MESSAGE);
						return;
					}

					model.getSelectedShape().setSelected(false);
					model.setSelectedShape(null);
					repaint();
				}
			} else if (model.getSelectedShape() instanceof Circle) {
				Circle circle = (Circle) model.getSelectedShape();
				DlgCircle dlgCircle = new DlgCircle();
				dlgCircle.getTxtX().setEnabled(true);
				dlgCircle.getTxtX().setText(String.valueOf(circle.getCenter().getX()));
				dlgCircle.getTxtY().setEnabled(true);
				dlgCircle.getTxtY().setText(String.valueOf(circle.getCenter().getY()));
				dlgCircle.getTxtRadius().setText(String.valueOf(circle.getRadius()));
				dlgCircle.getBtnInnerColor().setEnabled(true);
				dlgCircle.getBtnOuterColor().setEnabled(true);
				dlgCircle.getBtnInnerColor().setBackground(circle.getInnerColor());
				dlgCircle.getBtnOuterColor().setBackground(circle.getColor());
				dlgCircle.setVisible(true);
				if (dlgCircle.isConfirm()) {
					circle.setCenter(new Point(Integer.parseInt(dlgCircle.getTxtX().getText()),
							Integer.parseInt(dlgCircle.getTxtY().getText())));
					circle.setColor(dlgCircle.getBtnOuterColor().getBackground());
					circle.setInnerColor(dlgCircle.getBtnInnerColor().getBackground());
					try {
						circle.setRadius(Integer.parseInt(dlgCircle.getTxtRadius().getText()));

					} catch (Exception e) {
						JOptionPane.showMessageDialog(this, "Radius must be greater than 0.", "Error",
								JOptionPane.ERROR_MESSAGE);
						return;
					}
					model.getSelectedShape().setSelected(false);
					model.setSelectedShape(null);
					repaint();
				}
			} else if (model.getSelectedShape() instanceof Point) {
				Point point = (Point) model.getSelectedShape();
				DLGPoint dlgPoint = new DLGPoint();
				dlgPoint.getTxtX().setEnabled(true);
				dlgPoint.getTxtX().setText(String.valueOf(point.getX()));
				dlgPoint.getTxtY().setEnabled(true);
				dlgPoint.getTxtY().setText(String.valueOf(point.getY()));
				dlgPoint.getBtnOuterColor().setBackground(point.getColor());
				dlgPoint.setVisible(true);
				if (dlgPoint.isConfirm()) {
					try {
						int newX = Integer.parseInt(dlgPoint.getTxtX().getText());
						int newY = Integer.parseInt(dlgPoint.getTxtY().getText());
						point.setX(newX);
						point.setY(newY);
						point.setColor(dlgPoint.getBtnOuterColor().getBackground());
						model.getSelectedShape().setSelected(false);
						model.setSelectedShape(null);

						repaint();
					} catch (NumberFormatException e) {
						JOptionPane.showMessageDialog(this, "Coordinates must be valid integers.", "Error",
								JOptionPane.ERROR_MESSAGE);
					}
				}
			} else if (model.getSelectedShape() instanceof Line) {
				Line line = (Line) model.getSelectedShape();
				DlgLine dlgLine = new DlgLine();
				dlgLine.getTxtX1().setEnabled(true);
				dlgLine.getTxtX1().setText(String.valueOf(line.getStartPoint().getX()));
				dlgLine.getTxtY1().setEnabled(true);
				dlgLine.getTxtY1().setText(String.valueOf(line.getStartPoint().getY()));
				dlgLine.getTxtX2().setEnabled(true);
				dlgLine.getTxtX2().setText(String.valueOf(line.getEndPoint().getX()));
				dlgLine.getTxtY2().setEnabled(true);
				dlgLine.getTxtY2().setText(String.valueOf(line.getEndPoint().getY()));
				dlgLine.getBtnOuterColor().setBackground(line.getColor());
				dlgLine.setVisible(true);
				if (dlgLine.isConfirm()) {
					try {
						int X1 = Integer.parseInt(dlgLine.getTxtX1().getText());
						int Y1 = Integer.parseInt(dlgLine.getTxtY1().getText());
						int X2 = Integer.parseInt(dlgLine.getTxtX2().getText());
						int Y2 = Integer.parseInt(dlgLine.getTxtY2().getText());
						line.getStartPoint().setX(X1);
						line.getStartPoint().setY(Y1);
						line.getEndPoint().setX(X2);
						line.getEndPoint().setY(Y2);
						line.setColor(dlgLine.getBtnOuterColor().getBackground());
					} catch (NumberFormatException e) {
						JOptionPane.showMessageDialog(this, "Coordinates must be valid integers.", "Error",
								JOptionPane.ERROR_MESSAGE);
					}
					model.getSelectedShape().setSelected(false);
					model.setSelectedShape(null);

					repaint();
				}
			} else if (model.getSelectedShape() instanceof Rectangle) {
				Rectangle rectangle = (Rectangle) model.getSelectedShape();
				DlgRectangle dlgRectangle = new DlgRectangle();
				dlgRectangle.getTxtX().setEnabled(true);
				dlgRectangle.getTxtX().setText(String.valueOf(rectangle.getPoint().getX()));
				dlgRectangle.getTxtY().setEnabled(true);
				dlgRectangle.getTxtY().setText(String.valueOf(rectangle.getPoint().getY()));
				dlgRectangle.getTxtHeight().setText(String.valueOf(rectangle.getHeight()));
				dlgRectangle.getTxtWidth().setText(String.valueOf(rectangle.getWidth()));
				dlgRectangle.getBtnInnerColor().setEnabled(true);
				dlgRectangle.getBtnOuterColor().setEnabled(true);
				dlgRectangle.getBtnInnerColor().setBackground(rectangle.getInnerColor());
				dlgRectangle.getBtnOuterColor().setBackground(rectangle.getColor());
				dlgRectangle.setVisible(true);
				if (dlgRectangle.isConfirm()) {
					rectangle.setPoint(new Point(Integer.parseInt(dlgRectangle.getTxtX().getText()),
							Integer.parseInt(dlgRectangle.getTxtY().getText())));
					rectangle.setHeight(Integer.parseInt(dlgRectangle.getTxtHeight().getText()));
					rectangle.setWidth(Integer.parseInt(dlgRectangle.getTxtWidth().getText()));
					rectangle.setColor(dlgRectangle.getBtnOuterColor().getBackground());
					rectangle.setInnerColor(dlgRectangle.getBtnInnerColor().getBackground());
					model.getSelectedShape().setSelected(false);
					model.setSelectedShape(null);

					repaint();
				}
			}
		} else {
			JOptionPane.showMessageDialog(this, "No shape selected for modification.", "Warning",
					JOptionPane.WARNING_MESSAGE);
		}
	}

	public void setCurrentTool(String currentTool) {
		this.currentTool = currentTool;
	}

	public void setInnerColor(Color innerColor) {
		this.innerColor = innerColor;
	}

	public void setOuterColor(Color outerColor) {
		this.outerColor = outerColor;
	}


	public void setRectangleDimensions(int width, int height) {
		this.rectangleWidth = width;
		this.rectangleHeight = height;
	}

	public void setCircleRadius(int radius) {
		this.circleRadius = radius;
	}

	public void setDonutRadiuses(int innerRadius, int outerRadius) {
		this.donutOuterRadius = outerRadius;
		this.donutInnerRadius = innerRadius;
	}
}*/
