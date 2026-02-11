package command;

import Geometry.Shape;
import model.DrawingModel;

public class RemoveShapeCmd implements Command {

	private DrawingModel model;
	private Shape shape;
	private int oldIndex = -1;

	public RemoveShapeCmd(DrawingModel model, Shape shape) {
		this.model = model;
		this.shape = shape;
	}

	@Override
	public void execute() {
		oldIndex = model.getShapes().indexOf(shape);
		if (oldIndex == -1)
			return;

		model.getShapes().remove(oldIndex);
	}

	@Override
	public void unexecute() {
		if (oldIndex == -1)
			return;
		int idx = Math.max(0, Math.min(oldIndex, model.getShapes().size()));
		model.getShapes().add(idx, shape);
	}

	@Override
	public String toString() {
		return "OP:REMOVE" + " | TYPE:" + LogFmt.kind(shape) + " | ID:" + LogFmt.id(shape) + " | DATA:"
				+ LogFmt.data(shape) + " | DRAW:" + LogFmt.draw(shape);
	}

}
