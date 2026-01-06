package view;

import java.awt.Color;
import java.awt.Graphics;

import javax.swing.JPanel;

import model.DrawingModel;

public class DrawingView extends JPanel {

    private static final long serialVersionUID = 1L;

    private DrawingModel model;

    public DrawingView(DrawingModel model) {
        this.model = model;
        setBackground(Color.WHITE);
    }

    public DrawingModel getModel() {
        return model;
    }

    public void setModel(DrawingModel model) {
        this.model = model;
        repaint();
    }

    @Override
	public void paint(Graphics g) {
        super.paint(g);

        for (int i = 0; i < model.size(); i++) {
            model.get(i).draw(g);
        }
    }
}
