
package creatures;

/**
 *
 * @author szvidzwa
 */
import huglife.*;
import java.awt.Color;
import java.util.Map;

public class Rock extends Creature {

    public Rock() {
        super("rock");
    }

    public Color color() {
        return Color.GRAY;
    }

    public void move() {
        // Rocks don't move
    }

    public void attack(Creature c) {
        // Rocks don't attack
    }

    public Creature replicate() {
        // Rocks don't replicate
        return null;
    }

    public void stay() {
        // Rocks stay still
    }

    public Action chooseAction(Map<Direction, Occupant> neighbors) {
        // Rocks do nothing
        return new Action(Action.ActionType.STAY);
    }
}
