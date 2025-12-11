package Geometry;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class DLGDonut extends JDialog {
	
	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField textX;
	private JTextField textInner;
	private JTextField textY;
	private JTextField textOuter;
	protected boolean isOK = false;

	public static boolean  isNumeric(String str) {
		try {
			Double.parseDouble(str);
			return true;
		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(null, "All text boxes only require numbers", "Massage",
					JOptionPane.ERROR_MESSAGE);
			return false;
		}
	}

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			DLGDonut dialog = new DLGDonut();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public DLGDonut() {
		setModal(true);
		setTitle("Donut");
		setBounds(100, 100, 342, 216);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("X coordinates");
		lblNewLabel.setBounds(10, 11, 96, 14);
		contentPanel.add(lblNewLabel);
		
		textX = new JTextField();
		textX.setBounds(10, 36, 96, 20);
		contentPanel.add(textX);
		textX.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("Inner diameter");
		lblNewLabel_1.setBounds(10, 67, 96, 14);
		contentPanel.add(lblNewLabel_1);
		
		textInner = new JTextField();
		textInner.setBounds(10, 92, 96, 20);
		contentPanel.add(textInner);
		textInner.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("Y coordinates");
		lblNewLabel_2.setBounds(217, 11, 96, 14);
		contentPanel.add(lblNewLabel_2);
		
		textY = new JTextField();
		textY.setBounds(217, 36, 96, 20);
		contentPanel.add(textY);
		textY.setColumns(10);
		
		JLabel lblNewLabel_3 = new JLabel("Outer diameter");
		lblNewLabel_3.setBounds(217, 67, 96, 14);
		contentPanel.add(lblNewLabel_3);
		
		textOuter = new JTextField();
		textOuter.setBounds(217, 92, 96, 20);
		contentPanel.add(textOuter);
		textOuter.setColumns(10);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton okButton = new JButton("OK");
				okButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						if(isNumeric(textX.getText())){
							if(isNumeric(textY.getText())) {
								if(isNumeric(textInner.getText())) {
									int inner = Integer.parseInt(textInner.getText());
									if(inner <= 0) {
										JOptionPane.showMessageDialog(null, "Inner diameter must be bigger than 0",
												"Message", JOptionPane.ERROR_MESSAGE);
										isOK = false;
									}
									else {
										if(isNumeric(textOuter.getText())) {
											int outer = Integer.parseInt(textOuter.getText());
											if(outer <= inner) {
												JOptionPane.showMessageDialog(null, "Outer diameter must be bigger than inner diameter",
														"Message", JOptionPane.ERROR_MESSAGE);
											}
											else {
												isOK = true;
												setVisible(false);
											}
										}
									}
								}
								else {
									isOK = false;
								}
							}
							else {
								isOK = false;
							}
						}
						else {
							isOK = false;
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
						isOK = false;
						setVisible(false);
					}
				});
				cancelButton.setActionCommand("Cancel");
				buttonPane.add(cancelButton);
			}
		}
	}

	public JTextField getTextX() {
		return textX;
	}

	public void setTextX(JTextField textX) {
		this.textX = textX;
	}

	public JTextField getTextInner() {
		return textInner;
	}

	public void setTextInner(JTextField textInner) {
		this.textInner = textInner;
	}

	public JTextField getTextY() {
		return textY;
	}

	public void setTextY(JTextField textY) {
		this.textY = textY;
	}

	public JTextField getTextOuter() {
		return textOuter;
	}

	public void setTextOuter(JTextField textOuter) {
		this.textOuter = textOuter;
	}
}