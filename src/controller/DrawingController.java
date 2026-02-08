package controller;

import java.awt.Color;
import java.util.Stack;
import command.Command;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import Geometry.Circle;
import Geometry.Donut;
import Geometry.Line;
import Geometry.Point;
import Geometry.Rectangle;
import Geometry.Shape;
import Geometry.DlgCircle;
import Geometry.DlgDonutDraw;
import Geometry.DlgHexagon;
import Geometry.DlgLine;
import Geometry.DlgRectangle;
import Geometry.DLGPoint;

import command.UpdateCircleCmd;
import command.UpdateDonutCmd;
import command.UpdateLineCmd;
import command.UpdatePointCmd;
import command.UpdateRectangleCmd;

import model.DrawingModel;
import view.DrawingFrame;
import view.DrawingView;

public class DrawingController {

    private final DrawingModel model;
    private final DrawingFrame frame;
    private Stack<Command> undoStack = new Stack<>();
    private Stack<Command> redoStack = new Stack<>();

    private static final Color DEFAULT_FILL_OUTER = Color.BLACK;
    private static final Color DEFAULT_FILL_INNER = Color.WHITE;

    private Color globalOuterColor = DEFAULT_FILL_OUTER;
    private Color globalInnerColor = DEFAULT_FILL_INNER;

    private Color fillOuterColor = DEFAULT_FILL_OUTER;
    private Color fillInnerColor = DEFAULT_FILL_INNER;

    private Point startPoint;
    private int rectangleWidth;
    private int rectangleHeight;
    private int circleRadius;
    private int hexagonRadius;
    private int donutOuterRadius;
    private int donutInnerRadius;

    public DrawingController(DrawingModel model, DrawingFrame frame) {
        this.model = model;
        this.frame = frame;
        this.model.addPropertyChangeListener(frame);

        initDefaultUIState();
        initListeners();
        initMouseForwarding();
        
    }

    private void updateUndoRedoState() {
        frame.getBtnUndo().setEnabled(!undoStack.isEmpty());
        frame.getBtnRedo().setEnabled(!redoStack.isEmpty());
    }

    private void setTool(String tool) {
        frame.setCurrentTool(tool);
    }

