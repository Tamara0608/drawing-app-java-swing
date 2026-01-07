package controller;

import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import Geometry.Circle;
import Geometry.Donut;
import Geometry.Line;
import Geometry.Point;
import Geometry.Rectangle;
import Geometry.Shape;
import model.DrawingModel;
import view.DrawingFrame;
import view.DrawingView;

public class DrawingController {

    private final DrawingModel model;
    private final DrawingFrame frame;

    private static final Color DEFAULT_POINT_COLOR = Color.BLACK;
    private static final Color DEFAULT_LINE_COLOR  = Color.BLACK;
    private static final Color DEFAULT_FILL_OUTER  = Color.BLACK;
    private static final Color DEFAULT_FILL_INNER  = Color.WHITE;
    
    private Color globalOuterColor = DEFAULT_FILL_OUTER;
    private Color globalInnerColor = DEFAULT_FILL_INNER;

    private Color pointColor     = DEFAULT_POINT_COLOR;
    private Color lineColor      = DEFAULT_LINE_COLOR;
    private Color fillOuterColor = DEFAULT_FILL_OUTER;
    private Color fillInnerColor = DEFAULT_FILL_INNER;

    private Point startPoint;
    private int rectangleWidth;
    private int rectangleHeight;
    private int circleRadius;
    private int donutOuterRadius;
    private int donutInnerRadius;

    public DrawingController(DrawingModel model, DrawingFrame frame) {
        this.model = model;
        this.frame = frame;

        initDefaultUIState();
        initListeners();
        initMouseForwarding();
    }

    private void setTool(String tool) {
        frame.setCurrentTool(tool);
    }

    private void refresh() {
        frame.getView().repaint();
    }

    private void clearSelection() {
        if (model.getSelectedShape() != null) {
            model.getSelectedShape().setSelected(false);
            model.setSelectedShape(null);
        }
    }

    private void initDefaultUIState() {
        frame.setColorControlsVisible(true);
        setTool(null);
        
        frame.getBtnOuterColor().setBackground(globalOuterColor);
        frame.getBtnInnerColor().setBackground(globalInnerColor);
    }

