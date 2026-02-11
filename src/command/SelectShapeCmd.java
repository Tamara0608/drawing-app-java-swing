package command;

import Geometry.Shape;

public class SelectShapeCmd implements Command {

	private Shape shape;
	private boolean oldSelected;
	private boolean newSelected;

	public SelectShapeCmd(Shape shape, boolean newSelected) {
		this.shape = shape;
		this.newSelected = newSelected;
	}

	@Override
	public void execute() {

		oldSelected = shape.isSelected();
		shape.setSelected(newSelected);
	}

	@Override
	public void unexecute() {

		shape.setSelected(oldSelected);
	}

	@Override
	public String toString() {
		return "OP:SELECT" + " | TYPE:" + LogFmt.kind(shape) + " | ID:" + LogFmt.id(shape) + " | SELECTED:"
				+ newSelected + " | DRAW:" + LogFmt.draw(shape);
	}
}
