package Geometry;

import java.awt.Component;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Stack;
import java.awt.event.ActionEvent;

public class FrmStack extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FrmStack frame = new FrmStack();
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
	public FrmStack() {
		setTitle("Tamara Lackovic IT64-2023");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		DefaultListModel<Donut> dlm = new DefaultListModel<Donut>();
		JList<Donut> listStack = new JList<>(dlm);
		listStack.setBounds(10, 11, 418, 220);
		contentPane.add(listStack);

		JButton btnAdd = new JButton("ADD");
		btnAdd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DLGDonut add = new DLGDonut();
				add.setVisible(true);
				if (add.isOK == true) {
					int x = Integer.parseInt(add.getTextX().getText());
					int y = Integer.parseInt(add.getTextY().getText());
					int inner = Integer.parseInt(add.getTextInner().getText());
					int outer = Integer.parseInt(add.getTextOuter().getText());
					Point center = new Point(x, y);
					Donut addedDonut = new Donut(center, outer / 2, inner / 2);
					dlm.add(0, addedDonut);
				}
			}
		});
		btnAdd.setBounds(70, 242, 89, 23);
		contentPane.add(btnAdd);

		JButton btnDelete = new JButton("Delete");
		btnDelete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DLGDonut delete = new DLGDonut();
				if (dlm.getSize() > 0) {
					Donut element = dlm.getElementAt(0);
					delete.getTextX().setEditable(false);
					delete.getTextY().setEditable(false);
					delete.getTextInner().setEditable(false);
					delete.getTextOuter().setEditable(false);
					delete.getTextX().setText(Integer.toString(element.getCenter().getX()));
					delete.getTextY().setText(Integer.toString(element.getCenter().getY()));
					delete.getTextInner().setText(Integer.toString(element.getInnerRadius()));
					delete.getTextOuter().setText(Integer.toString(element.getRadius()));
					delete.setVisible(true);
					if (delete.isOK == true) {
						dlm.remove(0);
					}
				} else {
					JOptionPane.showMessageDialog(null, "List is empty", "Massage", JOptionPane.ERROR_MESSAGE);
				}
				delete.getTextX().setEditable(true);
				delete.getTextY().setEditable(true);
				delete.getTextInner().setEditable(true);
				delete.getTextOuter().setEditable(true);
			}
		});
		btnDelete.setBounds(279, 242, 89, 23);
		contentPane.add(btnDelete);
	}
}