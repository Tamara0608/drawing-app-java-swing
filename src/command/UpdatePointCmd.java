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
        // 1. Čuvamo trenutno stanje stare tačke pre izmene
        tempState = new Point(oldState.getX(), oldState.getY(), oldState.getColor());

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
}