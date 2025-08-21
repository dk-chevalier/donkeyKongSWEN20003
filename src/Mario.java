import bagel.*;
import java.lang.Math;
import java.util.ArrayList;

/** Mario extends Character and implements HorizontallyMoveable
 * class stores and manages the state for Mario object, updating things like Images and coordinates,
 * handling the effects of user input, and managing whether Mario has acquired things like Hammers or
 * Blasters
 */
public class Mario extends Character implements HorizontallyMoveable{
    private static final String DEFAULT_LEFT_IMAGE = "res/mario_left.png";
    private static final String DEFAULT_RIGHT_IMAGE = "res/mario_right.png";
    private static final String DEFAULT_LEFT_HAMMER_IMAGE = "res/mario_hammer_left.png";
    private static final String DEFAULT_RIGHT_HAMMER_IMAGE = "res/mario_hammer_right.png";
    private static final String DEFAULT_LEFT_BLASTER_IMAGE = "res/mario_blaster_left.png";
    private static final String DEFAULT_RIGHT_BLASTER_IMAGE = "res/mario_blaster_right.png";
    private static final double DEFAULT_RUN_SPEED = 3.5;
    private static final double DEFAULT_JUMP_HEIGHT = 5;
    private static final double DEFAULT_CLIMB_SPEED = 2;
    private static final double DEFAULT_MAX_FALL_SPEED = 10;
    private static final double DEFAULT_GRAVITY = 0.2;

    private final Image leftMario;
    private final Image rightMario;
    private final Image leftHammerMario;
    private final Image rightHammerMario;
    private final Image leftBlasterMario;
    private final Image rightBlasterMario;
    private final double runSpeed;
    private final double jumpHeight;
    private final double maxJumpHeight;
    private final double climbSpeed;

    private Blaster blaster;
    private boolean hasBlaster;

    private boolean hasHammer;
    private Hammer hammer;

    private double prevXCoord;
    private boolean isFacingLeft;

    /** Basic constructor that uses default values to create Mario object with initial state based on given
     * coordinates and default values
     *
     * @param xCoord - starting x coordinate for mario
     * @param yCoord - starting y coordinate for mario
     */
    public Mario(double xCoord, double yCoord) {
        super(xCoord, yCoord, DEFAULT_RIGHT_IMAGE,  DEFAULT_MAX_FALL_SPEED);
        this.leftMario = new Image(DEFAULT_LEFT_IMAGE);
        this.rightMario = new Image(DEFAULT_RIGHT_IMAGE);
        this.leftHammerMario = new Image(DEFAULT_LEFT_HAMMER_IMAGE);
        this.rightHammerMario = new Image(DEFAULT_RIGHT_HAMMER_IMAGE);
        this.leftBlasterMario = new Image(DEFAULT_LEFT_BLASTER_IMAGE);
        this.rightBlasterMario = new Image(DEFAULT_RIGHT_BLASTER_IMAGE);

        this.setGravity(DEFAULT_GRAVITY);
        this.runSpeed = DEFAULT_RUN_SPEED;
        this.jumpHeight = DEFAULT_JUMP_HEIGHT;
        this.climbSpeed = DEFAULT_CLIMB_SPEED;
        this.maxJumpHeight = (0 - this.jumpHeight*this.jumpHeight) / (2 * this.getGravity());
        this.isFacingLeft = false;
    }

    /** Getter for accessing boolean of whether Mario currently is holding a Hammer
     *
     * @return - boolean indicating whether Mario is currently holding a hammer
     */
    public boolean getHasHammer() {
        return this.hasHammer;
    }

    /** Getter for accessing the Blaster that Mario is currently holding
     *
     * @return - Blaster that Mario is holding
     */
    public Blaster getBlaster() {
        return blaster;
    }

    /** called when mario has acquired the hammer, and updates hasHammer and currentImage attributes to reflect this
     */
    public void acquiredHammer() {
        this.hasHammer = true;
        this.hasBlaster = false;
        if (this.getCurrentImage() == this.leftMario) {
            this.setCurrentImage(this.leftHammerMario);
        } else {
            this.setCurrentImage(this.rightHammerMario);
        }
    }

    /** method to shoot a bullet using the Blaster that Mario currently has
     *
     * @return - Bullet that was shot
     */
    public Bullet shoot() {
        return this.blaster.shoot(this.getxCoord(), this.getyCoord(), this.isFacingLeft);
    }

    /** Getter to access the current number of bullets remaining in the Blaster that Mario is holding
     *
     * @return - int indicating current number of Bullets remaining in Blaster that Mario is holding
     */
    public int getBulletsRemaining() {
        if (!this.hasBlaster) return 0;
        return this.getBlaster().getBulletsRemaining();
    }

