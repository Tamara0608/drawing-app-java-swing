package command;

import java.util.Collections;

import Geometry.Shape;
import model.DrawingModel;

public class ToBackCmd implements Command {

	private DrawingModel model;
	private Shape shape;
	private int oldIndex;
	private int newIndex;

	public ToBackCmd(DrawingModel model, Shape shape) {
		this.model = model;
		this.shape = shape;
	}

	@Override
	public void execute() {
		oldIndex = model.getShapes().indexOf(shape);

		if (oldIndex > 0) {
			Collections.swap(model.getShapes(), oldIndex, oldIndex - 1);
			newIndex = model.getShapes().indexOf(shape);
		}
	}

	@Override
	public void unexecute() {
		if (oldIndex > 0) {
			Collections.swap(model.getShapes(), oldIndex - 1, oldIndex);
		}
	}

	@Override
	public String toString() {
		return "OP:TO_BACK" + " | TYPE:" + LogFmt.kind(shape) + " | ID:" + LogFmt.id(shape) + " | DATA:"
				+ LogFmt.data(shape) + " | FROM_INDEX:" + oldIndex + " | TO_INDEX:" + newIndex + " | DRAW:"
				+ LogFmt.draw(shape);
	}

}
