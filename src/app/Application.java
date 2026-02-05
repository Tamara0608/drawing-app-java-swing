package app;

import controller.DrawingController;
import model.DrawingModel;
import view.DrawingFrame;
import view.DrawingView;

public class Application {
    public static void main(String[] args) {

    	DrawingModel model = new DrawingModel();
    	DrawingFrame frame = new DrawingFrame();

    	DrawingView view = new DrawingView(model);
    	frame.setView(view);              

    	DrawingController controller = new DrawingController(model, frame);
    	frame.setController(controller);

    	frame.setVisible(true);

    }
}
