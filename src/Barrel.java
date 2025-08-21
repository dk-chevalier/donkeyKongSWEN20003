import bagel.Image;
import bagel.util.Rectangle;

/**
 * Barrel extends GameObject and implements Gravity
 * keeps track of different scores associated with barrels, and functionality to check whether
 * an entity has hit or jumped over the barrel, as well as simulating gravity
 */
public class Barrel extends GameObject implements Gravity{
    // below default values are only used to set values of associated variables
    // this allows possibility to implement ability to override/change some of these values
    // in a settings menu (for example) in a future implementation
    private static final String DEFAULT_IMAGE = "res/barrel.png";
    private static final double DEFAULT_MAX_FALL = 5;
    private static final int DEFAULT_JUMP_OVER_SCORE = 30;
    private static final int DEFAULT_SMASH_SCORE = 100;
    private static final double DEFAULT_GRAVITY = 0.4;

    private final double maxFallSpeed;
    private final double gravity;

    private final int jumpOverScore;
    private final int smashScore;

    private double verticalVelocity;

    private boolean currentlyOnPlatform;
    private Rectangle currentPlatformBoundingBox;

    /** Constructor - sets the initial state of the Barrel using given coordinates and DEFAULT values
     * (allows possibility of creating another constructor that accepts more arguments to override these DEFAULTS)
     *
     * @param xCoord - double representing the x coordinate of the Barrels starting position
     * @param yCoord - double representing the y coordinate of the Barrels starting position
     */
    public Barrel(double xCoord, double yCoord) {
        super(xCoord, yCoord, new Image(DEFAULT_IMAGE));

        this.jumpOverScore = DEFAULT_JUMP_OVER_SCORE;
        this.smashScore = DEFAULT_SMASH_SCORE;
        this.maxFallSpeed = DEFAULT_MAX_FALL;
        this.gravity = DEFAULT_GRAVITY;
        this.verticalVelocity = 0;
    }

    /** updates the state of the barrel by running gravity simulation on it and also checking if the barrel
     * is on a platform (by checking against the given Platform[] array)
     * also draws the barrels to the screen
     *
     * @param platforms - Platform[] array which is used to check whether a barrel has landed upon a platform
     */
    public void update(Platform[] platforms) {
        // simulate gravity on barrels (so they fall)
        this.simulateGravity();
        this.drawEntity();

        // if barrel isn't currently on a platform, run placeOnPlatform() function
        // which will check if it intersects with a platform, and if it does,
        // will place it ontop of that platform
        for (Platform platform: platforms) {
            if (!this.getCurrentlyOnPlatform()) {
                this.placeOnPlatform(platform);
            }
        }
    }

    /** Getter for accessing boolean of whether this entity is on a platform
     *
     * @return - boolean of whether entity is on a platform
     */
    public boolean getCurrentlyOnPlatform() {
        return this.currentlyOnPlatform;
    }

    /** Getter for accessing the score a player should receive for successfully jumping over this barrel
     *
     * @return - int indicating the score a player receives for jumping over this barrel
     */
    public int getJumpOverScore() {
        return this.jumpOverScore;
    }

    /** Getter for accessing the score a player should receive for smashing this barrel
     *
     * @return - int indicating the score a player receives for smashing this barrel
     */
    public int getSmashScore() {
        return this.smashScore;
    }

    /** Check whether given entity intersects with the barrel (i.e. given entity has hit the barrel)
     *
     * @param entity - a given entity's bounding box (a Rectangle object from babel library)
     * @return - boolean of whether entity hit the barrel
     */
    public boolean doesEntityIntersect(Rectangle entity) {
        return  entity.intersects(this.getBoundingBox());
    }

    /** Using given parameters will check whether the entity these parameters are associated with has successfully
     * jumped over the barrel
     *
     * @param prevXCoord - previous x coordinate of entity jumping over barrel
     * @param currentXCoord - current x coordinate of entity jumping over barrel
     * @param bottomYCoord - bottom y coordinate of entity jumping over barrel
     * @param maxJumpHeight - maximum jump height of the entity jumping over barrel
     * @return - boolean of whether entity successfully jumped over the barrel
     */
    public boolean hasEntityJumpedOver(double prevXCoord, double currentXCoord, double bottomYCoord, double maxJumpHeight) {
        // check whether entity has passed above the barrel via previous and current x coordinates of entity
        // (regardless of height)
        boolean hasPassedAbove = (prevXCoord >= this.getxCoord() && currentXCoord <= this.getxCoord()) ||
                (prevXCoord <= this.getxCoord() && currentXCoord >= this.getxCoord());

        // check whether y coordinate of entity is within the height range of the bottom of the barrel and the top
        // of a jump
        boolean isWithinJumpHeight = (bottomYCoord >= (this.getBoundingBox().bottom() + maxJumpHeight)) && (bottomYCoord <= this.getBoundingBox().bottom());

        // if both of above are true, return true, otherwise return false
        return hasPassedAbove && isWithinJumpHeight;
    }

    /** checks whether current entity should be on the given platform (i.e. it intersects appropriately with it)
     * if so, will move entity to be ontop of the given platform
     *
     * @param platform - Platform object that we are checking whether the entity needs to be placed ontop of
     */
    public void placeOnPlatform(Platform platform) {
        this.setBoundingBox();

        // if entity's state doesn't think it's on a platform, and entity intersects with the given platform,
        // then put entity onto the platform it intersects with
        // Platform class applies the logic, checking that given entity's feet/bottom is what intersects
        if (!this.currentlyOnPlatform && platform.doesEntityIntersect(this.getBoundingBox())) {
            this.currentPlatformBoundingBox = platform.getBoundingBox();
            this.currentlyOnPlatform = true;
            this.setBottomY(this.currentPlatformBoundingBox.top());
            this.setyCoord(this.calcMiddleYFromBottom());
            this.setBoundingBox();

            // if mario doesn't intersect with the given platform (i.e. isn't on it), but the platform we are looking at is the
            // one that he was on, then we should change currentlyOnPlatform to false (because he is no longer on that platform)
        } else if (this.currentPlatformBoundingBox == platform.getBoundingBox() && !platform.doesEntityIntersect(this.getBoundingBox())) {
            this.currentlyOnPlatform = false;
            this.currentPlatformBoundingBox = null;
        }
    }

    /** performs appropriate checks before applying gravity to entity (if necessary), by using given gravity rate
     * to calculate verticalVelocity and adjusting the y coordinates of the entity according to newly calculated
     * verticalVelocity
     */
    @Override
    public void simulateGravity() {

        // if currently on a platform, don't apply gravity
        if (this.currentlyOnPlatform) {
            this.verticalVelocity = 0;
            return;
        }

        // if not on platform or ladder, implement gravity simulation
        this.verticalVelocity = Math.min(this.verticalVelocity + this.gravity, this.maxFallSpeed);

        this.setyCoord(this.getyCoord() + this.verticalVelocity);
        this.setBottomY(this.calcBottomY());
    }


}
