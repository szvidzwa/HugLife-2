
package creatures;

/**
 *
 * @author szvidzwa
 */
import huglife.*;
import java.awt.Color;
import java.util.Map;
import java.util.List;

public class Flytrap extends Creature {

    public Flytrap() {
        super("flytrap");
    }

    public Color color() {
        return Color.GREEN;
    }

    public void move() {
        // Flytraps don't move
    }

    public void attack(Creature c) {
        // Flytraps eat nearby creatures
        if (c != null) {
            c.energy = 0; // Kill the creature
        }
    }

    public Creature replicate() {
        // Flytraps don't replicate
        return null;
    }

    public void stay() {
        // Flytraps stay still
    }

    public Action chooseAction(Map<Direction, Occupant> neighbors) {
        // Flytraps attack nearby creatures
        List<Direction> creatures = getNeighborsOfType(neighbors, "creature");
        if (!creatures.isEmpty()) {
            return new Action(Action.ActionType.ATTACK, creatures.get(0));
        } else {
            return new Action(Action.ActionType.STAY);
        }
    }
}