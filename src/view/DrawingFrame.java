package view;

import java.awt.BorderLayout;


import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JToggleButton;
import javax.swing.JOptionPane;
import javax.swing.border.EmptyBorder;

import Geometry.Circle;
import Geometry.DLGPoint;
import Geometry.DlgCircle;
import Geometry.DlgDonutDraw;
import Geometry.DlgHexagon;
import Geometry.DlgLine;
import Geometry.DlgRectangle;
import Geometry.Donut;
import Geometry.HexagonAdapter;
import Geometry.Line;
import Geometry.Point;
import Geometry.Rectangle;
import Geometry.Shape;
import controller.DrawingController;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

public class DrawingFrame extends JFrame implements PropertyChangeListener {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private String currentTool;
    private JTextArea logArea;

    private DrawingView view;
    private DrawingController controller;

    private final ButtonGroup shapeG = new ButtonGroup();

    private JToggleButton tglbtnPoint;
    private JToggleButton tglbtnLine;
    private JToggleButton tglbtnRectangle;
    private JToggleButton tglbtnCircle;
    private JToggleButton tglbtnDonut;
    private JToggleButton tglbtnSelect;
    private JToggleButton tglbtnHexagon;

    private JButton btnModify;
    private JButton btnDelete;
    private JButton btnUndo;
    private JButton btnRedo;
    private JButton btnInnerColor;
    private JLabel lblInner;
    private JButton btnToFront;
    private JButton btnToBack;
    private JButton btnBringToFront;
    private JButton btnBringToBack;

    private JButton btnOuterColor;
    private JLabel lblOuter;

    public DrawingFrame() {
        setTitle("Tamara Lackovic IT64-2023");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 700, 700);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(new BorderLayout(0, 0));

