package Geometry;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class FrmSort extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FrmSort frame = new FrmSort();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public FrmSort() {
		setTitle("Tamara Lackovic IT64-2023");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		DefaultListModel<Donut> dlm = new DefaultListModel<Donut>();
		JList<Donut> listSort = new JList<>(dlm);
		listSort.setBounds(10, 11, 418, 220);
		contentPane.add(listSort);

		JButton  btnAdd = new JButton("ADD");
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

		JButton btnSort = new JButton("Sort");
		btnSort.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				List<Donut> temp = new ArrayList();
				for (int i = 0; i < dlm.getSize(); i++) {
					temp.add(dlm.elementAt(i));
				}
				temp.sort(Comparator.comparing(Donut::area).reversed());
				dlm.clear();
				for (int i = 0; i < temp.size(); i++) {
					dlm.addElement(temp.get(i));
				}
			}
		});

		btnSort.setBounds(279, 242, 89, 23);
		contentPane.add(btnSort);
	}

}
