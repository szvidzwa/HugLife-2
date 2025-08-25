
package creatures;


/**
 *
 * @author szvidzwa
 */
import huglife.*;
import java.awt.Color;
import java.util.Map;
import java.util.List;

public class Butterfly extends Creature {

    public Butterfly() {
        super("butterfly");
    }

    public Color color() {
        return Color.YELLOW;
    }

    public void move() {
        // Butterfly flies randomly
        Direction dir = Direction.random();
        if (dir != null) {
            energy -= 0.1; // Flying consumes energy
        }
    }

    public void attack(Creature c) {
        // Butterflies don't attack
    }

    public Butterfly replicate() {
        // Create and return a new Butterfly
        return new Butterfly();
    }

    public void stay() {
        // Butterflies stay still
    }

    public Action chooseAction(Map<Direction, Occupant> neighbors) {
        // Butterfly flies randomly
        Direction dir = Direction.random();
        if (dir != null) {
            return new Action(Action.ActionType.MOVE, dir);
        } else {
            return new Action(Action.ActionType.STAY);
        }
    }
}