    /** called when mario has acquired a blaster, and updates hasBlaster, currentImage,
     * `and blaster attributes to reflect this
     *
     * @param blaster = given blaster which Mario acquired (to be added into mario's attributes)
     */
    public void acquiredBlaster(Blaster blaster) {
        // if already has a blaster, then just simply reload (i.e. add to remaining bullets)
        if (this.hasBlaster) {
            this.blaster.reload(blaster.getBulletsRemaining());
            return;
        }

        this.hasBlaster = true;
        this.blaster = blaster;
        this.hasHammer = false;
        if (this.isFacingLeft) {
            this.setCurrentImage(this.leftBlasterMario);
        } else {
            this.setCurrentImage(this.rightBlasterMario);
        }
    }

    /** Performs necessary checks to make sure mario can move left
     * if so, update currentImage so Mario faces left, and update x coordinate and previous x coordinate appropriately
     */
    @Override
    public void moveLeft() {
        // check mario can move left (i.e. isn't at edge of screen)
        if (this.getBoundingBox().left() <=0) return;

        this.isFacingLeft = true;

        // check whether currentImage should be left facing hammer/no hammer image
        if (this.hasHammer) {
            this.setCurrentImage(this.leftHammerMario);
        } else if (this.hasBlaster){
            this.setCurrentImage(this.leftBlasterMario);
        } else {
            this.setCurrentImage(this.leftMario);
        }

        // update pevXCoord to current x coordinate before changing it (to track previous position)
        this.prevXCoord = this.getxCoord();
        // update current x coordinate according to marios run speed (i.e. how many pixels he can move per frame)
        this.setxCoord(this.getxCoord() - this.runSpeed);
    }

    /** Performs necessary checks to make sure mario can move right
     * updates currentImage so Mario faces right, updates x coordinate & previous x coordinate appropriately
     *
     * @param screenWidth - integer of gameplay screens width
     */
    @Override
    public void moveRight(int screenWidth) {
        // check mario can move right (isn't at edge of screen)
        if (this.getBoundingBox().right() >= screenWidth) return;

        this.isFacingLeft = false;

        // check whether currentImage should be right facing hammer/no hammer image
        if (this.hasHammer) {
            this.setCurrentImage(this.rightHammerMario);
        } else if (this.hasBlaster) {
            this.setCurrentImage(this.rightBlasterMario);
        } else {
            this.setCurrentImage(this.rightMario);
        }

        // update prevXCoord to current x coordinate before changing it
        this.prevXCoord = this.getxCoord();
        // update current x coordinate according to marios run speed (i.e. how many pixels he can move per frame)
        this.setxCoord(this.getxCoord() + this.runSpeed);
    }

    /** performs necessary checks to make sure mario can move up
     * then updates necessary attributes for him to move up if allowed
     */
    public void moveUp() {
        // if mario is on a ladder and mario's feet aren't at same y coordinate as top of ladder
        // then mario can move up
        // (if I do it as ladder.top() <= mario.bottom(), then mario can 'hop' slightly while standing above a ladder)
        if (this.getCurrentlyOnLadder() && this.getCurrentLadderBoundingBox().top() != this.getBoundingBox().bottom()) {
            // adjust y coordinate appropriately
            this.setyCoord(this.getyCoord() - this.climbSpeed);
            // update the y coordinate of mario's feet appropriately
            this.setBottomY(this.calcBottomY());
        }
    }

    /** performs necessary checks to make sure mario can move down
     * then updates necessary attributes for him to move up if allowed
     */
    public void moveDown() {
        // if mario is on a ladder and mario's feet aren't at same y coordinate as top of ladder
        // then mario can move down
        if (this.getCurrentlyOnLadder() && (this.getBottomY() != this.getCurrentLadderBoundingBox().bottom())) {
            // adjust y coordinate appropriately
            this.setyCoord(this.getyCoord() + this.climbSpeed);
            // update y coordinate of mario's feet appropriately
            this.setBottomY(this.calcBottomY());
        }
    }

    /** perform necessary checks to make sure mario can jump
     * then updates verticalVelocity appropriately and shifts mario's y coordinate by verticalVelocity
     * note: this function is only active on the initial jump, once verticalVelocity has been updated here
     * the rest of the jump trajectory is calculated to simulateGravity function
     *
     * @param gravity - double giving gravity rate, used to calculate what verticalVelocity should be
     */
    public void jump(double gravity) {
        // check mario is on a platform, only perform jump if he is
        if (this.getCurrentlyOnPlatform()) {
            // update verticalVelocity to negative of jumpHeight (this is the initial jump velocity)
            this.setVerticalVelocity(-this.jumpHeight);

            // then add gravity to verticalVelocity and take minimum of that and maxFallSpeed
            // (in this function with jumpHeight at 5, result should be verticalVelocity ends up at -4.8
            this.setVerticalVelocity(Math.min(this.getVerticalVelocity() + gravity, this.getMaxFallSpeed()));

            // update y coordinate according to verticalVelocity (moving mario)
            this.setyCoord(this.getyCoord() + this.getVerticalVelocity());
            // appropriately update y coordinate of mario's feet
            this.setBottomY(this.calcBottomY());
        }
    }

