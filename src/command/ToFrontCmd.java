package command;

import Geometry.Shape;
import model.DrawingModel;
import java.util.Collections;

public class ToFrontCmd implements Command {

	private DrawingModel model;
	private Shape shape;
	private int oldIndex;
	private int newIndex;

	public ToFrontCmd(DrawingModel model, Shape shape) {
		this.model = model;
		this.shape = shape;
	}

	@Override
	public void execute() {
		oldIndex = model.getShapes().indexOf(shape);
		if (oldIndex < model.getShapes().size() - 1) {

			Collections.swap(model.getShapes(), oldIndex, oldIndex + 1);
			newIndex = model.getShapes().indexOf(shape);

		}
	}

	public void unexecute() {
		if (oldIndex >= 0 && oldIndex < model.getShapes().size() - 1) {
			Collections.swap(model.getShapes(), oldIndex + 1, oldIndex);
		}
	}

	@Override
	public String toString() {
		return "OP:TO_FRONT" + " | TYPE:" + LogFmt.kind(shape) + " | ID:" + LogFmt.id(shape) + " | DATA:"
				+ LogFmt.data(shape) + " | FROM_INDEX:" + oldIndex + " | TO_INDEX:" + newIndex + " | DRAW:"
				+ LogFmt.draw(shape);
	}

}
