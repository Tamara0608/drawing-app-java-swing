package Geometry;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.GridBagLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class DlgDonutDraw extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField txtX;
	private JTextField txtY;
	private JTextField txtInner;
	private JTextField txtOuter;
	private boolean confirm;
	private JButton btnOuterColor;
	private JButton btnInnerColor;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			DlgDonutDraw dialog = new DlgDonutDraw();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public DlgDonutDraw() {
		setTitle("Input inner and outer radius");
		setModal(true);
		setBounds(100, 100, 450, 300);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		GridBagLayout gbl_contentPanel = new GridBagLayout();
		gbl_contentPanel.columnWidths = new int[] { 0, 0, 0 };
		gbl_contentPanel.rowHeights = new int[] { 0, 0, 0, 0, 0, 0 };
		gbl_contentPanel.columnWeights = new double[] { 0.0, 1.0, Double.MIN_VALUE };
		gbl_contentPanel.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 1.0, Double.MIN_VALUE };
		contentPanel.setLayout(gbl_contentPanel);
		{
			JLabel lblX = new JLabel("X coordinate:");
			GridBagConstraints gbc_lblX = new GridBagConstraints();
			gbc_lblX.anchor = GridBagConstraints.EAST;
			gbc_lblX.insets = new Insets(0, 0, 5, 5);
			gbc_lblX.gridx = 0;
			gbc_lblX.gridy = 0;
			contentPanel.add(lblX, gbc_lblX);
		}
		{
			txtX = new JTextField();
			txtX.setText("0");
			GridBagConstraints gbc_textField = new GridBagConstraints();
			gbc_textField.insets = new Insets(0, 0, 5, 0);
			gbc_textField.fill = GridBagConstraints.HORIZONTAL;
			gbc_textField.gridx = 1;
			gbc_textField.gridy = 0;
			contentPanel.add(txtX, gbc_textField);
			txtX.setColumns(10);
			txtX.setEnabled(false);
		}
		{
			JLabel lblY = new JLabel("Y coordinate:");
			GridBagConstraints gbc_lblY = new GridBagConstraints();
			gbc_lblY.anchor = GridBagConstraints.EAST;
			gbc_lblY.insets = new Insets(0, 0, 5, 5);
			gbc_lblY.gridx = 0;
			gbc_lblY.gridy = 1;
			contentPanel.add(lblY, gbc_lblY);
		}
		{
			txtY = new JTextField();
			txtY.setText("0");
			GridBagConstraints gbc_textField_1 = new GridBagConstraints();
			gbc_textField_1.insets = new Insets(0, 0, 5, 0);
			gbc_textField_1.fill = GridBagConstraints.HORIZONTAL;
			gbc_textField_1.gridx = 1;
			gbc_textField_1.gridy = 1;
			contentPanel.add(txtY, gbc_textField_1);
			txtY.setColumns(10);
			txtY.setEnabled(false);
		}
		{
			JLabel lblInnerRadius = new JLabel("Inner Radius:");
			GridBagConstraints gbc_lblInnerRadius = new GridBagConstraints();
			gbc_lblInnerRadius.anchor = GridBagConstraints.EAST;
			gbc_lblInnerRadius.insets = new Insets(0, 0, 5, 5);
			gbc_lblInnerRadius.gridx = 0;
			gbc_lblInnerRadius.gridy = 2;
			contentPanel.add(lblInnerRadius, gbc_lblInnerRadius);
		}
		{
			txtInner = new JTextField();
			GridBagConstraints gbc_txtInner = new GridBagConstraints();
			gbc_txtInner.insets = new Insets(0, 0, 5, 0);
			gbc_txtInner.fill = GridBagConstraints.HORIZONTAL;
			gbc_txtInner.gridx = 1;
			gbc_txtInner.gridy = 2;
			contentPanel.add(txtInner, gbc_txtInner);
			txtInner.setColumns(10);
		}
		{
			JLabel lblOuterRadius = new JLabel("Outer Radius:");
			GridBagConstraints gbc_lblOuterRadius = new GridBagConstraints();
			gbc_lblOuterRadius.anchor = GridBagConstraints.EAST;
			gbc_lblOuterRadius.insets = new Insets(0, 0, 5, 5);
			gbc_lblOuterRadius.gridx = 0;
			gbc_lblOuterRadius.gridy = 3;
			contentPanel.add(lblOuterRadius, gbc_lblOuterRadius);
		}
		{
			txtOuter = new JTextField();
			GridBagConstraints gbc_txtOuter = new GridBagConstraints();
			gbc_txtOuter.insets = new Insets(0, 0, 5, 0);
			gbc_txtOuter.fill = GridBagConstraints.HORIZONTAL;
			gbc_txtOuter.gridx = 1;
			gbc_txtOuter.gridy = 3;
			contentPanel.add(txtOuter, gbc_txtOuter);
			txtOuter.setColumns(10);
		}
		{
			JPanel panel = new JPanel();
			GridBagConstraints gbc_panel = new GridBagConstraints();
			gbc_panel.fill = GridBagConstraints.BOTH;
			gbc_panel.gridx = 1;
			gbc_panel.gridy = 4;
			contentPanel.add(panel, gbc_panel);
			GridBagLayout gbl_panel = new GridBagLayout();
			gbl_panel.columnWidths = new int[] { 0, 0, 0, 0, 0, 0, 0 };
			gbl_panel.rowHeights = new int[] { 0, 0, 0 };
			gbl_panel.columnWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE };
			gbl_panel.rowWeights = new double[] { 0.0, 0.0, Double.MIN_VALUE };
			panel.setLayout(gbl_panel);
			{
				JLabel lblOuterColor = new JLabel("Outer: ");
				GridBagConstraints gbc_lblOuterColor = new GridBagConstraints();
				gbc_lblOuterColor.insets = new Insets(0, 0, 0, 5);
				gbc_lblOuterColor.gridx = 2;
				gbc_lblOuterColor.gridy = 1;
				panel.add(lblOuterColor, gbc_lblOuterColor);
			}
			{
				btnOuterColor = new JButton("");
				btnOuterColor.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						btnOuterColor.setBackground(JColorChooser.showDialog(null, "Choose Outer Color", Color.BLACK));
					}
				});
				btnOuterColor.setEnabled(false);
				btnOuterColor.setForeground(Color.BLACK);
				btnOuterColor.setBackground(Color.BLACK);
				GridBagConstraints gbc_btnOuterColor = new GridBagConstraints();
				gbc_btnOuterColor.insets = new Insets(0, 0, 0, 5);
				gbc_btnOuterColor.gridx = 3;
				gbc_btnOuterColor.gridy = 1;
				panel.add(btnOuterColor, gbc_btnOuterColor);
			}
			{
				JLabel lblInnerColor = new JLabel("Inner: ");
				GridBagConstraints gbc_lblInnerColor = new GridBagConstraints();
				gbc_lblInnerColor.insets = new Insets(0, 0, 0, 5);
				gbc_lblInnerColor.gridx = 4;
				gbc_lblInnerColor.gridy = 1;
				panel.add(lblInnerColor, gbc_lblInnerColor);
			}
			{
				btnInnerColor = new JButton("");
				btnInnerColor.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						btnInnerColor.setBackground(JColorChooser.showDialog(null, "Choose Inner Color", Color.BLACK));
					}
				});
				btnInnerColor.setEnabled(false);
				btnInnerColor.setForeground(Color.BLACK);
				btnInnerColor.setBackground(Color.BLACK);
				GridBagConstraints gbc_btnInnerColor = new GridBagConstraints();
				gbc_btnInnerColor.gridx = 5;
				gbc_btnInnerColor.gridy = 1;
				panel.add(btnInnerColor, gbc_btnInnerColor);
			}
		}
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton okButton = new JButton("OK");
				okButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						if(txtX.getText().isEmpty() || txtY.getText().isEmpty() || txtInner.getText().isEmpty() || txtOuter.getText().isEmpty()) {
						    JOptionPane.showMessageDialog(null, "Please enter all values", "Warning", JOptionPane.WARNING_MESSAGE);
						} else {
						    try {
						        int x = Integer.parseInt(txtX.getText());
						        int y = Integer.parseInt(txtY.getText());
						        int radius = Integer.parseInt(txtOuter.getText());
						        int radius1 = Integer.parseInt(txtInner.getText());
						        
						        // If parsing is successful, proceed with further logic
						        confirm = true;
						        setVisible(false);
						    } catch (NumberFormatException e1) {
						        JOptionPane.showMessageDialog(null, "Please enter valid integers", "Warning", JOptionPane.WARNING_MESSAGE);
						    }
						}
					}
				});
				okButton.setActionCommand("OK");
				buttonPane.add(okButton);
				getRootPane().setDefaultButton(okButton);
			}
			{
				JButton cancelButton = new JButton("Cancel");
				cancelButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						confirm = false;
						setVisible(false);
					}
				});
				cancelButton.setActionCommand("Cancel");
				buttonPane.add(cancelButton);
			}
		}
	}

	public JTextField getTxtX() {
		return txtX;
	}

	public void setTxtX(JTextField txtX) {
		this.txtX = txtX;
	}

	public JTextField getTxtY() {
		return txtY;
	}

	public void setTxtY(JTextField txtY) {
		this.txtY = txtY;
	}

	public JButton getBtnOuterColor() {
		return btnOuterColor;
	}

	public void setBtnOuterColor(JButton btnOuterColor) {
		this.btnOuterColor = btnOuterColor;
	}

	public JButton getBtnInnerColor() {
		return btnInnerColor;
	}

	public void setBtnInnerColor(JButton btnInnerColor) {
		this.btnInnerColor = btnInnerColor;
	}

	public JTextField getTxtInner() {
		return txtInner;
	}

	public void setTxtInner(JTextField txtInnerRadius) {
		this.txtInner = txtInnerRadius;
	}

	public JTextField getTxtOuter() {
		return txtOuter;
	}

	public void setTxtOuter(JTextField txtOuterRadius) {
		this.txtOuter = txtOuterRadius;
	}

	public boolean isConfirm() {
		return confirm;
	}

	public void setConfirm(boolean confirm) {
		this.confirm = confirm;
	}
}