import bagel.Image;
import bagel.util.Rectangle;

/** Platform extends GameObject, thus implementing Intersectable
 * has a default path to an Image for platforms, and handles checking whether an
 * entity intersects appropriately with a Platform
 */
public class Platform extends GameObject {
    private static final String DEFAULT_IMAGE = "res/platform.png";

    /** Constructor - uses given coordinates as initial state of Platform, passing them to superclass constructor in
     * GameObject along with a default image path
     *
     * @param xCoord - double representing initial x coordinate of Platform
     * @param yCoord - double representing initial y coordinate of Platform
     */
    public Platform(double xCoord, double yCoord) {
        super(xCoord, yCoord, new Image(DEFAULT_IMAGE));
    }

    /** method for updating Platform
     * really just draws the Platform to screen currently, as Platforms do not need updating currently
     */
    public void update() {
        // draw platform
        this.drawEntity();
    }

    /** checks whether given entity intersects with the platform in the appropriate way
     * (i.e. whether the bottom/feet of the entity intersect with it)
     *
     * @param entity - bounding box of a given entity
     * @return - boolean of whether given entity appropriately intersects this platform
     */
    @Override
    public boolean doesEntityIntersect(Rectangle entity) {
        return  this.getBoundingBox().intersects(entity.bottomRight()) || this.getBoundingBox().intersects(entity.bottomLeft());
    }
}
