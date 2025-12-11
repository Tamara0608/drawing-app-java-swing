package Geometry;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import javax.swing.JToggleButton;
import java.awt.Color;
import java.awt.Container;
import java.awt.FlowLayout;
import javax.swing.ButtonGroup;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JColorChooser;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class FrmDrawing extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private PnlDrawing drawingPanel;
	private final ButtonGroup shapeG = new ButtonGroup();
	private Color currentInnerColor = Color.BLACK;
	private Color currentOuterColor = Color.BLACK;
	private JButton btnInnerColor;
	private JLabel lblInner;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FrmDrawing frame = new FrmDrawing();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public FrmDrawing() {
		setTitle("Tamara Lackovic IT64-2023");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 527, 388);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		drawingPanel = new PnlDrawing();

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		getContentPane().add(drawingPanel, BorderLayout.CENTER);

		JPanel panel = new JPanel();
		contentPane.add(panel, BorderLayout.NORTH);

		JToggleButton tglbtnRectangle = new JToggleButton("Rectangle");
		tglbtnRectangle.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (tglbtnRectangle.isSelected()) {
					DlgRectangle dlgRectangle = new DlgRectangle();
					btnInnerColor.setVisible(true);
					lblInner.setVisible(true);
					dlgRectangle.setVisible(true);
					if (dlgRectangle.isConfirm()) {
						drawingPanel.setRectangleDimensions(Integer.parseInt(dlgRectangle.getTxtWidth().getText()),
								Integer.parseInt(dlgRectangle.getTxtHeight().getText()));
						drawingPanel.setCurrentTool("Rectangle");
					} else {
						tglbtnRectangle.setSelected(false);
					}
				}
			}
		});
		shapeG.add(tglbtnRectangle);

		JToggleButton tglbtnCircle = new JToggleButton("Circle");
		tglbtnCircle.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (tglbtnCircle.isSelected()) {
					btnInnerColor.setVisible(true);
					lblInner.setVisible(true);
					DlgCircle dlgCircle = new DlgCircle();
					dlgCircle.setVisible(true);
					if (dlgCircle.isConfirm()) {
						drawingPanel.setCircleRadius(Integer.parseInt(dlgCircle.getTxtRadius().getText()));
						drawingPanel.setCurrentTool("Circle");
					} else {
						tglbtnCircle.setSelected(false);
					}
				}
			}
		});
		shapeG.add(tglbtnCircle);

		JToggleButton tglbtnDonut = new JToggleButton("Donut");
		tglbtnDonut.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (tglbtnDonut.isSelected()) {
					btnInnerColor.setVisible(true);
					lblInner.setVisible(true);
					DlgDonutDraw dlgDonut = new DlgDonutDraw();
					dlgDonut.setVisible(true);
					if (dlgDonut.isConfirm()) {
						drawingPanel.setDonutRadiuses(Integer.parseInt(dlgDonut.getTxtInner().getText()),
								Integer.parseInt(dlgDonut.getTxtOuter().getText()));
						drawingPanel.setCurrentTool("Donut");

					} else {
						tglbtnDonut.setSelected(false);
					}
				}
			}
		});
		shapeG.add(tglbtnDonut);
		panel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));

		JToggleButton tglbtnPoint = new JToggleButton("Point");
		tglbtnPoint.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (tglbtnPoint.isSelected()) {
					drawingPanel.setCurrentTool("Point");
					btnInnerColor.setVisible(false);
					lblInner.setVisible(false);
				}
			}
		});
		shapeG.add(tglbtnPoint);
		panel.add(tglbtnPoint);

		JToggleButton tglbtnLine = new JToggleButton("Line");
		tglbtnLine.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (tglbtnLine.isSelected()) {
					drawingPanel.setCurrentTool("Line");
					btnInnerColor.setVisible(false);
					lblInner.setVisible(false);
				}
			}
		});
		shapeG.add(tglbtnLine);
		panel.add(tglbtnLine);
		panel.add(tglbtnRectangle);
		panel.add(tglbtnCircle);
		panel.add(tglbtnDonut);

		JPanel panel_1 = new JPanel();
		contentPane.add(panel_1, BorderLayout.SOUTH);
		panel_1.setLayout(new BorderLayout(0, 0));

		JPanel panel_2 = new JPanel();
		panel_1.add(panel_2);

		JToggleButton tglbtnSelect = new JToggleButton("Select");
		tglbtnSelect.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (tglbtnSelect.isSelected()) {
					drawingPanel.setCurrentTool("Select");
					btnInnerColor.setVisible(true);
					lblInner.setVisible(true);
				}
			}
		});
		shapeG.add(tglbtnSelect);
		panel_2.add(tglbtnSelect);

		JButton btnModify = new JButton("Modify");
		btnModify.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				drawingPanel.modifySelectedShape();
			}
		});
		panel_2.add(btnModify);

		JButton btnDelete = new JButton("Delete");
		btnDelete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				drawingPanel.deleteSelectedShape();
			}
		});
		panel_2.add(btnDelete);

		JPanel panel_3 = new JPanel();
		panel_1.add(panel_3, BorderLayout.WEST);
		panel_3.setLayout(new BorderLayout(0, 0));

		lblInner = new JLabel("Inner color");
		panel_3.add(lblInner, BorderLayout.NORTH);

		btnInnerColor = new JButton("");
		panel_3.add(btnInnerColor, BorderLayout.CENTER);
		btnInnerColor.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Color newColor = JColorChooser.showDialog(null, "Choose Inner Color", currentInnerColor);
				if (newColor != null) {
					currentInnerColor = newColor;
					btnInnerColor.setBackground(newColor);
					drawingPanel.setInnerColor(newColor);
				}
			}
		});
		
		JPanel panel_4 = new JPanel();
		panel_1.add(panel_4, BorderLayout.EAST);
		panel_4.setLayout(new BorderLayout(0, 0));

		JLabel lblOuter = new JLabel("Outer color");
		panel_4.add(lblOuter, BorderLayout.NORTH);

		JButton btnOuterColor = new JButton("");
		btnOuterColor.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Color newColor = JColorChooser.showDialog(null, "Choose Outer Color", currentOuterColor);
				if (newColor != null) {
					currentOuterColor = newColor;
					btnOuterColor.setBackground(newColor);
					drawingPanel.setOuterColor(newColor);
				}
			}
		});
		panel_4.add(btnOuterColor, BorderLayout.CENTER);
	}
}
