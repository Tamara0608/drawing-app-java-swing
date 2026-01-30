package controller;

import java.awt.Color;
import java.awt.Dimension;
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
    private int hexagonRadius;
    private int donutOuterRadius;
    private int donutInnerRadius;

    public DrawingController(DrawingModel model, DrawingFrame frame) {
        this.model = model;
        this.frame = frame;

        initDefaultUIState();
        initListeners();
        initMouseForwarding();
        updateState();
    }
    private void updateState() {
        boolean hasSel = (model.getSelectedShape() != null);
        
        frame.getBtnModify().setEnabled(hasSel);
        frame.getBtnDelete().setEnabled(hasSel);
        frame.getBtnToFront().setEnabled(hasSel);
        frame.getBtnToBack().setEnabled(hasSel);
        frame.getBtnBringToFront().setEnabled(hasSel);
        frame.getBtnBringToBack().setEnabled(hasSel);
       
        frame.getBtnUndo().setEnabled(!undoStack.isEmpty());
        frame.getBtnRedo().setEnabled(!redoStack.isEmpty());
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
        
        frame.getTglbtnHexagon().addActionListener(e -> {
            if (!frame.getTglbtnHexagon().isSelected()) return;

            DrawingFrame.HexagonData data = frame.openHexagonDialog(globalOuterColor, globalInnerColor);

            if (data == null) {
                frame.getTglbtnHexagon().setSelected(false);
                return;
            }

       
            this.hexagonRadius = data.radius;
            this.fillOuterColor = data.outer;
            this.fillInnerColor = data.inner;

            setTool("Hexagon");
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
 
        frame.getBtnUndo().addActionListener(e -> undo());
        frame.getBtnRedo().addActionListener(e -> redo());
        frame.getBtnToBack().addActionListener(e -> toBack());
        frame.getBtnToFront().addActionListener(e -> toFront());
        frame.getBtnBringToBack().addActionListener(e -> bringToBack());
        frame.getBtnBringToFront().addActionListener(e -> bringToFront());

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
                shapeToAdd = new Rectangle(new Point(x, y), rectangleWidth, rectangleHeight,
                        fillOuterColor, fillInnerColor);
                break;

            case "Circle":
                shapeToAdd = new Circle(new Point(x, y), circleRadius, fillOuterColor, fillInnerColor);
                break;

            case "Donut":
                shapeToAdd = new Donut(new Point(x, y), donutOuterRadius, donutInnerRadius,
                        fillOuterColor, fillInnerColor);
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
    	Shape shapeToSelect = null;
        for (int i = model.size() - 1; i >= 0; i--) {
            if (model.get(i).contains(x, y)) { shapeToSelect = model.get(i); break; }
        }
        
        if (shapeToSelect == null) {
            for (int i = 0; i < model.size(); i++) model.get(i).setSelected(false);
            model.setSelectedShape(null);
            frame.getLogArea().append("Deselected all shapes\n");
        } else {
            boolean shouldBeSel = !shapeToSelect.isSelected();
            shapeToSelect.setSelected(shouldBeSel);
            if (shouldBeSel) {
                model.setSelectedShape(shapeToSelect);
                frame.getLogArea().append("Selected: " + shapeToSelect.toString() + "\n");
            } else {
                model.setSelectedShape(null);
                frame.getLogArea().append("Deselected: " + shapeToSelect.toString() + "\n");
            }
        }
        updateState(); 
        refresh();
    }

    public void deleteSelectedShape() {
  
    	Shape selected = model.getSelectedShape();
    	
        if (selected == null) {
            frame.warning("No shape selected for deletion.");
            return;
        }

        if (frame.confirm("Are you sure?")) {
            command.RemoveShapeCmd cmd = new command.RemoveShapeCmd(model, selected);
            executeCommand(cmd);
            clearSelection();
            refresh();
        }
    }

    public void modifySelectedShape() {
        Shape selected = model.getSelectedShape();

        if (selected == null) {
            frame.warning("No shape selected for modification.");
            return;
        }

        // DONUT
        if (selected instanceof Donut) {
            Donut oldDonut = (Donut) selected;
            DrawingFrame.DonutEditData data = frame.openDonutEditDialog(oldDonut);
            if (data != null) {
                Donut newState = new Donut(new Point(data.x, data.y), data.outerRadius, data.innerRadius, data.outer, data.inner);
                UpdateDonutCmd cmd = new UpdateDonutCmd(oldDonut, newState);
                executeCommand(cmd);
            }
        } 
        // CIRCLE 
        else if (selected instanceof Circle) {
            Circle oldCircle = (Circle) selected;
            DrawingFrame.CircleEditData data = frame.openCircleEditDialog(oldCircle);
            if (data != null) {
                Circle newState = new Circle(new Point(data.x, data.y), data.radius, data.outer, data.inner);
                UpdateCircleCmd cmd = new UpdateCircleCmd(oldCircle, newState);
                executeCommand(cmd);
            }
        } 
        // POINT
        else if (selected instanceof Point) {
            Point oldPoint = (Point) selected;
            DrawingFrame.PointEditData data = frame.openPointEditDialog(oldPoint);
            if (data != null) {
                Point newState = new Point(data.x, data.y, data.outer);
                UpdatePointCmd cmd = new UpdatePointCmd(oldPoint, newState);
                executeCommand(cmd);
            }
        } 
        // LINE
        else if (selected instanceof Line) {
            Line oldLine = (Line) selected;
            DrawingFrame.LineEditData data = frame.openLineEditDialog(oldLine);
            if (data != null) {
                Line newState = new Line(new Point(data.x1, data.y1), new Point(data.x2, data.y2), data.outer);
                UpdateLineCmd cmd = new UpdateLineCmd(oldLine, newState);
                executeCommand(cmd);
            }
        } 
        // RECTANGLE
        else if (selected instanceof Rectangle) {
            Rectangle oldRect = (Rectangle) selected;
            DrawingFrame.RectangleEditData data = frame.openRectangleEditDialog(oldRect);
            if (data != null) {
                Rectangle newState = new Rectangle(new Point(data.x, data.y), data.width, data.height, data.outer, data.inner);
                UpdateRectangleCmd cmd = new UpdateRectangleCmd(oldRect, newState);
                executeCommand(cmd);
            }
        }
        //HEKSAGON
        else if (selected instanceof Geometry.HexagonAdapter) {
            Geometry.HexagonAdapter oldHex = (Geometry.HexagonAdapter) selected;
            DrawingFrame.HexagonEditData data = frame.openHexagonEditDialog(oldHex);
            if (data != null) {
                Geometry.HexagonAdapter newState = new Geometry.HexagonAdapter(new Point(data.x, data.y), data.radius, data.outer, data.inner);
                command.UpdateHexagonCmd cmd = new command.UpdateHexagonCmd(oldHex, newState);
                executeCommand(cmd);
            }
        }
        clearSelection();
        refresh();
    }
    
    private void executeCommand(Command cmd) {
        cmd.execute();
        undoStack.push(cmd);
        redoStack.clear();
        
        frame.getLogArea().append("Executed: " + cmd.toString() + "\n");
        
        frame.getLogArea().setCaretPosition(frame.getLogArea().getDocument().getLength());
             
        updateState();
        refresh();
    }
    public void undo() {
        if (!undoStack.isEmpty()) {
            command.Command cmd = undoStack.pop();
            cmd.unexecute();
            redoStack.push(cmd);
            
            frame.getLogArea().append("Undo: " + cmd.toString() + "\n");
            frame.getLogArea().setCaretPosition(frame.getLogArea().getDocument().getLength());
            
            updateState();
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
            
            updateState();
            refresh();
        }
    }
    public void toFront() {
        Shape selected = model.getSelectedShape();
        if (selected != null) {
            int index = model.getShapes().indexOf(selected);
            if (index < model.size() - 1) {
                executeCommand(new command.ToFrontCmd(model, selected));
            } else {
                frame.warning("Shape is already at the top.");
            }
        } else {
            frame.warning("Please select a shape first.");
        }
    }

    public void toBack() {
        Shape selected = model.getSelectedShape();
        if (selected != null) {
            int index = model.getShapes().indexOf(selected);
            if (index > 0) {
                executeCommand(new command.ToBackCmd(model, selected));
            } else {
                frame.warning("Shape is already at the bottom.");
            }
        } else {
            frame.warning("Please select a shape first.");
        }
    }

    public void bringToFront() {
        Shape selected = model.getSelectedShape();
        if (selected != null) {
            executeCommand(new command.BringToFrontCmd(model, selected));
        } else {
            frame.warning("Please select a shape first.");
        }
    }

    public void bringToBack() {
        Shape selected = model.getSelectedShape();
        if (selected != null) {
            executeCommand(new command.BringToBackCmd(model, selected));
        } else {
            frame.warning("Please select a shape first.");
        }
    }
   
}
