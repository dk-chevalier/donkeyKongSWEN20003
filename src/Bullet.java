import bagel.Image;
import bagel.util.Rectangle;

/** Bullet object stores the state and handles functionality of bullets that are shot
 * extends GameObject (requiring it to implement doesEntityIntersect() method) and implements
 * HorizontallyMoveable, as it handles left/right movement
 */
public class Bullet extends GameObject implements HorizontallyMoveable{
    private static final String DEFAULT_LEFT_IMAGE = "res/bullet_left.png";
    private static final String DEFAULT_RIGHT_IMAGE = "res/bullet_right.png";
    private static final double DEFAULT_SPEED = 3.8;
    private static final int DEFAULT_MAX_MOVE = 300;

    private final double speed;
    private final double finalXCoord;

    private final boolean isFacingLeft;

    /** Constructor - sets initial state of the created bullet with given coordinates, direction
     * and also calculates and stores what will be the final x coordinate of the bullet (i.e. where rendering will stop)
     *
     * @param xCoord - double representing initial x coordinate of the bullet
     * @param yCoord - double representing initial y coordinate of the bullet
     * @param isFacingLeft - boolean indicating whether bullet is facing left
     */
    public Bullet(double xCoord, double yCoord, boolean isFacingLeft) {
        super(xCoord, yCoord, isFacingLeft ? new Image(DEFAULT_LEFT_IMAGE) : new Image(DEFAULT_RIGHT_IMAGE));

        this.speed = DEFAULT_SPEED;
        this.isFacingLeft = isFacingLeft;

        this.finalXCoord = this.isFacingLeft ? this.getxCoord() - DEFAULT_MAX_MOVE : this.getxCoord() + DEFAULT_MAX_MOVE;
    }

    /** Getter for accessing boolean indicating whether bullet is facing left
     *
     * @return - boolean indicating whether bullet is facing left
     */
    public boolean getIsFacingLeft() {
        return this.isFacingLeft;
    }

    /** Getter for accessing the calculated final x coordinate of the bullet (i.e. where it will stop rendering)
     *
     * @return - double indicating final x coordinate of the bullet
     */
    public double getFinalXCoord() {
        return finalXCoord;
    }


    /** Check whether the given entity has hit Donkey Kong
     *
     * @param entity - bounding box of entity to check whether it has hit Donkey Kong (generally entity is Mario)
     * @return - boolean of whether entity has hit Donkey Kong
     */
    @Override
    public boolean doesEntityIntersect(Rectangle entity) {
        this.setBoundingBox();
        return  entity.intersects(this.getBoundingBox());
    }

    public void makeNextMovement(int screenWidth) {
        if (this.isFacingLeft) {
            this.moveLeft();
        } else {
            this.moveRight(screenWidth);
        }
        this.setBoundingBox();
    }

    /** Performs necessary checks to make sure bullet can move left
     * if so, update x coordinate
     */
    @Override
    public void moveLeft() {
        // update current x coordinate according to bullet speed (i.e. how many pixels can move per frame)
        this.setxCoord(this.getxCoord() - this.speed);
    }

    /** Performs necessary checks to make sure bullet can move right
     * updates x coordinate
     *
     * @param screenWidth - integer of gameplay screens width
     */
    @Override
    public void moveRight(int screenWidth) {
        // update current x coordinate according to bullet speed (i.e. how many pixels can move per frame)
        this.setxCoord(this.getxCoord() + this.speed);
    }

}
