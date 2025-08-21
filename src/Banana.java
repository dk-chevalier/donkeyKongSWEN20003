import bagel.Image;
import bagel.util.Rectangle;

/** Banana object stores the state and handles functionality of bananas that are thrown
 * extends GameObject (requiring it to implement doesEntityIntersect() method) and implements
 * HorizontallyMoveable, as it handles left/right movement
 */
public class Banana extends GameObject implements HorizontallyMoveable{
    private static final String DEFAULT_IMAGE = "res/banana.png";
    private static final double DEFAULT_SPEED = 1.8;
    private static final int DEFAULT_MAX_MOVE = 300;

    private double speed;
    private double finalXCoord;
    private boolean isFacingLeft;

    /** Constructor - sets the initial state of the Banana, and calculates how far the banana will travel
     * after being thrown
     *
     * @param xCoord - double representing the x coordinate of the Bananas starting position
     * @param yCoord - double representing the y coordinate of the Bananas starting position
     * @param isFacingLeft - boolean giving which direction the banana is facing and thus will move
     */
    public Banana(double xCoord, double yCoord, boolean isFacingLeft){
        super(xCoord, yCoord, new Image(DEFAULT_IMAGE));
        this.isFacingLeft = isFacingLeft;
        this.speed = DEFAULT_SPEED;

        // calculate and store the xCoord that the banana will cease to exist (as it has reached how far it can be thrown)
        this.finalXCoord = this.isFacingLeft ? this.getxCoord() - DEFAULT_MAX_MOVE : this.getxCoord() + DEFAULT_MAX_MOVE;

    }

    /** getter for accessing the direction that the bananas is facing and thus shall move
     *
     * @return - boolean that says whether banana is facing left (if not it is facing right)
     */
    public boolean getIsFacingLeft() {
        return this.isFacingLeft;
    }

    /** getter for accessing the final x coordinate of the banana (i.e. before it stops rendering/existing)
     *
     * @return - double representing the final x coordinate of the banana
     */
    public double getFinalXCoord() {
        return finalXCoord;
    }


    /** Check whether the given entity has hit banana
     *
     * @param entity - bounding box of entity to check whether it has hit banana (generally entity is Mario)
     * @return - boolean of whether entity has hit banana
     */
    @Override
    public boolean doesEntityIntersect(Rectangle entity) {
        return  entity.intersects(this.getBoundingBox());
    }

    /** Helper function that checks which way the banana is facing and then makes the appropriate next movement
     * (i.e. left/right)
     *
     * @param screenWidth - int representing the size of the width of the screen (really tells us the largest x coordinate
     *                    possible onscreen)
     */
    public void makeNextMovement(int screenWidth) {
        // check whether banana is facing left, if so move to the left, otherwise move to the right
        if (this.isFacingLeft) {
            this.moveLeft();
        } else {
            this.moveRight(screenWidth);
        }

        // recalculate the bounding box
        this.setBoundingBox();
    }

    /** Performs necessary checks to make sure banana can move left
     * if so, update x coordinate
     */
    @Override
    public void moveLeft() {
        // update current x coordinate according to banana speed (i.e. how many pixels can move per frame)
        this.setxCoord(this.getxCoord() - this.speed);
    }

    /** Performs necessary checks to make sure banana can move right
     * updates x coordinate
     *
     * @param screenWidth - integer of gameplay screens width
     */
    @Override
    public void moveRight(int screenWidth) {
        // update current x coordinate according to banana speed (i.e. how many pixels can move per frame)
        this.setxCoord(this.getxCoord() + this.speed);
    }
}