        initGUI();
        setColorControlsVisible(true);
    }

    public void setController(DrawingController controller) {
        this.controller = controller;
        
        btnUndo.addActionListener(e -> this.controller.undo());
        btnRedo.addActionListener(e -> this.controller.redo());
        btnToFront.addActionListener(e -> this.controller.toFront());
        btnToBack.addActionListener(e -> this.controller.toBack());
        btnBringToFront.addActionListener(e -> this.controller.bringToFront());
        btnBringToBack.addActionListener(e -> this.controller.bringToBack());
        btnDelete.addActionListener(e -> this.controller.deleteSelectedShape());
        btnModify.addActionListener(e -> this.controller.modifySelectedShape());
    }
    private void initGUI() {

        JPanel panelNorth = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
        contentPane.add(panelNorth, BorderLayout.NORTH);

        tglbtnPoint = new JToggleButton("Point");
        shapeG.add(tglbtnPoint);
        panelNorth.add(tglbtnPoint);

        tglbtnLine = new JToggleButton("Line");
        shapeG.add(tglbtnLine);
        panelNorth.add(tglbtnLine);

        tglbtnRectangle = new JToggleButton("Rectangle");
        shapeG.add(tglbtnRectangle);
        panelNorth.add(tglbtnRectangle);

        tglbtnCircle = new JToggleButton("Circle");
        shapeG.add(tglbtnCircle);
        panelNorth.add(tglbtnCircle);

        tglbtnDonut = new JToggleButton("Donut");
        shapeG.add(tglbtnDonut);
        panelNorth.add(tglbtnDonut);
        
        tglbtnHexagon = new JToggleButton("Hexagon"); 
        shapeG.add(tglbtnHexagon);
        panelNorth.add(tglbtnHexagon);

        JPanel combinedSouthPanel = new JPanel(new BorderLayout());
        contentPane.add(combinedSouthPanel, BorderLayout.SOUTH);

        JPanel panelSouth = new JPanel(new BorderLayout());
        combinedSouthPanel.add(panelSouth, BorderLayout.SOUTH); 

        JPanel panelCenterButtons = new JPanel();
        panelSouth.add(panelCenterButtons, BorderLayout.CENTER);

        tglbtnSelect = new JToggleButton("Select");
        shapeG.add(tglbtnSelect);
        panelCenterButtons.add(tglbtnSelect);

        btnModify = new JButton("Modify");
        btnModify.setEnabled(false);
        panelCenterButtons.add(btnModify);

        btnDelete = new JButton("Delete");
        btnDelete.setEnabled(false);
        panelCenterButtons.add(btnDelete);
        
        btnUndo = new JButton("Undo");
        btnUndo.setEnabled(false);
        panelCenterButtons.add(btnUndo);

        btnRedo = new JButton("Redo");
        btnRedo.setEnabled(false);
        panelCenterButtons.add(btnRedo);
        
        btnToBack = new JButton("To Back");
        btnToBack.setEnabled(false);
        panelCenterButtons.add(btnToBack);

        btnToFront = new JButton("To Front");
        btnToFront.setEnabled(false);    
        panelCenterButtons.add(btnToFront);

        btnBringToBack = new JButton("Bring To Back");
        btnBringToBack.setEnabled(false); 
        panelCenterButtons.add(btnBringToBack);

        btnBringToFront = new JButton("Bring To Front");
        btnBringToFront.setEnabled(false);
        panelCenterButtons.add(btnBringToFront);

        JPanel panelInner = new JPanel(new BorderLayout());
        panelSouth.add(panelInner, BorderLayout.WEST);
        lblInner = new JLabel("Inner color");
        panelInner.add(lblInner, BorderLayout.NORTH);
        btnInnerColor = new JButton();
        btnInnerColor.setPreferredSize(new Dimension(40, 20));
        panelInner.add(btnInnerColor, BorderLayout.CENTER);

        JPanel panelOuter = new JPanel(new BorderLayout());
        panelSouth.add(panelOuter, BorderLayout.EAST);
        lblOuter = new JLabel("Outer color");
        panelOuter.add(lblOuter, BorderLayout.NORTH);
        btnOuterColor = new JButton();
        btnOuterColor.setPreferredSize(new Dimension(40, 20));
        panelOuter.add(btnOuterColor, BorderLayout.CENTER);
        
        logArea = new JTextArea();
        logArea.setEditable(false); 
        logArea.setRows(5); 
        JScrollPane scrollPane = new JScrollPane(logArea);
        scrollPane.setPreferredSize(new Dimension(0, 80));
        
        JPanel panelLog = new JPanel(new BorderLayout());
        panelLog.add(new JLabel(" Activity Log:"), BorderLayout.NORTH);
        panelLog.add(scrollPane, BorderLayout.CENTER);

        combinedSouthPanel.add(panelLog, BorderLayout.CENTER);
    }

    public void setColorControlsVisible(boolean visible) {
        lblInner.setVisible(visible);
        btnInnerColor.setVisible(visible);
        lblOuter.setVisible(visible);
        btnOuterColor.setVisible(visible);
        revalidate();
        repaint();
    }

    public void warning(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Warning", JOptionPane.WARNING_MESSAGE);
    }

    public boolean confirm(String msg) {
        return JOptionPane.showConfirmDialog(this, msg, "Confirm",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    public DrawingView getView() { return view; }

    public void setView(DrawingView view) {
        this.view = view;
        contentPane.add(view, BorderLayout.CENTER);
        contentPane.revalidate();
        repaint();
    }

    public String getCurrentTool() { return currentTool; }

    public void setCurrentTool(String currentTool) {
        this.currentTool = currentTool;
    }

    public void clearToolSelection() { shapeG.clearSelection(); }

    public JToggleButton getTglbtnPoint() { return tglbtnPoint; }
    public JToggleButton getTglbtnLine() { return tglbtnLine; }
    public JToggleButton getTglbtnRectangle() { return tglbtnRectangle; }
    public JToggleButton getTglbtnCircle() { return tglbtnCircle; }
    public JToggleButton getTglbtnDonut() { return tglbtnDonut; }
    public JToggleButton getTglbtnSelect() { return tglbtnSelect; }
    public JButton getBtnInnerColor() { return btnInnerColor; }
    public JButton getBtnOuterColor() { return btnOuterColor; }


    public JButton getBtnModify() { return btnModify; }
    public JButton getBtnDelete() { return btnDelete; }

    public static class RectangleData {
        public final int width, height;
        public final Color outer, inner;

        public RectangleData(int width, int height, Color outer, Color inner) {
            this.width = width;
            this.height = height;
            this.outer = outer;
            this.inner = inner;
        }
    }

    public static class CircleData {
        public final int radius;
        public final Color outer, inner;

        public CircleData(int radius, Color outer, Color inner) {
            this.radius = radius;
            this.outer = outer;
            this.inner = inner;
        }
    }

    public static class DonutData {
        public final int outerRadius, innerRadius;
        public final Color outer, inner;

        public DonutData(int outerRadius, int innerRadius, Color outer, Color inner) {
            this.outerRadius = outerRadius;
            this.innerRadius = innerRadius;
            this.outer = outer;
            this.inner = inner;
        }
    }
    
    public static class HexagonData {
        public final int radius;
        public final Color outer, inner;
        public HexagonData(int radius, Color outer, Color inner) {
            this.radius = radius; this.outer = outer; this.inner = inner;
        }
    }

    public static class PointEditData {
        public final int x, y;
        public final Color outer;
        public PointEditData(int x, int y, Color outer) {
            this.x = x; this.y = y; this.outer = outer;
        }
    }

    public static class LineEditData {
        public final int x1, y1, x2, y2;
        public final Color outer;
        public LineEditData(int x1, int y1, int x2, int y2, Color outer) {
            this.x1 = x1; this.y1 = y1; this.x2 = x2; this.y2 = y2; this.outer = outer;
        }
    }

    public static class RectangleEditData {
        public final int x, y, width, height;
        public final Color outer, inner;
        public RectangleEditData(int x, int y, int width, int height, Color outer, Color inner) {
            this.x = x; this.y = y; this.width = width; this.height = height;
            this.outer = outer; this.inner = inner;
        }
    }

    public static class CircleEditData {
        public final int x, y, radius;
        public final Color outer, inner;
        public CircleEditData(int x, int y, int radius, Color outer, Color inner) {
            this.x = x; this.y = y; this.radius = radius;
            this.outer = outer; this.inner = inner;
        }
    }

    public static class DonutEditData {
        public final int x, y, outerRadius, innerRadius;
        public final Color outer, inner;
        public DonutEditData(int x, int y, int outerRadius, int innerRadius, Color outer, Color inner) {
            this.x = x; this.y = y;
            this.outerRadius = outerRadius; this.innerRadius = innerRadius;
            this.outer = outer; this.inner = inner;
        }
    }
    
    public static class HexagonEditData {
        public final int x, y, radius;
        public final Color outer, inner;
        public HexagonEditData(int x, int y, int radius, Color outer, Color inner) {
            this.x = x; this.y = y; this.radius = radius;
            this.outer = outer; this.inner = inner;
        }
    }

    public RectangleData openRectangleDialog(Color defOuter, Color defInner) {
        DlgRectangle dlg = new DlgRectangle();

        dlg.getBtnOuterColor().setEnabled(true);
        dlg.getBtnInnerColor().setEnabled(true);
        dlg.getBtnOuterColor().setBackground(defOuter);
        dlg.getBtnInnerColor().setBackground(defInner);

        if (dlg.getTxtX() != null) dlg.getTxtX().setEnabled(false);
        if (dlg.getTxtY() != null) dlg.getTxtY().setEnabled(false);

        dlg.setVisible(true);
        if (!dlg.isConfirm()) return null;

        try {
            int w = Integer.parseInt(dlg.getTxtWidth().getText().trim());
            int h = Integer.parseInt(dlg.getTxtHeight().getText().trim());

            if (w <= 0 || h <= 0) throw new NumberFormatException();

            return new RectangleData(
                    w, h,
                    dlg.getBtnOuterColor().getBackground(),
                    dlg.getBtnInnerColor().getBackground()
            );
        } catch (NumberFormatException e) {
            warning("Width and height must be positive integers.");
            return null;
        }
    }

    public CircleData openCircleDialog(Color defOuter, Color defInner) {
        DlgCircle dlg = new DlgCircle();

        dlg.getBtnOuterColor().setEnabled(true);
        dlg.getBtnInnerColor().setEnabled(true);
        dlg.getBtnOuterColor().setBackground(defOuter);
        dlg.getBtnInnerColor().setBackground(defInner);

        if (dlg.getTxtX() != null) dlg.getTxtX().setEnabled(false);
        if (dlg.getTxtY() != null) dlg.getTxtY().setEnabled(false);

        dlg.setVisible(true);
        if (!dlg.isConfirm()) return null;

        int r = Integer.parseInt(dlg.getTxtRadius().getText().trim());
        return new CircleData(r, dlg.getBtnOuterColor().getBackground(),dlg.getBtnInnerColor().getBackground());
    }

    public DonutData openDonutDialog(Color defOuter, Color defInner) {
        DlgDonutDraw dlg = new DlgDonutDraw();

        dlg.getBtnOuterColor().setEnabled(true);
        dlg.getBtnInnerColor().setEnabled(true);
        dlg.getBtnOuterColor().setBackground(defOuter);
        dlg.getBtnInnerColor().setBackground(defInner);

        if (dlg.getTxtX() != null) dlg.getTxtX().setEnabled(false);
        if (dlg.getTxtY() != null) dlg.getTxtY().setEnabled(false);

        dlg.setVisible(true);
        if (!dlg.isConfirm()) return null;

        try {
            int inner = Integer.parseInt(dlg.getTxtInner().getText().trim());
            int outer = Integer.parseInt(dlg.getTxtOuter().getText().trim());

            if (inner <= 0 || outer <= inner) throw new NumberFormatException();

            return new DonutData(
                    outer, inner,
                    dlg.getBtnOuterColor().getBackground(),
                    dlg.getBtnInnerColor().getBackground()
            );
        } catch (NumberFormatException e) {
            warning("Inner radius must be > 0 and outer > inner.");
            return null;
        }
    }
    
    public PointEditData openPointEditDialog(Point p) {
        DLGPoint dlg = new DLGPoint();

        dlg.getTxtX().setEnabled(true);
        dlg.getTxtY().setEnabled(true);
        dlg.getTxtX().setText(String.valueOf(p.getX()));
        dlg.getTxtY().setText(String.valueOf(p.getY()));

        dlg.getBtnOuterColor().setEnabled(true);
        dlg.getBtnOuterColor().setBackground(p.getColor());

        dlg.setVisible(true);
        if (!dlg.isConfirm()) return null;

        try {
            int x = Integer.parseInt(dlg.getTxtX().getText().trim());
            int y = Integer.parseInt(dlg.getTxtY().getText().trim());

            return new PointEditData(x, y, dlg.getBtnOuterColor().getBackground());
        } catch (NumberFormatException e) {
            warning("Coordinates must be valid integers.");
            return null;
        }
    }

    public LineEditData openLineEditDialog(Line l) {
        DlgLine dlg = new DlgLine();

        dlg.getTxtX1().setEnabled(true);
        dlg.getTxtY1().setEnabled(true);
        dlg.getTxtX2().setEnabled(true);
        dlg.getTxtY2().setEnabled(true);

        dlg.getTxtX1().setText(String.valueOf(l.getStartPoint().getX()));
        dlg.getTxtY1().setText(String.valueOf(l.getStartPoint().getY()));
        dlg.getTxtX2().setText(String.valueOf(l.getEndPoint().getX()));
        dlg.getTxtY2().setText(String.valueOf(l.getEndPoint().getY()));

        dlg.getBtnOuterColor().setEnabled(true);
        dlg.getBtnOuterColor().setBackground(l.getColor());

        dlg.setVisible(true);
        if (!dlg.isConfirm()) return null;

        try {
            int x1 = Integer.parseInt(dlg.getTxtX1().getText().trim());
            int y1 = Integer.parseInt(dlg.getTxtY1().getText().trim());
            int x2 = Integer.parseInt(dlg.getTxtX2().getText().trim());
            int y2 = Integer.parseInt(dlg.getTxtY2().getText().trim());

            return new LineEditData(x1, y1, x2, y2, dlg.getBtnOuterColor().getBackground());
        } catch (NumberFormatException e) {
            warning("Coordinates must be valid integers.");
            return null;
        }
    }

    public RectangleEditData openRectangleEditDialog(Rectangle r) {
        DlgRectangle dlg = new DlgRectangle();

        dlg.getTxtX().setEnabled(true);
        dlg.getTxtY().setEnabled(true);

        dlg.getTxtX().setText(String.valueOf(r.getPoint().getX()));
        dlg.getTxtY().setText(String.valueOf(r.getPoint().getY()));
        dlg.getTxtWidth().setText(String.valueOf(r.getWidth()));
        dlg.getTxtHeight().setText(String.valueOf(r.getHeight()));

        dlg.getBtnOuterColor().setEnabled(true);
        dlg.getBtnInnerColor().setEnabled(true);
        dlg.getBtnOuterColor().setBackground(r.getColor());
        dlg.getBtnInnerColor().setBackground(r.getInnerColor());

        dlg.setVisible(true);
        if (!dlg.isConfirm()) return null;

        try {
            int x = Integer.parseInt(dlg.getTxtX().getText().trim());
            int y = Integer.parseInt(dlg.getTxtY().getText().trim());
            int w = Integer.parseInt(dlg.getTxtWidth().getText().trim());
            int h = Integer.parseInt(dlg.getTxtHeight().getText().trim());

            if (w <= 0 || h <= 0) {
                warning("Width and height must be > 0.");
                return null;
            }

            return new RectangleEditData(
                    x, y, w, h,
                    dlg.getBtnOuterColor().getBackground(),
                    dlg.getBtnInnerColor().getBackground()
            );
        } catch (NumberFormatException e) {
            warning("All values must be valid integers.");
            return null;
        }
    }

    public CircleEditData openCircleEditDialog(Circle c) {
        DlgCircle dlg = new DlgCircle();

        dlg.getTxtX().setEnabled(true);
        dlg.getTxtY().setEnabled(true);

        dlg.getTxtX().setText(String.valueOf(c.getCenter().getX()));
        dlg.getTxtY().setText(String.valueOf(c.getCenter().getY()));
        dlg.getTxtRadius().setText(String.valueOf(c.getRadius()));

        dlg.getBtnOuterColor().setEnabled(true);
        dlg.getBtnInnerColor().setEnabled(true);
        dlg.getBtnOuterColor().setBackground(c.getColor());
        dlg.getBtnInnerColor().setBackground(c.getInnerColor());

        dlg.setVisible(true);
        if (!dlg.isConfirm()) return null;

        try {
            int x = Integer.parseInt(dlg.getTxtX().getText().trim());
            int y = Integer.parseInt(dlg.getTxtY().getText().trim());
            int r = Integer.parseInt(dlg.getTxtRadius().getText().trim());

            if (r <= 0) {
                warning("Radius must be > 0.");
                return null;
            }

            return new CircleEditData(
                    x, y, r,
                    dlg.getBtnOuterColor().getBackground(),
                    dlg.getBtnInnerColor().getBackground()
            );
        } catch (NumberFormatException e) {
            warning("All values must be valid integers.");
            return null;
        }
    }

    public DonutEditData openDonutEditDialog(Donut d) {
        DlgDonutDraw dlg = new DlgDonutDraw();

        dlg.getTxtX().setEnabled(true);
        dlg.getTxtY().setEnabled(true);

        dlg.getTxtX().setText(String.valueOf(d.getCenter().getX()));
        dlg.getTxtY().setText(String.valueOf(d.getCenter().getY()));
        dlg.getTxtOuter().setText(String.valueOf(d.getRadius()));
        dlg.getTxtInner().setText(String.valueOf(d.getInnerRadius()));

        dlg.getBtnOuterColor().setEnabled(true);
        dlg.getBtnInnerColor().setEnabled(true);
        dlg.getBtnOuterColor().setBackground(d.getColor());
        dlg.getBtnInnerColor().setBackground(d.getInnerColor());

        dlg.setVisible(true);
        if (!dlg.isConfirm()) return null;

        try {
            int x = Integer.parseInt(dlg.getTxtX().getText().trim());
            int y = Integer.parseInt(dlg.getTxtY().getText().trim());
            int outer = Integer.parseInt(dlg.getTxtOuter().getText().trim());
            int inner = Integer.parseInt(dlg.getTxtInner().getText().trim());

            if (inner <= 0 || outer <= inner) {
                warning("Inner radius must be > 0 and outer > inner.");
                return null;
            }

            return new DonutEditData(
                    x, y, outer, inner,
                    dlg.getBtnOuterColor().getBackground(),
                    dlg.getBtnInnerColor().getBackground()
            );
        } catch (NumberFormatException e) {
            warning("All values must be valid integers.");
            return null;
        }
    }
        public HexagonData openHexagonDialog(Color defOuter, Color defInner) {
            DlgHexagon dlg = new DlgHexagon();
            dlg.getBtnOuterColor().setBackground(defOuter);
            dlg.getBtnInnerColor().setBackground(defInner);
            dlg.getTxtX().setEnabled(false);
            dlg.getTxtY().setEnabled(false);
            dlg.setVisible(true);
            if (!dlg.isConfirm()) return null;
            try {
                int r = Integer.parseInt(dlg.getTxtRadius().getText().trim());
                return new HexagonData(r, dlg.getBtnOuterColor().getBackground(), dlg.getBtnInnerColor().getBackground());
            } catch (Exception e) { return null; }
        }

        public HexagonEditData openHexagonEditDialog(HexagonAdapter hex) {
            DlgHexagon dlg = new DlgHexagon();
            dlg.getTxtX().setEnabled(true);
            dlg.getTxtY().setEnabled(true);
            dlg.getTxtX().setText(String.valueOf(hex.getX()));
            dlg.getTxtY().setText(String.valueOf(hex.getY()));
            dlg.getTxtRadius().setText(String.valueOf(hex.getRadius()));
            dlg.getBtnOuterColor().setBackground(hex.getColor());
            dlg.getBtnInnerColor().setBackground(hex.getInnerColor());
            dlg.setVisible(true);
            if (!dlg.isConfirm()) return null;
            try {
                return new HexagonEditData(Integer.parseInt(dlg.getTxtX().getText()), 
                    Integer.parseInt(dlg.getTxtY().getText()), 
                    Integer.parseInt(dlg.getTxtRadius().getText()), 
                    dlg.getBtnOuterColor().getBackground(), dlg.getBtnInnerColor().getBackground());
            } catch (Exception e) { return null; }
        
    }
    
    public JTextArea getLogArea() {
        return logArea;
    }
    
    public JButton getBtnUndo() { return btnUndo; }
    public JButton getBtnRedo() { return btnRedo; }
    public JButton getBtnToFront() { return btnToFront; }
    public JButton getBtnToBack() { return btnToBack; }
    public JButton getBtnBringToFront() { return btnBringToFront; }
    public JButton getBtnBringToBack() { return btnBringToBack; }
    public JToggleButton getTglbtnHexagon() {return tglbtnHexagon; 
    }
    
    @Override
    public void propertyChange(PropertyChangeEvent evt) {
      
        model.DrawingModel model = view.getModel();
        
        int selectionCount = model.getSelectedCount();
        int totalShapes = model.size();
        
     
        int selectedIndex = -1;
        if (selectionCount == 1) {
            Shape selected = model.getSingleSelected();
            if (selected != null) {
                selectedIndex = model.getShapes().indexOf(selected);
            }
        }

    
        btnDelete.setEnabled(selectionCount > 0);
        btnModify.setEnabled(selectionCount == 1);

        if (selectionCount == 1 && totalShapes > 1) {
            boolean isAtTop = (selectedIndex == totalShapes - 1);
            boolean isAtBottom = (selectedIndex == 0);

            btnToFront.setEnabled(!isAtTop);
            btnBringToFront.setEnabled(!isAtTop);
            btnToBack.setEnabled(!isAtBottom);
            btnBringToBack.setEnabled(!isAtBottom);
        } else {
            btnToFront.setEnabled(false);
            btnBringToFront.setEnabled(false);
            btnToBack.setEnabled(false);
            btnBringToBack.setEnabled(false);
        }
    }


}
