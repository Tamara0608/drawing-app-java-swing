package view;

import java.awt.BorderLayout;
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

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

import Geometry.Shape;
import controller.DrawingController;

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

	private JButton btnOuterColor;
	private JLabel lblOuter;

	private JButton btnToFront;
	private JButton btnToBack;
	private JButton btnBringToFront;
	private JButton btnBringToBack;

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

		initMenuBar();
	}

	public void setController(DrawingController controller) {
		this.controller = controller;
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
		tglbtnSelect.setEnabled(false);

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

	private void initMenuBar() {
		javax.swing.JMenuBar menuBar = new javax.swing.JMenuBar();
		setJMenuBar(menuBar);

		javax.swing.JMenu mnFile = new javax.swing.JMenu("File");
		menuBar.add(mnFile);

		javax.swing.JMenuItem mntmSaveDrawing = new javax.swing.JMenuItem("Save Drawing");
		mntmSaveDrawing.addActionListener(e -> controller.saveDrawing());
		mnFile.add(mntmSaveDrawing);

		javax.swing.JMenuItem mntmOpenDrawing = new javax.swing.JMenuItem("Open Drawing");
		mntmOpenDrawing.addActionListener(e -> controller.loadDrawing());
		mnFile.add(mntmOpenDrawing);

		mnFile.addSeparator();

		javax.swing.JMenuItem mntmSaveLog = new javax.swing.JMenuItem("Save Log");
		mntmSaveLog.addActionListener(e -> controller.saveLog());
		mnFile.add(mntmSaveLog);

		javax.swing.JMenuItem mntmOpenLog = new javax.swing.JMenuItem("Open Log");
		mntmOpenLog.addActionListener(e -> controller.loadLog());
		mnFile.add(mntmOpenLog);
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
		return JOptionPane.showConfirmDialog(this, msg, "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
	}

	public DrawingView getView() {
		return view;
	}

	public void setView(DrawingView view) {
		this.view = view;
		contentPane.add(view, BorderLayout.CENTER);
		contentPane.revalidate();
		repaint();
	}

	public String getCurrentTool() {
		return currentTool;
	}

	public void setCurrentTool(String currentTool) {
		this.currentTool = currentTool;
	}

	public void clearToolSelection() {
		shapeG.clearSelection();
	}

	public JToggleButton getTglbtnPoint() {
		return tglbtnPoint;
	}

	public JToggleButton getTglbtnLine() {
		return tglbtnLine;
	}

	public JToggleButton getTglbtnRectangle() {
		return tglbtnRectangle;
	}

	public JToggleButton getTglbtnCircle() {
		return tglbtnCircle;
	}

	public JToggleButton getTglbtnDonut() {
		return tglbtnDonut;
	}

	public JToggleButton getTglbtnSelect() {
		return tglbtnSelect;
	}

	public JToggleButton getTglbtnHexagon() {
		return tglbtnHexagon;
	}

	public JButton getBtnInnerColor() {
		return btnInnerColor;
	}

	public JButton getBtnOuterColor() {
		return btnOuterColor;
	}

	public JButton getBtnModify() {
		return btnModify;
	}

	public JButton getBtnDelete() {
		return btnDelete;
	}

	public JTextArea getLogArea() {
		return logArea;
	}

	public JButton getBtnUndo() {
		return btnUndo;
	}

	public JButton getBtnRedo() {
		return btnRedo;
	}

	public JButton getBtnToFront() {
		return btnToFront;
	}

	public JButton getBtnToBack() {
		return btnToBack;
	}

	public JButton getBtnBringToFront() {
		return btnBringToFront;
	}

	public JButton getBtnBringToBack() {
		return btnBringToBack;
	}

	@Override
	public void propertyChange(PropertyChangeEvent evt) {

		model.DrawingModel model = view.getModel();

		int selectionCount = model.getSelectedCount();
		int totalShapes = model.size();

		tglbtnSelect.setEnabled(totalShapes > 0);

		if (totalShapes == 0) {

			setCurrentTool(null);
			clearToolSelection();

			btnDelete.setEnabled(false);
			btnModify.setEnabled(false);
			btnToFront.setEnabled(false);
			btnBringToFront.setEnabled(false);
			btnToBack.setEnabled(false);
			btnBringToBack.setEnabled(false);

			return;
		}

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
