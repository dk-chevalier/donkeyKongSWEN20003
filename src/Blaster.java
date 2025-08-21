import bagel.Image;
import bagel.util.Rectangle;

/** Blaster extends GameObject, which means it handles checking whether a given entity intersects with it
 * also handles its own state, such as how many bullets it has, and functionality such as reloading and shooting bullets
 */
public class Blaster extends GameObject{
    private static final String DEFAULT_IMAGE = "res/blaster.png";
    private static final int DEFAULT_NUM_BULLETS = 5;

    private int bulletsRemaining;

    /** Constructor - sets initial state according to default values and given coordinates
     *
     * @param xCoord - double representing the starting x coordinate of the blaster
     * @param yCoord - double representing the starting y coordinate of the blaster
     */
    public Blaster(double xCoord, double yCoord){
        super(xCoord, yCoord, new Image(DEFAULT_IMAGE));

        this.bulletsRemaining = DEFAULT_NUM_BULLETS;
    }

    /** Getter for accessing the remaining number of bullets
     *
     * @return - int representing how many bullets are left in the blaster
     */
    public int getBulletsRemaining() {
        return bulletsRemaining;
    }

    /** functionality to add to the amount of bullets remaining
     *
     * @param additionalBullets - int indicating how many bullets should be added to the remaining bullets
     */
    public void reload(int additionalBullets) {
        this.bulletsRemaining += additionalBullets;
    }

    /** shoot a bullet, which will begin at the given x and y coordinates, and will use isFacingLeft boolean
     * to know which way it is facing, and shoot the bullet in the appropriate direction
     *
     * @param xCoord - double representing the initial x coordinate of the bullet to be fired
     * @param yCoord - double representing the initial y coordinate of the bullet to be fired
     * @param isFacingLeft - boolean indicating whether the bullet is to be facing left
     * @return - Bullet which was shot
     */
    public Bullet shoot(double xCoord, double yCoord, boolean isFacingLeft) {
        this.bulletsRemaining -= 1;
        return new Bullet(xCoord, yCoord, isFacingLeft);
    }

    /** returns a boolean  indicating whether the given entity intersects appropriately with the blaster
     *
     * @param entity - Rectangle bounding box object of a given entity with which to check whether that entity intersects
     *               with the blaster
     * @return - boolean indicating whether given entity intersects with the blaster
     */
    public boolean doesEntityIntersect(Rectangle entity) {
        return entity.intersects(this.getBoundingBox());
    }
}
