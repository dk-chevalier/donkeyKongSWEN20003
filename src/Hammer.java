import bagel.Image;
import bagel.util.Rectangle;

/** Hammer class extends GameObject, and manages state and funcitonality of state updates for Hammer objects
 * thought it merely uses all of this functionality from GameObject
 * only adds method to check whether a given entity's Rectangle bounding box intersects with the Hammer, and
 * stores the default Image path for a Hammer
 */
public class Hammer extends GameObject {
    private static final String DEFAULT_IMAGE = "res/hammer.png";

    /** Constructor - uses given coordinates to set initial state of the Hammer by passing it to superclass (GameObject)
     * constructor, along with passing an Image created from Hammer's default image file path
     *
     * @param xCoord - double representing initial x coordinate of the Hammer
     * @param yCoord - double representing initial y coordinate of the Hammer
     */
    public Hammer(double xCoord, double yCoord) {
        super(xCoord, yCoord, new Image(DEFAULT_IMAGE));
    }

    /** checks whether given entity has come into contact with the Hammer
     *
     * @param entity - bounding box of entity (should be Mario in current game setup)
     * @return - boolean of if entity is touching the Hammer
     */
    @Override
    public boolean doesEntityIntersect(Rectangle entity) {
        return entity.intersects(this.getBoundingBox());
    }
}
