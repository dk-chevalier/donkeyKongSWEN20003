import bagel.Image;
import bagel.util.Rectangle;

/** abstract class extending GameEntity class and implementing Gravity (thus children are effected by and simulate gravity)
 * handles a lot of core state for children classes and a lot of functionality around gravity, landing on platforms, and
 * interaction with ladders
 */
public abstract class Character extends GameEntity implements Gravity{

    private double verticalVelocity;
    private double maxFallSpeed;

    private double gravity;

    private boolean currentlyOnPlatform;
    private Rectangle currentPlatformBoundingBox;

    private boolean currentlyOnLadder;
    private Rectangle currentLadderBoundingBox;

    /** Constructor - sets some of the core state for subclasses, passing coordinates further up to the superclass
     * of GameEntity, but setting the maxFallSpeed here and the initial vertical velocity of the created Character
     *
     * @param xCoord - double representing initial x coordinate
     * @param yCoord - double representing initial y coordinate
     * @param currentImage - String indicating access path to the current image
     * @param maxFallSpeed - double indicating the fastest this Character can fall
     */
    public Character(double xCoord, double yCoord, String currentImage,  double maxFallSpeed) {
        super(xCoord, yCoord, new Image(currentImage));
        this.maxFallSpeed = maxFallSpeed;
        this.verticalVelocity = 0;

    }

    /** Getter for accessing this characters rate of gravity
     *
     * @return - double representing the rate of gravity that effects this character
     */
    public double getGravity() {
        return gravity;
    }

    /** Setter to set the rate of gravity that effects this character
     *
     * @param gravity - double representing what gravity rate should affect this character
     */
    public void setGravity(double gravity) {
        this.gravity = gravity;
    }

    /** Getter to access the current vertical velocity of this character
     *
     * @return - double representing the current vertical velocity of this character
     */
    public double getVerticalVelocity() {
        return verticalVelocity;
    }

    /** Setter to set the vertical velocity of this character
     *
     * @param verticalVelocity - double representing what the vertical velocity should be set to
     */
    public void setVerticalVelocity(double verticalVelocity) {
        this.verticalVelocity = verticalVelocity;
    }

    /** Getter for accessing max fall speed of this character
     *
     * @return - double representing the max fall speed of this character
     */
    public double getMaxFallSpeed() {
        return maxFallSpeed;
    }

    /** Getter for accessing boolean of whether entity is currently on a ladder
     *
     * @return - boolean indicating whether character is on a ladder
     */
    public boolean getCurrentlyOnLadder() {
        return currentlyOnLadder;
    }

    /** getter for accessing the bounding box of the current ladder that character is on
     *
     * @return - Rectangle of bounding box of the ladder that character is currently on
     */
    public Rectangle getCurrentLadderBoundingBox() {
        return currentLadderBoundingBox;
    }

    /** getter for accessing boolean of whether character is currently on a platform
     *
     * @return - boolean indicating whether character is currently on a platform
     */
    public boolean getCurrentlyOnPlatform() {
        return currentlyOnPlatform;
    }

    /** getter for accessing Rectangle bounding box of the platform that character is currently on
     *
     * @return - Rectangle bounding box of the platform that character is currently on
     */
    public Rectangle getCurrentPlatformBoundingBox() {
        return currentPlatformBoundingBox;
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
        if (!this.currentlyOnPlatform && platform.doesEntityIntersect(this.getBoundingBox()) && !this.currentlyOnLadder) {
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

    /** checks whether current entity is on the given ladder (i.e. it intersects appropriately with it)
     * if so, updates necessary internal attributes appropriately
     *
     * @param ladder - Ladder object that we are checking whether the entity appropriately intersects with
     */
    public void isOnLadder(Ladder ladder) {
        // isOnLadder is only explicitly used by Mario, but sets necessary state for `simulateGravity` to work
        // also, if in future other characters (e.g. Donkey Kong) should be able to use ladders I can allow for that
        this.setBoundingBox();

        // if entity's state doesn't believe it is on a ladder, but entity appropriately intersects with the ladder
        // then change state such that he is on a ladder
        if (!this.currentlyOnLadder && ladder.doesEntityIntersect(this.getBoundingBox())) {
            this.currentLadderBoundingBox = ladder.getBoundingBox();
            this.currentlyOnLadder = true;

            // if ladder we are currently viewing is one mario's state believes he is on, but he no longer intersects
            // appropriately with it, then change state such that he is no longer on a ladder
            // (this.currentLadderBoundingBox is merely reference, so == is fine)
        } else if (this.currentLadderBoundingBox == ladder.getBoundingBox() &&
                !ladder.doesEntityIntersect(this.getBoundingBox())) {
            this.currentLadderBoundingBox = null;
            this.currentlyOnLadder = false;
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

        // if currently on ladder, don't apply gravity
        if (this.currentlyOnLadder) {
            this.verticalVelocity = 0;
            return;
        }

        // if not on platform or ladder, implement gravity simulation
        this.verticalVelocity = Math.min(this.verticalVelocity + this.gravity, this.maxFallSpeed);

        this.setyCoord(this.getyCoord() + this.verticalVelocity);
        this.setBottomY(this.calcBottomY());
    }

}
