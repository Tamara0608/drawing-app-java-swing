package controller;

import java.awt.Color;
import java.util.List;
import java.util.Stack;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

import command.AddShapeCmd;
import command.Command;
import command.RemoveShapeCmd;
import command.SelectShapeCmd;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;

import Geometry.Circle;
import Geometry.Donut;
import Geometry.HexagonAdapter;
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
import command.UpdateHexagonCmd;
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
			if (!frame.getTglbtnPoint().isSelected())
				return;
			setTool("Point");
			startPoint = null;
		});

		frame.getTglbtnLine().addActionListener(e -> {
			if (!frame.getTglbtnLine().isSelected())
				return;
			setTool("Line");
			startPoint = null;
		});

		frame.getTglbtnRectangle().addActionListener(e -> {
			if (!frame.getTglbtnRectangle().isSelected())
				return;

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
				if (w <= 0 || h <= 0)
					throw new NumberFormatException();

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
			if (!frame.getTglbtnCircle().isSelected())
				return;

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
				if (r <= 0)
					throw new NumberFormatException();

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
			if (!frame.getTglbtnDonut().isSelected())
				return;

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

				if (inner <= 0 || outer <= inner)
					throw new NumberFormatException();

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
			if (!frame.getTglbtnHexagon().isSelected())
				return;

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
				if (r <= 0)
					throw new NumberFormatException();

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
			if (!frame.getTglbtnSelect().isSelected())
				return;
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
			shapeToAdd = new Rectangle(new Point(x, y), rectangleWidth, rectangleHeight, fillOuterColor,
					fillInnerColor);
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
				frame.getLogArea()
						.append("Multiple shapes selected. Z-order actions enabled for single selection only.\n");
			}
		} else {
			if (model.getSelectedCount() > 0) {
				java.util.List<Shape> toDeselect = new java.util.ArrayList<>();
				for (Shape s : model.getShapes()) {
					if (s.isSelected())
						toDeselect.add(s);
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
					if (inner <= 0 || outer <= inner)
						throw new NumberFormatException();

					Donut newState = new Donut(new Point(x, y), outer, inner, dlg.getBtnOuterColor().getBackground(),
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
					if (r <= 0)
						throw new NumberFormatException();

					Circle newState = new Circle(new Point(x, y), r, dlg.getBtnOuterColor().getBackground(),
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
					if (w <= 0 || h <= 0)
						throw new NumberFormatException();

					Rectangle newState = new Rectangle(new Point(x, y), w, h, dlg.getBtnOuterColor().getBackground(),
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
					if (r <= 0)
						throw new NumberFormatException();

					Geometry.HexagonAdapter newState = new Geometry.HexagonAdapter(new Point(x, y), r,
							dlg.getBtnOuterColor().getBackground(), dlg.getBtnInnerColor().getBackground());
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

	public void saveLog() {
		javax.swing.JFileChooser jfc = new javax.swing.JFileChooser();
		jfc.setDialogTitle("Save Activity Log");
		if (jfc.showSaveDialog(null) == javax.swing.JFileChooser.APPROVE_OPTION) {
			java.io.File file = jfc.getSelectedFile();

			if (!file.getName().toLowerCase().endsWith(".txt")) {
				file = new java.io.File(file.getAbsolutePath() + ".txt");
			}

			try {
				String logContent = frame.getLogArea().getText();
				java.util.List<String> lines = java.util.Arrays.asList(logContent.split("\n"));

				strategy.Saver saver = new strategy.Saver(new strategy.LogTextSaveStrategy());
				saver.save(file, lines);

				System.out.println("Log saved successfully!");
			} catch (Exception e) {
				frame.warning("Error while saving log: " + e.getMessage());
			}
		}
	}

	public void loadLog() {
		javax.swing.JFileChooser fc = new javax.swing.JFileChooser();
		if (fc.showOpenDialog(frame) != javax.swing.JFileChooser.APPROVE_OPTION)
			return;

		try {
			java.io.File file = fc.getSelectedFile();

			strategy.Loader<java.util.List<String>> logLoader = new strategy.Loader<>(
					new strategy.LogTextLoadStrategy());
			java.util.List<String> lines = logLoader.load(file);

			model.getShapes().clear();
			undoStack.clear();
			redoStack.clear();
			frame.getLogArea().setText("");
			frame.getView().repaint();

			for (int i = 0; i < lines.size(); i++) {
				String line = lines.get(i).trim();
				if (line.isEmpty())
					continue;

				Object[] options = { "Next", "Stop Replay" };
				int choice = javax.swing.JOptionPane.showOptionDialog(frame,
						"Korak " + (i + 1) + " od " + lines.size() + ":\n" + line, "Log Replay",
						javax.swing.JOptionPane.DEFAULT_OPTION, javax.swing.JOptionPane.INFORMATION_MESSAGE, null,
						options, options[0]);

				if (choice != 0)
					break;

				executeLogLine(line);
				if (!line.startsWith("Undo:") && !line.startsWith("Redo:")) {
					frame.getLogArea().append(line + "\n");
				}
				frame.getView().revalidate();
				frame.getView().paintImmediately(0, 0, frame.getView().getWidth(), frame.getView().getHeight());
			}

			javax.swing.JOptionPane.showMessageDialog(frame, "Replay završen!");
			
			setTool("Select");
			frame.getTglbtnSelect().setSelected(true);
			startPoint = null;

		} catch (Exception ex) {
			ex.printStackTrace();
			frame.warning("Greška pri učitavanju loga: " + ex.getMessage());
		}
	}

	private void executeLogLine(String raw) {
		if (raw == null)
			return;
		String line = raw.trim();
		if (line.isEmpty())
			return;

		if (line.startsWith("Undo:")) {
			undo();
			return;
		}
		if (line.startsWith("Redo:")) {
			redo();
			return;
		}

		line = line.replaceFirst("^Executed:\\s*", "");

		String[] parts = line.split("\\s*\\|\\s*");
		if (parts.length < 3)
			return;

		String operation = parts[0].startsWith("OP:") ? parts[0].substring(3).trim() : "";
		String type = parts[1].startsWith("TYPE:") ? parts[1].substring(5).trim() : "";

		String id = parts[2].startsWith("ID:") ? parts[2].substring(3).trim() : null;

		Command cmd = null;

		java.util.function.Function<String, String> stripPrefix = (pfx) -> {
			for (String p : parts) {
				if (p.startsWith(pfx))
					return p.substring(pfx.length()).trim();
			}
			return null;
		};

		java.util.function.Function<String, Shape> findById = (searchId) -> {
			if (searchId == null)
				return null;
			for (Shape s : model.getShapes()) {
				if (command.LogFmt.id(s).equals(searchId))
					return s;
			}
			return null;
		};

		if ("ADD".equals(operation)) {
			String data = stripPrefix.apply("DATA:");
			Shape s = createShapeFromLog(type, data);
			if (s != null)
				cmd = new AddShapeCmd(model, s);
		}

		else if ("SELECT".equals(operation)) {
			Shape found = findById.apply(id);
			if (found != null) {
				String selectedStr = stripPrefix.apply("SELECTED:");
				boolean sel = "true".equalsIgnoreCase(selectedStr);
				cmd = new SelectShapeCmd(found, sel);
			}
		}

		else if ("REMOVE".equals(operation)) {
			String data = stripPrefix.apply("DATA:");
			Shape logShape = createShapeFromLog(type, data);
			Shape found = findShapeInModel(logShape);
			if (found == null)
				found = findById.apply(id); // fallback
			if (found != null)
				cmd = new RemoveShapeCmd(model, found);
		}

		else if ("TO_FRONT".equals(operation)) {
			Shape found = findById.apply(id);
			if (found == null) {
				String data = stripPrefix.apply("DATA:");
				Shape s = createShapeFromLog(type, data);
				found = findShapeInModel(s);
			}
			if (found != null)
				cmd = new command.ToFrontCmd(model, found);
		} else if ("TO_BACK".equals(operation)) {
			Shape found = findById.apply(id);
			if (found == null) {
				String data = stripPrefix.apply("DATA:");
				Shape s = createShapeFromLog(type, data);
				found = findShapeInModel(s);
			}
			if (found != null)
				cmd = new command.ToBackCmd(model, found);
		} else if ("BRING_TO_FRONT".equals(operation)) {
			Shape found = findById.apply(id);
			if (found == null) {
				String data = stripPrefix.apply("DATA:");
				Shape s = createShapeFromLog(type, data);
				found = findShapeInModel(s);
			}
			if (found != null)
				cmd = new command.BringToFrontCmd(model, found);
		} else if ("BRING_TO_BACK".equals(operation)) {
			Shape found = findById.apply(id);
			if (found == null) {
				String data = stripPrefix.apply("DATA:");
				Shape s = createShapeFromLog(type, data);
				found = findShapeInModel(s);
			}
			if (found != null)
				cmd = new command.BringToBackCmd(model, found);
		}

		else if ("UPDATE".equals(operation)) {
			String oldData = stripPrefix.apply("OLD_DATA:");
			String newData = stripPrefix.apply("NEW_DATA:");
			if (oldData != null && newData != null) {
				Shape oldState = createShapeFromLog(type, oldData);
				Shape found = findShapeInModel(oldState);
				if (found == null)
					found = findById.apply(id); // fallback
				Shape newState = createShapeFromLog(type, newData);

				if (found != null && newState != null) {
					newState.setSelected(found.isSelected()); // ili true
				}

				if (found != null && newState != null) {
					if ("POINT".equals(type))
						cmd = new UpdatePointCmd((Point) found, (Point) newState);
					else if ("LINE".equals(type))
						cmd = new UpdateLineCmd((Line) found, (Line) newState);
					else if ("RECT".equals(type))
						cmd = new UpdateRectangleCmd((Rectangle) found, (Rectangle) newState);
					else if ("CIRCLE".equals(type))
						cmd = new UpdateCircleCmd((Circle) found, (Circle) newState);
					else if ("DONUT".equals(type))
						cmd = new UpdateDonutCmd((Donut) found, (Donut) newState);
					else if ("HEXAGON".equals(type))
						cmd = new UpdateHexagonCmd((HexagonAdapter) found, (HexagonAdapter) newState);
				}
			}
		}

		if (cmd != null) {
			cmd.execute();
			undoStack.push(cmd);
			redoStack.clear();

			model.notifyObservers();
			updateUndoRedoState();
			frame.getView().repaint();
			frame.getView().paintImmediately(0, 0, frame.getView().getWidth(), frame.getView().getHeight());
		}
	}

	private Geometry.Shape findShapeInModel(Geometry.Shape search) {
		for (Geometry.Shape s : model.getShapes()) {

			if (command.LogFmt.id(s).equals(command.LogFmt.id(search))) {
				return s;
			}
		}
		return null;
	}

	private Shape createShapeFromLog(String type, String data) {
		if (type.equals("POINT")) {
			return new Geometry.Point(Integer.parseInt(getLogVal(data, "x")), Integer.parseInt(getLogVal(data, "y")),
					java.awt.Color.decode(getLogVal(data, "edge")));
		} else if (type.equals("LINE")) {
			return new Geometry.Line(
					new Geometry.Point(Integer.parseInt(getLogVal(data, "x1")),
							Integer.parseInt(getLogVal(data, "y1"))),
					new Geometry.Point(Integer.parseInt(getLogVal(data, "x2")),
							Integer.parseInt(getLogVal(data, "y2"))),
					java.awt.Color.decode(getLogVal(data, "edge")));
		} else if (type.equals("RECT")) {
			Geometry.Rectangle r = new Geometry.Rectangle(
					new Geometry.Point(Integer.parseInt(getLogVal(data, "x")), Integer.parseInt(getLogVal(data, "y"))),
					Integer.parseInt(getLogVal(data, "w")), Integer.parseInt(getLogVal(data, "h")));
			r.setColor(java.awt.Color.decode(getLogVal(data, "edge")));
			r.setInnerColor(java.awt.Color.decode(getLogVal(data, "fill")));
			return r;
		} else if (type.equals("CIRCLE")) {
			return new Geometry.Circle(
					new Geometry.Point(Integer.parseInt(getLogVal(data, "cx")),
							Integer.parseInt(getLogVal(data, "cy"))),
					Integer.parseInt(getLogVal(data, "r")), java.awt.Color.decode(getLogVal(data, "edge")),
					java.awt.Color.decode(getLogVal(data, "fill")));
		} else if (type.equals("DONUT")) {
			return new Geometry.Donut(
					new Geometry.Point(Integer.parseInt(getLogVal(data, "cx")),
							Integer.parseInt(getLogVal(data, "cy"))),
					Integer.parseInt(getLogVal(data, "r")), Integer.parseInt(getLogVal(data, "ir")),
					java.awt.Color.decode(getLogVal(data, "edge")), java.awt.Color.decode(getLogVal(data, "fill")));
		} else if (type.equals("HEXAGON")) {
			return new Geometry.HexagonAdapter(
					new Geometry.Point(Integer.parseInt(getLogVal(data, "cx")),
							Integer.parseInt(getLogVal(data, "cy"))),
					Integer.parseInt(getLogVal(data, "r")), java.awt.Color.decode(getLogVal(data, "edge")),
					java.awt.Color.decode(getLogVal(data, "fill")));
		}
		return null;
	}

	private String getLogVal(String data, String key) {
		for (String pair : data.split(",")) {
			String[] kv = pair.split(":");
			if (kv.length == 2 && kv[0].trim().equals(key))
				return kv[1].trim();
		}
		return "0";
	}

	public void saveDrawing() {
		javax.swing.JFileChooser jfc = new javax.swing.JFileChooser();
		jfc.setDialogTitle("Save Drawing");
		if (jfc.showSaveDialog(null) == javax.swing.JFileChooser.APPROVE_OPTION) {
			java.io.File file = jfc.getSelectedFile();
			if (!file.getName().toLowerCase().endsWith(".bin")) {
				file = new java.io.File(file.getAbsolutePath() + ".bin");
			}
			try {
				strategy.Saver saver = new strategy.Saver(new strategy.DrawingBinarySaveStrategy());
				saver.save(file, model.getShapes());
				javax.swing.JOptionPane.showMessageDialog(frame, "Drawing saved!");
			} catch (Exception e) {
				frame.warning("Error while saving drawing!");
			}
		}
	}

	public void loadDrawing() {
		javax.swing.JFileChooser jfc = new javax.swing.JFileChooser();
		if (jfc.showOpenDialog(null) == javax.swing.JFileChooser.APPROVE_OPTION) {
			try {
				strategy.Loader<java.util.List<Geometry.Shape>> loader = new strategy.Loader<>(
						new strategy.DrawingBinaryLoadStrategy());
				java.util.List<Geometry.Shape> loadedShapes = loader.load(jfc.getSelectedFile());

				model.getShapes().clear();
				model.getShapes().addAll(loadedShapes);

				undoStack.clear();
				redoStack.clear();

				frame.getLogArea().append("Drawing loaded from binary file.\n");

				model.notifyObservers();
				updateUndoRedoState();
				refresh();

			} catch (Exception e) {
				frame.warning("Error while loading drawing!");
			}

		}
	}
}