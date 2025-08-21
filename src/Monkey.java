import bagel.Image;

/** abstract class that extends Enemy and implements HorizontallyMoveable
 * stores and manages state common to all Monkeys, such as movement, direction, updating of
 * Images when Monkey turns around, and score for destroying a Monkey
 */
public abstract class Monkey extends Enemy implements HorizontallyMoveable{
    private static final double DEFAULT_SPEED = 0.5;
    private static final int DEFAULT_DESTROY_SCORE = 100;

    private boolean isFacingLeft;
    private double speed;
    private double[] distances;
    private int currentDistanceIndex;
    private double nextTurnXCoord;
    private final Image leftImage;
    private final Image rightImage;
    private final int destroyScore;


    /** Constructor - Creates Monkey using given arguments as initial state, e.g. initial coordinates,
     * facing variable will decide which Image is the initial Image, and an array of distances that Monkey
     * will move in each direction before turning around
     *
     * @param xCoord - double representing initial x coordinate of Monkey
     * @param yCoord - double representing initial y coordinate of Monkey
     * @param leftImage - String of path to image file for left facing image of Monkey
     * @param rightImage - String of path to image file for right facing image of Monkey
     * @param facing - String of which direction Monkey is facing, i.e. "left" or "right"
     * @param distances - double[] array of doubles indicating distances Monkey will travel before turning around
     */
    public Monkey(double xCoord,
                  double yCoord,
                  String leftImage,
                  String rightImage,
                  String facing,
                  double[] distances) {

        super(xCoord, yCoord, facing.equals("left") ? leftImage : rightImage);
        this.leftImage = new Image(leftImage);
        this.rightImage = new Image(rightImage);
        this.isFacingLeft = facing.equals("left");

        this.distances = distances;
        this.currentDistanceIndex = 0;

        this.speed = DEFAULT_SPEED;
        this.destroyScore = DEFAULT_DESTROY_SCORE;

        this.calcNextTurnXCoord();
    }

    /** Getter to access the score for destroying this Monkey
     *
     * @return - int representing score player receives for destroying this Monkey
     */
    public int getDestroyScore() {
        return this.destroyScore;
    }

    /** function to turn the Monkey around so it faces and then move in the opposite direction
     */
    public void turnAround() {
        // check if we haven't reached the end of distances array
        // if we haven't, increment the currentDistanceIndex
        // if we have reached the end, then reset index to 0
        if (this.currentDistanceIndex < this.distances.length - 1) {
            this.currentDistanceIndex += 1;
        } else {
            this.currentDistanceIndex = 0;
        }

        // update direction Monkey is facing
        this.isFacingLeft = !this.isFacingLeft;

        // set the currentImage to new image
        this.setCurrentImage(this.isFacingLeft ? this.leftImage : this.rightImage);

        // calculate the next coordinate that Monkey must turn around at
        this.calcNextTurnXCoord();
    }

    /** Getter to access boolean of whether Monkey is facing left
     *
     * @return - boolean of whether Monkey is facing left
     */
    public boolean getIsFacingLeft() {
        return this.isFacingLeft;
    }

    /** Calculate the next x coordinate that Monkey must turn around at (according to the distances array)
     */
    private void calcNextTurnXCoord() {
        // calculate the x coordinate of the monkey's next turning point
        this.nextTurnXCoord = this.isFacingLeft ?
                this.getxCoord() - distances[this.currentDistanceIndex] :
                this.getxCoord() + distances[this.currentDistanceIndex];
    }

    /** update the bounding box of the Monkey, and make the next movement
     *
     * @param screenWidth - int representing the screenWidth, really used to tell us largest x coordinate possible before
     *                    Monkey must turn around
     */
    public void makeNextMovement(int screenWidth) {
        this.setBoundingBox();
        if (this.isFacingLeft) {
            moveLeft();
        } else {
            moveRight(screenWidth);
        }
    }


    /** Performs necessary checks to make sure mario can move left
     * if so, update currentImage so Mario faces left, and update x coordinate and previous x coordinate appropriately
     */
    @Override
    public void moveLeft() {
        // check mario can move left (i.e. isn't at edge of screen)
        double leftCoord = this.getBoundingBox().left();
        // FIXME: works at moment, but is magic number...
        boolean isAtEdgeOfPlatform = (this.getCurrentPlatformBoundingBox() != null && leftCoord <= this.getCurrentPlatformBoundingBox().left());

        if (this.getxCoord() <= this.nextTurnXCoord || leftCoord <= 0 || isAtEdgeOfPlatform) {
            this.turnAround();
            return;
        }

        // update current x coordinate according to marios run speed (i.e. how many pixels he can move per frame)
        this.setxCoord(this.getxCoord() - this.speed);
    }

    /** Performs necessary checks to make sure mario can move right
     * updates currentImage so Mario faces right, updates x coordinate & previous x coordinate appropriately
     *
     * @param screenWidth - integer of gameplay screens width
     */
    @Override
    public void moveRight(int screenWidth) {
        // check mario can move right (isn't at edge of screen)
        double rightCoord = this.getBoundingBox().right();
        boolean isAtEdgeOfPlatform = (this.getCurrentPlatformBoundingBox() != null && rightCoord >= this.getCurrentPlatformBoundingBox().right());
        if (this.getxCoord() >= this.nextTurnXCoord || rightCoord >= screenWidth || isAtEdgeOfPlatform) {
            this.turnAround();
            return;
        }

        // update current x coordinate according to marios run speed (i.e. how many pixels he can move per frame)
        this.setxCoord(this.getxCoord() + this.speed);
    }
}
