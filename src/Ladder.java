import bagel.Image;
import bagel.util.Point;
import bagel.util.Rectangle;

/** Ladder extends GameObject and implements Gravity
 * manages state and handles functionality for updating state, e.g. simulating gravity on ladder
 * checking whether given entity intersects with ladder, and placing ladder ontop of a platform
 */
public class Ladder extends GameObject implements Gravity{
    private static final String DEFAULT_IMAGE = "res/ladder.png";
    private static final double DEFAULT_MAX_FALL = 5;
    private static final double DEFAULT_GRAVITY = 0.25;

    private boolean currentlyOnPlatform;
    private Rectangle currentPlatformBoundingBox;
    private double gravity;

    private final double maxFallSpeed;
    private double verticalVelocity;

    /** Constructor - creates Ladder object, setting initial state according to given coordinates and default values
     *
     * @param xCoord - double representing initial x coordinate of Ladder
     * @param yCoord - double representing initial y coordinate of Ladder
     */
    public Ladder(double xCoord, double yCoord) {
        super(xCoord, yCoord, new Image(DEFAULT_IMAGE));


        this.verticalVelocity = 0;
        this.maxFallSpeed = DEFAULT_MAX_FALL;
        this.gravity = DEFAULT_GRAVITY;
    }

    /** takes Platform[] array as an argument and updates state of Ladder object by simulating gravity (if
     * it isn't currently on a platform) drawing the Ladder to the screen, and checking if the ladder is on a
     * platform
     *
     * @param platforms - Platform[] array to check whether Ladder is on any of the platforms
     */
    public void update(Platform[] platforms) {

        // iterate through ladders, if they aren't yet on platforms, place them on platforms appropriately
        // then draw ladders and check whether mario is on a ladder
        if(!this.getCurrentlyOnPlatform()) {
            this.simulateGravity();
        }
        this.drawEntity();

        // if barrel isn't currently on a platform, run placeOnPlatform() function
        // which will check if it intersects with a platform, and if it does,
        // will place it ontop of that platform
        if (!this.getCurrentlyOnPlatform()) {
            for (Platform platform: platforms) {
                this.placeOnPlatform(platform);
            }
        }
    }

    /** checks whether this ladder intersects with the given platform
     * LEFT HERE as part of Project 1, as requirements were if ANY part of ladder intersects ANY part of platform
     * place ontop of platform (due to error in properties file/starting position of ladders).
     * This implementation would mean that applying gravity to ladder is pointless, as ladders are always sized
     * to reach from one platform to next above it, so will always be intersecting at least one of them...
     * (Left here as an Ed Discussion comment still said should use this implementation from Project 1 as well...)
     *
     * @param platform - bounding box of a platform
     * @return - boolean of whether ladder intersects with given platform
     */
    private boolean ladderIntersectsPlatform(Rectangle platform) {
        return this.getBoundingBox().intersects(platform);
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

    /** Getter for accessing boolean indicating whether Ladder is currently on a Platform
     *
     * @return - boolean indicating whether Ladder is currently on a Platform
     */
    public boolean getCurrentlyOnPlatform() {
        return this.currentlyOnPlatform;
    }

    /** check whether given entity appropriately intersects with the ladder
     * i.e. its centre is between the left/right bounds of the ladder and its
     * top/bottom coordinates are appropriately in contact with the ladder
     *
     * @param entity - bounding box of a given entity
     * @return - boolean of whether entity appropriately intersects with the ladder
     */
    @Override
    public boolean doesEntityIntersect(Rectangle entity) {
        double entityX = entity.centre().x;
        // return boolean of whether:
        // entity's centre x coord is within bounds of ladders x coords (i.e. within the left most coordinate and right most coordinate of ladder
        // as well as whether entity's top coordinate is above or in line with the ladders bottom coordinate
        // as well as whether entity's bottom coordinate is below or in line with ladders top coordinate
        // only if all these are true, return true
        return (this.getBoundingBox().left() <= entityX) &&
                (this.getBoundingBox().right() >= entityX) &&
                (this.getBoundingBox().bottom() >= entity.top()) &&
                (this.getBoundingBox().top() <= entity.bottom());
    }



    /** Gravity simulation takes argument of the rate of gravity, and calculates how many pixels
     * to move the entity down this frame
     */
    public void simulateGravity() {
        // if currently on a platform, don't apply gravity
        if (this.currentlyOnPlatform) {
            this.verticalVelocity = 0;
            return;
        }

        // if not on platform, implement gravity simulation
        // calculate what verticalVelocity becomes
        this.verticalVelocity = Math.min(this.verticalVelocity + this.gravity, this.maxFallSpeed);

        // update ladder's y coordinate appropriately according to new verticalVelocity
        this.setyCoord(this.getyCoord() + this.verticalVelocity);

    }

}


