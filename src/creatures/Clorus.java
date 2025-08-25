
package creatures;
import huglife.*;

import java.awt.Color;
import java.util.Map;
/**
 *
 * @author szvidzwa
 */
public class Clorus extends Creature {
    /** Red color component for Clorus */
    private static final int RED = 34;
    /** Green color component for Clorus */
    private static final int GREEN = 0;
    /** Blue color component for Clorus */
    private static final int BLUE = 231;

    /** Probability of replicating when energy is greater than one. */
    private static final double REPLICATE_PROBABILITY = 0.5;

    /** Creates a Clorus with energy equal to E. */
    public Clorus(double e) {
        super("clorus");
        energy = e;
    }

    /** Creates a Clorus with energy equal to 1. */
    public Clorus() {
        this(1);
    }

    /** Returns the color of the Clorus. */
    public Color color() {
        return new Color(RED, GREEN, BLUE);
    }

    /** Cloruses lose 0.03 units of energy on a MOVE action. */
    public void move() {
        energy -= 0.03;
        if (energy < 0) {
            energy = 0;
        }
    }

    /** Cloruses lose 0.01 units of energy on a STAY action. */
    public void stay() {
        energy -= 0.01;
        if (energy < 0) {
            energy = 0;
        }
    }

    /** Cloruses gain the energy of the attacked creature. */
    public void attack(Creature c) {
        energy += c.energy();
    }

    /** Cloruses replicate, keeping 50% of their energy. */
    public Clorus replicate() {
        double offspringEnergy = energy * 0.5;
        energy *= 0.5;
        return new Clorus(offspringEnergy);
    }

    /** Cloruses take actions based on their neighbors. */
    public Action chooseAction(Map<Direction, Occupant> neighbors) {
        // If no empty squares, STAY
        if (!neighbors.containsValue("empty")) {
            return new Action(Action.ActionType.STAY);
        }
        // If any Plips are seen, ATTACK one of them randomly
        if (neighbors.containsValue("plip")) {
            for (Direction dir : neighbors.keySet()) {
                if (neighbors.get(dir).name().equals("plip")) {
                    return new Action(Action.ActionType.ATTACK, dir);
                }
            }
        }
        // If energy > 1, REPLICATE
        if (energy > 1.0 && Math.random() < REPLICATE_PROBABILITY) {
            for (Direction dir : neighbors.keySet()) {
                if (neighbors.get(dir).name().equals("empty")) {
                    return new Action(Action.ActionType.REPLICATE, dir);
                }
            }
        }
        // MOVE to a random empty square
        for (Direction dir : neighbors.keySet()) {
            if (neighbors.get(dir).name().equals("empty")) {
                return new Action(Action.ActionType.MOVE, dir);
            }
        }
        // If none of the above conditions are met, STAY
        return new Action(Action.ActionType.STAY);
    }
}