    /** check whether mario has successfully jumped over given barrel
     *
     * @param barrel - a Barrel object to check whether mario has jumped over it
     * @return - boolean of whether mario successfully jumped over barrel
     */
    public boolean hasJumpedOverBarrel(Barrel barrel) {
        // use the barrel's inbuilt function which has the necessary logic to know whether mario
        // successfully jumped over it
        return barrel.hasEntityJumpedOver(this.prevXCoord, this.getxCoord(), this.getBottomY(), this.maxJumpHeight);
    }

    /** checks whether mario has hit the given barrel
     *
     * @param gameObject - game object to check whether mario hit it
     * @return - boolean of whether mario hit a given game object
     */
    public boolean hasMarioHitObject (GameObject gameObject) {
        // use barrel's inbuilt function, which has necessary logic to know whether mario hit it
        return gameObject.doesEntityIntersect(this.getBoundingBox());
    }

    /** check whether mario hit donkey kong
     *
     * @param enemy - Enemy object to check whether mario hit it
     * @return - boolean of whether mario hit given enemy
     */
    public boolean hasMarioHitEnemy (Enemy enemy) {
        // use donkeyKong objects internal function to check whether mario hit it
        // logic of what counts as hitting donkeyKong is in DonkeyKong class
        return enemy.doesEntityIntersect(this.getBoundingBox());
    }

    /** Uses given arguments to update Mario's state according to user input, gravity, and mario's interaction
     * with entities given as arguments
     *
     * @param input - Input object of user input
     * @param platforms - Platform[] array of Platforms to check if Mario is ontop of one
     * @param ladders - Ladder[] array of Ladders to check if Mario is on a ladder (thus can climb one)
     * @param hammers - ArrayList of Hammers to check if Mario intersects with one and thus should pick it up
     */
    public void update(
            Input input,
            Platform[] platforms,
            Ladder[] ladders,
            ArrayList<Hammer> hammers) {

        // place Mario on a Platform if needed
        for (Platform platform: platforms) {
            this.placeOnPlatform(platform);
        }

        // check if Mario is on a Ladder
        for (Ladder ladder: ladders) {
            this.isOnLadder(ladder);
        }

        // if mario intersects with the hammer, update mario such that he has the hammer
        for (int i = 0; i < hammers.size(); i++) {
            hammers.get(i).drawEntity();
            if (hammers.get(i).doesEntityIntersect(this.getBoundingBox())) {
                this.acquiredHammer();
                hammers.remove(i);
                i--;
            }
        }

        // draw mario and simulate gravity upon him
        this.drawEntity();
        this.simulateGravity();

        // if SPACE was pressed, make mario jump
        if (input.wasPressed(Keys.SPACE)) {
            this.jump(0.2);
        }

        // if RIGHT was pressed, move mario to the right (making sure he can move right)
        if (input.isDown(Keys.RIGHT)) {
            this.moveRight((int)Screen.getScreenWidth());
        }

        // if LEFT was pressed, move mario to the left (internal function makes sure he can move left)
        if (input.isDown(Keys.LEFT)) {
            this.moveLeft();
        }

        // if UP was pressed, move mario up
        if (input.isDown(Keys.UP)) {
            this.moveUp();
        }

        // if DOWN was pressed, move mario down
        if (input.isDown(Keys.DOWN)) {
            this.moveDown();
        }
    }


    /** another update() function that takes arguments specifically from LevelTwo, and performs extra functionality
     * specific to those objects in LevelTwo
     * e.g. handles user input for firing Bullets from a Blaster that Mario is holding, and Mario's interactions
     * with Blaster's in the level
     *
     * @param input - Input object representing user input
     * @param firedBullets - ArrayList of Bullets that have been fired (so we can add to it)
     * @param blasters - ArrayList of Blasters in the level, to check if Mario intersects with one
     */
    public void update(Input input, ArrayList<Bullet> firedBullets, ArrayList<Blaster> blasters) {

        // if Mario has a Blaster with Bullets remaining, and user pressed S, fire a Bullet from Blaster
        if (input.wasPressed(Keys.S) && this.hasBlaster && this.blaster.getBulletsRemaining() > 0) {
            firedBullets.add(this.shoot());
        }

        // iterate through blasters and check if Mario intersects with one
        // if so, have Mario acquire the Blaster, and remove the Blaster from list of Blasters
        int blastersLength = blasters.size();
        for (int i=0; i < blastersLength; i++) {
            if (this.hasMarioHitObject(blasters.get(i))) {
                this.acquiredBlaster(blasters.get(i));
                blasters.remove(blasters.get(i));
                i--;
                blastersLength--;
            }
        }

    }
}