    private void initMouseForwarding() {
        DrawingView view = frame.getView();
        view.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                handleMouseClick(e);
            }
        });
    }

    private void initListeners() {

        frame.getTglbtnPoint().addActionListener(e -> {
            if (!frame.getTglbtnPoint().isSelected()) return;
            setTool("Point");
            startPoint = null;
            pointColor = globalOuterColor;
        });

        frame.getTglbtnLine().addActionListener(e -> {
            if (!frame.getTglbtnLine().isSelected()) return;
            setTool("Line");
            startPoint = null;
            lineColor = globalOuterColor;
        });

        frame.getTglbtnRectangle().addActionListener(e -> {
            if (!frame.getTglbtnRectangle().isSelected()) return;

            DrawingFrame.RectangleData data =
                    frame.openRectangleDialog(globalOuterColor, globalInnerColor);

            if (data == null) {
                frame.getTglbtnRectangle().setSelected(false);
                return;
            }

            rectangleWidth  = data.width;
            rectangleHeight = data.height;
            
            fillOuterColor  = data.outer;
            fillInnerColor  = data.inner;

            setTool("Rectangle");
            startPoint = null;
        });

        frame.getTglbtnCircle().addActionListener(e -> {
            if (!frame.getTglbtnCircle().isSelected()) return;

            DrawingFrame.CircleData data =
                    frame.openCircleDialog(globalOuterColor, globalInnerColor);

            if (data == null) {
                frame.getTglbtnCircle().setSelected(false);
                return;
            }

            circleRadius   = data.radius;
            fillOuterColor = data.outer;
            fillInnerColor = data.inner;

            setTool("Circle");
            startPoint = null;
        });

        frame.getTglbtnDonut().addActionListener(e -> {
            if (!frame.getTglbtnDonut().isSelected()) return;

            DrawingFrame.DonutData data =
                    frame.openDonutDialog(globalOuterColor, globalInnerColor);

            if (data == null) {
                frame.getTglbtnDonut().setSelected(false);
                return;
            }

            donutOuterRadius = data.outerRadius;
            donutInnerRadius = data.innerRadius;
            fillOuterColor   = data.outer;
            fillInnerColor   = data.inner;

            setTool("Donut");
            startPoint = null;
        });

        frame.getTglbtnSelect().addActionListener(e -> {
            if (!frame.getTglbtnSelect().isSelected()) return;
            setTool("Select");
            startPoint = null;
        });

        frame.getBtnModify().addActionListener(e -> modifySelectedShape());
        frame.getBtnDelete().addActionListener(e -> deleteSelectedShape());
        
        frame.getBtnOuterColor().addActionListener(e -> {
            Color chosen = javax.swing.JColorChooser.showDialog(
                    frame,
                    "Choose outer color",
                    globalOuterColor
            );
            if (chosen != null) {
            	 globalOuterColor = chosen;
                 frame.getBtnOuterColor().setBackground(chosen);
            }
        });

        frame.getBtnInnerColor().addActionListener(e -> {
            Color chosen = javax.swing.JColorChooser.showDialog(
                    frame,
                    "Choose inner color",
                    globalInnerColor
            );
            if (chosen != null) {
            	globalInnerColor = chosen;
                frame.getBtnInnerColor().setBackground(chosen);
            }
        });

    }

    public void handleMouseClick(MouseEvent e) {

        String tool = frame.getCurrentTool();

        if (tool == null) {
            frame.warning("Please select tool.");
            return;
        }

        if (tool.equals("Select")) {
            selectShape(e.getX(), e.getY());
        } else {
            addShape(e.getX(), e.getY());
        }

        refresh();
    }

    private void addShape(int x, int y) {

        switch (frame.getCurrentTool()) {
            case "Point":
                model.add(new Point(x, y, globalOuterColor));
                break;

            case "Line":
                if (startPoint == null) {
                    startPoint = new Point(x, y);
                } else {
                    model.add(new Line(startPoint, new Point(x, y), globalOuterColor));
                    startPoint = null;
                }
                break;

            case "Rectangle":
                model.add(new Rectangle(new Point(x, y), rectangleWidth, rectangleHeight,
                        fillOuterColor, fillInnerColor));
                break;

            case "Circle":
                model.add(new Circle(new Point(x, y), circleRadius, fillOuterColor, fillInnerColor));
                break;

            case "Donut":
                model.add(new Donut(new Point(x, y), donutOuterRadius, donutInnerRadius,
                        fillOuterColor, fillInnerColor));
                break;

            default:
                break;
        }
    }

    private void selectShape(int x, int y) {
        Shape shapeToSelect = null;

        for (int i = model.size() - 1; i >= 0; i--) {
            Shape shape = model.get(i);
            if (shape.contains(x, y)) {
                shapeToSelect = shape;
                break;
            }
        }
        
        if (shapeToSelect == null) {
            for (int i = 0; i < model.size(); i++) {
                model.get(i).setSelected(false);
            }
            model.setSelectedShape(null);
            return;
        }

        boolean shouldBeSelected = !shapeToSelect.isSelected();
        shapeToSelect.setSelected(shouldBeSelected);

        if (shouldBeSelected) {
            model.setSelectedShape(shapeToSelect);
            return;
        }

        if (model.getSelectedShape() == shapeToSelect) {
            Shape newActive = null;

            for (int i = model.size() - 1; i >= 0; i--) {
                if (model.get(i).isSelected()) {
                    newActive = model.get(i);
                    break;
                }
            }

            model.setSelectedShape(newActive);
        }
    }

    public void deleteSelectedShape() {
        if (model.getSelectedShape() == null) {
            frame.warning("No shape selected for deletion.");
            return;
        }

        if (!frame.confirm("Are you sure you want to delete the selected shape?")) {
            return;
        }

        model.remove(model.getSelectedShape());
        clearSelection();
        refresh();
    }

    public void modifySelectedShape() {
        Shape selected = model.getSelectedShape();

        if (selected == null) {
            frame.warning("No shape selected for modification.");
            return;
        }

        if (selected instanceof Donut) {
            Donut donut = (Donut) selected;

            DrawingFrame.DonutEditData data = frame.openDonutEditDialog(donut);
            if (data == null) return;

            donut.setCenter(new Point(data.x, data.y));
            donut.setColor(data.outer);
            donut.setInnerColor(data.inner);
            donut.setRadius(data.outerRadius);
            donut.setInnerRadius(data.innerRadius);

            clearSelection();
            refresh();
            return;
        }

        if (selected instanceof Circle) {
            Circle circle = (Circle) selected;

            DrawingFrame.CircleEditData data = frame.openCircleEditDialog(circle);
            if (data == null) return;

            circle.setCenter(new Point(data.x, data.y));
            circle.setColor(data.outer);
            circle.setInnerColor(data.inner);
            circle.setRadius(data.radius);

            clearSelection();
            refresh();
            return;
        }

        if (selected instanceof Point) {
            Point point = (Point) selected;

            DrawingFrame.PointEditData data = frame.openPointEditDialog(point);
            if (data == null) return;

            point.setX(data.x);
            point.setY(data.y);
            point.setColor(data.outer);

            clearSelection();
            refresh();
            return;
        }

        if (selected instanceof Line) {
            Line line = (Line) selected;

            DrawingFrame.LineEditData data = frame.openLineEditDialog(line);
            if (data == null) return;

            line.getStartPoint().setX(data.x1);
            line.getStartPoint().setY(data.y1);
            line.getEndPoint().setX(data.x2);
            line.getEndPoint().setY(data.y2);
            line.setColor(data.outer);

            clearSelection();
            refresh();
            return;
        }

        if (selected instanceof Rectangle) {
            Rectangle rect = (Rectangle) selected;

            DrawingFrame.RectangleEditData data = frame.openRectangleEditDialog(rect);
            if (data == null) return;

            rect.setPoint(new Point(data.x, data.y));
            rect.setWidth(data.width);
            rect.setHeight(data.height);
            rect.setColor(data.outer);
            rect.setInnerColor(data.inner);

            clearSelection();
            refresh();
        }
        
    }
}
