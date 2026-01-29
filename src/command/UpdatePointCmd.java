package command;

import Geometry.Point;

public class UpdatePointCmd implements Command {
    private Point oldState;  
    private Point newState;   
    private Point tempState;  

    public UpdatePointCmd(Point oldState, Point newState) {
        this.oldState = oldState;
        this.newState = newState;
    }

    @Override
    public void execute() {
    	
    	tempState = oldState.clone();

        // 2. Menjamo staru tačku vrednostima iz nove
        oldState.setX(newState.getX());
        oldState.setY(newState.getY());
        oldState.setColor(newState.getColor());
    }

    @Override
    public void unexecute() {
        // Vraćamo vrednosti iz tempState-a
        oldState.setX(tempState.getX());
        oldState.setY(tempState.getY());
        oldState.setColor(tempState.getColor());
    }
    
    @Override
    public String toString() {
        return "Updated Point: " + tempState.toString() + " -> " + newState.toString();
    }
}