    private void refresh() {
        frame.getView().repaint();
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
        });

        frame.getTglbtnLine().addActionListener(e -> {
            if (!frame.getTglbtnLine().isSelected()) return;
            setTool("Line");
            startPoint = null;
        });

        frame.getTglbtnRectangle().addActionListener(e -> {
            if (!frame.getTglbtnRectangle().isSelected()) return;

            DlgRectangle dlg = new DlgRectangle();

            dlg.getBtnOuterColor().setEnabled(true);
            dlg.getBtnInnerColor().setEnabled(true);
            dlg.getBtnOuterColor().setBackground(globalOuterColor);
            dlg.getBtnInnerColor().setBackground(globalInnerColor);

            dlg.getTxtX().setEnabled(false);
            dlg.getTxtY().setEnabled(false);

            dlg.setVisible(true);

            if (!dlg.isConfirm()) {
                frame.getTglbtnRectangle().setSelected(false);
                return;
            }

            try {
                int w = Integer.parseInt(dlg.getTxtWidth().getText().trim());
                int h = Integer.parseInt(dlg.getTxtHeight().getText().trim());
                if (w <= 0 || h <= 0) throw new NumberFormatException();

                rectangleWidth = w;
                rectangleHeight = h;

                fillOuterColor = dlg.getBtnOuterColor().getBackground();
                fillInnerColor = dlg.getBtnInnerColor().getBackground();

                setTool("Rectangle");
                startPoint = null;

            } catch (NumberFormatException ex) {
                frame.warning("Width and height must be positive integers.");
                frame.getTglbtnRectangle().setSelected(false);
            }
        });

        frame.getTglbtnCircle().addActionListener(e -> {
            if (!frame.getTglbtnCircle().isSelected()) return;

            DlgCircle dlg = new DlgCircle();

            dlg.getBtnOuterColor().setEnabled(true);
            dlg.getBtnInnerColor().setEnabled(true);
            dlg.getBtnOuterColor().setBackground(globalOuterColor);
            dlg.getBtnInnerColor().setBackground(globalInnerColor);

            dlg.getTxtX().setEnabled(false);
            dlg.getTxtY().setEnabled(false);

            dlg.setVisible(true);

            if (!dlg.isConfirm()) {
                frame.getTglbtnCircle().setSelected(false);
                return;
            }

            try {
                int r = Integer.parseInt(dlg.getTxtRadius().getText().trim());
                if (r <= 0) throw new NumberFormatException();

                circleRadius = r;
                fillOuterColor = dlg.getBtnOuterColor().getBackground();
                fillInnerColor = dlg.getBtnInnerColor().getBackground();

                setTool("Circle");
                startPoint = null;

            } catch (NumberFormatException ex) {
                frame.warning("Radius must be a positive integer.");
                frame.getTglbtnCircle().setSelected(false);
            }
        });

        frame.getTglbtnDonut().addActionListener(e -> {
            if (!frame.getTglbtnDonut().isSelected()) return;

            DlgDonutDraw dlg = new DlgDonutDraw();

            dlg.getBtnOuterColor().setEnabled(true);
            dlg.getBtnInnerColor().setEnabled(true);
            dlg.getBtnOuterColor().setBackground(globalOuterColor);
            dlg.getBtnInnerColor().setBackground(globalInnerColor);

            dlg.getTxtX().setEnabled(false);
            dlg.getTxtY().setEnabled(false);

            dlg.setVisible(true);

            if (!dlg.isConfirm()) {
                frame.getTglbtnDonut().setSelected(false);
                return;
            }

            try {
                int inner = Integer.parseInt(dlg.getTxtInner().getText().trim());
                int outer = Integer.parseInt(dlg.getTxtOuter().getText().trim());

                if (inner <= 0 || outer <= inner) throw new NumberFormatException();

                donutInnerRadius = inner;
                donutOuterRadius = outer;

                fillOuterColor = dlg.getBtnOuterColor().getBackground();
                fillInnerColor = dlg.getBtnInnerColor().getBackground();

                setTool("Donut");
                startPoint = null;

            } catch (NumberFormatException ex) {
                frame.warning("Inner radius must be > 0 and outer must be > inner.");
                frame.getTglbtnDonut().setSelected(false);
            }
        });

        frame.getTglbtnHexagon().addActionListener(e -> {
            if (!frame.getTglbtnHexagon().isSelected()) return;

            DlgHexagon dlg = new DlgHexagon();

            dlg.getBtnOuterColor().setBackground(globalOuterColor);
            dlg.getBtnInnerColor().setBackground(globalInnerColor);

            dlg.getTxtX().setEnabled(false);
            dlg.getTxtY().setEnabled(false);

            dlg.setVisible(true);

            if (!dlg.isConfirm()) {
                frame.getTglbtnHexagon().setSelected(false);
                return;
            }

            try {
                int r = Integer.parseInt(dlg.getTxtRadius().getText().trim());
                if (r <= 0) throw new NumberFormatException();

                hexagonRadius = r;
                fillOuterColor = dlg.getBtnOuterColor().getBackground();
                fillInnerColor = dlg.getBtnInnerColor().getBackground();

                setTool("Hexagon");
                startPoint = null;

            } catch (NumberFormatException ex) {
                frame.warning("Radius must be > 0.");
                frame.getTglbtnHexagon().setSelected(false);
            }
        });

        frame.getTglbtnSelect().addActionListener(e -> {
            if (!frame.getTglbtnSelect().isSelected()) return;
            setTool("Select");
            startPoint = null;
        });

        frame.getBtnOuterColor().addActionListener(e -> {
            Color chosen = javax.swing.JColorChooser.showDialog(frame, "Choose outer color", globalOuterColor);
            if (chosen != null) {
                globalOuterColor = chosen;
                frame.getBtnOuterColor().setBackground(chosen);
            }
        });

        frame.getBtnInnerColor().addActionListener(e -> {
            Color chosen = javax.swing.JColorChooser.showDialog(frame, "Choose inner color", globalInnerColor);
            if (chosen != null) {
                globalInnerColor = chosen;
                frame.getBtnInnerColor().setBackground(chosen);
            }
        });
        
        frame.getBtnUndo().addActionListener(e -> undo());
        frame.getBtnRedo().addActionListener(e -> redo());

        frame.getBtnToFront().addActionListener(e -> toFront());
        frame.getBtnToBack().addActionListener(e -> toBack());
        frame.getBtnBringToFront().addActionListener(e -> bringToFront());
        frame.getBtnBringToBack().addActionListener(e -> bringToBack());

        frame.getBtnDelete().addActionListener(e -> deleteSelectedShape());
        frame.getBtnModify().addActionListener(e -> modifySelectedShape());

    }

    public void handleMouseClick(MouseEvent e) {

        String tool = frame.getCurrentTool();

        if (tool == null) {
            frame.warning("Please select tool.");
            return;
        }

        if (tool.equals("Select")) {
            selectShape(e.getX(), e.getY());
            return;
        }

        addShape(e.getX(), e.getY());
        refresh();
    }

    private void addShape(int x, int y) {

        Shape shapeToAdd = null;

        switch (frame.getCurrentTool()) {
            case "Point":
                shapeToAdd = new Point(x, y, globalOuterColor);
                break;

            case "Line":
                if (startPoint == null) {
                    startPoint = new Point(x, y);
                    return;
                } else {
                    shapeToAdd = new Line(startPoint, new Point(x, y), globalOuterColor);
                    startPoint = null;
                }
                break;

            case "Rectangle":
                shapeToAdd = new Rectangle(new Point(x, y), rectangleWidth, rectangleHeight, fillOuterColor, fillInnerColor);
                break;

            case "Circle":
                shapeToAdd = new Circle(new Point(x, y), circleRadius, fillOuterColor, fillInnerColor);
                break;

            case "Donut":
                shapeToAdd = new Donut(new Point(x, y), donutOuterRadius, donutInnerRadius, fillOuterColor, fillInnerColor);
                break;

            case "Hexagon":
                shapeToAdd = new Geometry.HexagonAdapter(new Point(x, y), hexagonRadius, fillOuterColor, fillInnerColor);
                break;

            default:
                break;
        }

        if (shapeToAdd != null) {
            command.AddShapeCmd cmd = new command.AddShapeCmd(model, shapeToAdd);
            executeCommand(cmd);
        }
    }

    private void selectShape(int x, int y) {
        Shape hit = null;

        for (int i = model.size() - 1; i >= 0; i--) {
            Shape s = model.get(i);
            if (s.contains(x, y)) {
                hit = s;
                break;
            }
        }

        if (hit != null) {
            command.SelectShapeCmd cmd = new command.SelectShapeCmd(hit, !hit.isSelected());
            executeCommand(cmd);

            if (model.getSelectedCount() > 1) {
                frame.getLogArea().append("Multiple shapes selected. Z-order actions enabled for single selection only.\n");
            }
        } else {
            if (model.getSelectedCount() > 0) {
                java.util.List<Shape> toDeselect = new java.util.ArrayList<>();
                for (Shape s : model.getShapes()) {
                    if (s.isSelected()) toDeselect.add(s);
                }

                for (Shape s : toDeselect) {
                    command.SelectShapeCmd cmd = new command.SelectShapeCmd(s, false);
                    executeCommand(cmd);
                }
                frame.getLogArea().append("Selection cleared\n");
            }
        }

        model.notifyObservers();
        refresh();
    }

    public void deleteSelectedShape() {
        if (frame.confirm("Are you sure?")) {
            for (int i = model.getShapes().size() - 1; i >= 0; i--) {
                Shape s = model.get(i);
                if (s.isSelected()) {
                    command.RemoveShapeCmd cmd = new command.RemoveShapeCmd(model, s);
                    executeCommand(cmd);
                }
            }
        }
    }

    public void modifySelectedShape() {
        Shape selected = model.getSingleSelected();

        if (selected == null) {
            frame.warning("No shape selected for modification.");
            return;
        }

        if (selected instanceof Donut) {
            Donut oldDonut = (Donut) selected;

            DlgDonutDraw dlg = new DlgDonutDraw();
            dlg.getTxtX().setEnabled(true);
            dlg.getTxtY().setEnabled(true);

            dlg.getTxtX().setText(String.valueOf(oldDonut.getCenter().getX()));
            dlg.getTxtY().setText(String.valueOf(oldDonut.getCenter().getY()));
            dlg.getTxtOuter().setText(String.valueOf(oldDonut.getRadius()));
            dlg.getTxtInner().setText(String.valueOf(oldDonut.getInnerRadius()));

            dlg.getBtnOuterColor().setEnabled(true);
            dlg.getBtnInnerColor().setEnabled(true);
            dlg.getBtnOuterColor().setBackground(oldDonut.getColor());
            dlg.getBtnInnerColor().setBackground(oldDonut.getInnerColor());

            dlg.setVisible(true);
            if (dlg.isConfirm()) {
                try {
                    int x = Integer.parseInt(dlg.getTxtX().getText().trim());
                    int y = Integer.parseInt(dlg.getTxtY().getText().trim());
                    int outer = Integer.parseInt(dlg.getTxtOuter().getText().trim());
                    int inner = Integer.parseInt(dlg.getTxtInner().getText().trim());
                    if (inner <= 0 || outer <= inner) throw new NumberFormatException();

                    Donut newState = new Donut(new Point(x, y), outer, inner,
                            dlg.getBtnOuterColor().getBackground(),
                            dlg.getBtnInnerColor().getBackground());
                    newState.setSelected(true);

                    UpdateDonutCmd cmd = new UpdateDonutCmd(oldDonut, newState);
                    executeCommand(cmd);

                } catch (NumberFormatException ex) {
                    frame.warning("Inner radius must be > 0 and outer must be > inner.");
                }
            }
        }

        else if (selected instanceof Circle) {
            Circle oldCircle = (Circle) selected;

            DlgCircle dlg = new DlgCircle();
            dlg.getTxtX().setEnabled(true);
            dlg.getTxtY().setEnabled(true);

            dlg.getTxtX().setText(String.valueOf(oldCircle.getCenter().getX()));
            dlg.getTxtY().setText(String.valueOf(oldCircle.getCenter().getY()));
            dlg.getTxtRadius().setText(String.valueOf(oldCircle.getRadius()));

            dlg.getBtnOuterColor().setEnabled(true);
            dlg.getBtnInnerColor().setEnabled(true);
            dlg.getBtnOuterColor().setBackground(oldCircle.getColor());
            dlg.getBtnInnerColor().setBackground(oldCircle.getInnerColor());

            dlg.setVisible(true);
            if (dlg.isConfirm()) {
                try {
                    int x = Integer.parseInt(dlg.getTxtX().getText().trim());
                    int y = Integer.parseInt(dlg.getTxtY().getText().trim());
                    int r = Integer.parseInt(dlg.getTxtRadius().getText().trim());
                    if (r <= 0) throw new NumberFormatException();

                    Circle newState = new Circle(new Point(x, y), r,
                            dlg.getBtnOuterColor().getBackground(),
                            dlg.getBtnInnerColor().getBackground());
                    newState.setSelected(true);

                    UpdateCircleCmd cmd = new UpdateCircleCmd(oldCircle, newState);
                    executeCommand(cmd);

                } catch (NumberFormatException ex) {
                    frame.warning("All values must be valid, radius > 0.");
                }
            }
        }
        
        else if (selected instanceof Point) {
            Point oldPoint = (Point) selected;

            DLGPoint dlg = new DLGPoint();
            dlg.getTxtX().setText(String.valueOf(oldPoint.getX()));
            dlg.getTxtY().setText(String.valueOf(oldPoint.getY()));
            dlg.getBtnOuterColor().setBackground(oldPoint.getColor());

            dlg.setVisible(true);
            if (dlg.isConfirm()) {
                try {
                    int x = Integer.parseInt(dlg.getTxtX().getText().trim());
                    int y = Integer.parseInt(dlg.getTxtY().getText().trim());

                    Point newState = new Point(x, y, dlg.getBtnOuterColor().getBackground());
                    newState.setSelected(true);

                    UpdatePointCmd cmd = new UpdatePointCmd(oldPoint, newState);
                    executeCommand(cmd);

                } catch (NumberFormatException ex) {
                    frame.warning("Coordinates must be valid integers.");
                }
            }
        }

        else if (selected instanceof Line) {
            Line oldLine = (Line) selected;

            DlgLine dlg = new DlgLine();
            dlg.getTxtX1().setText(String.valueOf(oldLine.getStartPoint().getX()));
            dlg.getTxtY1().setText(String.valueOf(oldLine.getStartPoint().getY()));
            dlg.getTxtX2().setText(String.valueOf(oldLine.getEndPoint().getX()));
            dlg.getTxtY2().setText(String.valueOf(oldLine.getEndPoint().getY()));
            dlg.getBtnOuterColor().setBackground(oldLine.getColor());

            dlg.setVisible(true);
            if (dlg.isConfirm()) {
                try {
                    int x1 = Integer.parseInt(dlg.getTxtX1().getText().trim());
                    int y1 = Integer.parseInt(dlg.getTxtY1().getText().trim());
                    int x2 = Integer.parseInt(dlg.getTxtX2().getText().trim());
                    int y2 = Integer.parseInt(dlg.getTxtY2().getText().trim());

                    Line newState = new Line(new Point(x1, y1), new Point(x2, y2),
                            dlg.getBtnOuterColor().getBackground());
                    newState.setSelected(true);

                    UpdateLineCmd cmd = new UpdateLineCmd(oldLine, newState);
                    executeCommand(cmd);

                } catch (NumberFormatException ex) {
                    frame.warning("Coordinates must be valid integers.");
                }
            }
        }

        else if (selected instanceof Rectangle) {
            Rectangle oldRect = (Rectangle) selected;

            DlgRectangle dlg = new DlgRectangle();
            dlg.getTxtX().setEnabled(true);
            dlg.getTxtY().setEnabled(true);

            dlg.getTxtX().setText(String.valueOf(oldRect.getPoint().getX()));
            dlg.getTxtY().setText(String.valueOf(oldRect.getPoint().getY()));
            dlg.getTxtWidth().setText(String.valueOf(oldRect.getWidth()));
            dlg.getTxtHeight().setText(String.valueOf(oldRect.getHeight()));

            dlg.getBtnOuterColor().setEnabled(true);
            dlg.getBtnInnerColor().setEnabled(true);
            dlg.getBtnOuterColor().setBackground(oldRect.getColor());
            dlg.getBtnInnerColor().setBackground(oldRect.getInnerColor());

            dlg.setVisible(true);
            if (dlg.isConfirm()) {
                try {
                    int x = Integer.parseInt(dlg.getTxtX().getText().trim());
                    int y = Integer.parseInt(dlg.getTxtY().getText().trim());
                    int w = Integer.parseInt(dlg.getTxtWidth().getText().trim());
                    int h = Integer.parseInt(dlg.getTxtHeight().getText().trim());
                    if (w <= 0 || h <= 0) throw new NumberFormatException();

                    Rectangle newState = new Rectangle(new Point(x, y), w, h,
                            dlg.getBtnOuterColor().getBackground(),
                            dlg.getBtnInnerColor().getBackground());
                    newState.setSelected(true);

                    UpdateRectangleCmd cmd = new UpdateRectangleCmd(oldRect, newState);
                    executeCommand(cmd);

                } catch (NumberFormatException ex) {
                    frame.warning("Width/height must be > 0 and all values valid.");
                }
            }
        }


        else if (selected instanceof Geometry.HexagonAdapter) {
            Geometry.HexagonAdapter oldHex = (Geometry.HexagonAdapter) selected;

            DlgHexagon dlg = new DlgHexagon();
            dlg.getTxtX().setEnabled(true);
            dlg.getTxtY().setEnabled(true);

            dlg.getTxtX().setText(String.valueOf(oldHex.getX()));
            dlg.getTxtY().setText(String.valueOf(oldHex.getY()));
            dlg.getTxtRadius().setText(String.valueOf(oldHex.getRadius()));

            dlg.getBtnOuterColor().setBackground(oldHex.getColor());
            dlg.getBtnInnerColor().setBackground(oldHex.getInnerColor());

            dlg.setVisible(true);
            if (dlg.isConfirm()) {
                try {
                    int x = Integer.parseInt(dlg.getTxtX().getText().trim());
                    int y = Integer.parseInt(dlg.getTxtY().getText().trim());
                    int r = Integer.parseInt(dlg.getTxtRadius().getText().trim());
                    if (r <= 0) throw new NumberFormatException();

                    Geometry.HexagonAdapter newState = new Geometry.HexagonAdapter(new Point(x, y), r,
                            dlg.getBtnOuterColor().getBackground(),
                            dlg.getBtnInnerColor().getBackground());
                    newState.setSelected(true);

                    command.UpdateHexagonCmd cmd = new command.UpdateHexagonCmd(oldHex, newState);
                    executeCommand(cmd);

                } catch (NumberFormatException ex) {
                    frame.warning("Radius must be > 0 and values must be valid integers.");
                }
            }
        }

        refresh();
    }

    private void executeCommand(Command cmd) {
        cmd.execute();
        undoStack.push(cmd);
        redoStack.clear();

        frame.getLogArea().append("Executed: " + cmd.toString() + "\n");
        frame.getLogArea().setCaretPosition(frame.getLogArea().getDocument().getLength());

        model.notifyObservers();
        updateUndoRedoState();
        refresh();
    }

    public void undo() {
        if (!undoStack.isEmpty()) {
            command.Command cmd = undoStack.pop();
            cmd.unexecute();
            redoStack.push(cmd);

            frame.getLogArea().append("Undo: " + cmd.toString() + "\n");
            frame.getLogArea().setCaretPosition(frame.getLogArea().getDocument().getLength());

            model.notifyObservers();
            updateUndoRedoState();
            refresh();
        }
    }

    public void redo() {
        if (!redoStack.isEmpty()) {
            command.Command cmd = redoStack.pop();
            cmd.execute();
            undoStack.push(cmd);

            frame.getLogArea().append("Redo: " + cmd.toString() + "\n");
            frame.getLogArea().setCaretPosition(frame.getLogArea().getDocument().getLength());

            model.notifyObservers();
            updateUndoRedoState();
            refresh();
        }
    }

    public void toFront() {
        Shape selected = model.getSingleSelected();
        if (selected != null) {
            executeCommand(new command.ToFrontCmd(model, selected));
        }
    }

    public void toBack() {
        Shape selected = model.getSingleSelected();
        if (selected != null) {
            executeCommand(new command.ToBackCmd(model, selected));
        }
    }

    public void bringToFront() {
        Shape selected = model.getSingleSelected();
        if (selected != null) {
            executeCommand(new command.BringToFrontCmd(model, selected));
        }
    }

    public void bringToBack() {
        Shape selected = model.getSingleSelected();
        if (selected != null) {
            executeCommand(new command.BringToBackCmd(model, selected));
        }
    }
}
