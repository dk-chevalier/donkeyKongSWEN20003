import bagel.Image;
import bagel.util.Point;
import bagel.util.Rectangle;

/** abstract class that stores and handles fundamental state for all entities within the game/gameplay
 * e.g. coordinates, the currently displayed image, and the current bounding box of the game entity
 */
public abstract class GameEntity {
    private double xCoord;
    private double yCoord;
    private double bottomY;
    private Image currentImage;
    private Rectangle boundingBox;

    /** Constructor - sets initial state of the game entity using the given coordinates and given initial image
     *
     * @param xCoord - double representing initial x coordinate of entity
     * @param yCoord - double representing initial y coordinate of entity
     * @param currentImage - initial Image to be rendered of the entity
     */
    public GameEntity(double xCoord, double yCoord, Image currentImage) {
        this.xCoord = xCoord;
        this.yCoord = yCoord;
        this.currentImage = currentImage;
        this.boundingBox = this.currentImage.getBoundingBoxAt(new Point(this.xCoord, this.yCoord));
        this.bottomY = this.calcBottomY();
    }

    /** Getter for accessing the y coordinate that represents the bottom/feet of the entity
     *
     * @return - double representing y coordinate of the bottom of the entity
     */
    public double getBottomY() {
        return bottomY;
    }

    /** calculates the y coordinate of the feet/bottom of entity based on the current centre y coordinate
     *
     * @return - double of what the bottom y coordinate should be
     */
    protected double calcBottomY() {
        return this.getyCoord() + this.getCurrentImage().getHeight()/2;
    }

    /** calculates what the centre y coordinate of an entity should be based on the current bottom y coordinate
     *
     * @return - double of what centre y coordinate should be
     */
    protected double calcMiddleYFromBottom() {
        return this.bottomY - this.getCurrentImage().getHeight()/2;
    }

    /** Setter that takes a double representing what y coordinate the bottom of the entity should be set to
     * and sets it to that
     *
     * @param bottomY - double representing what y coordinate bottom of the entity should be set to
     */
    public void setBottomY(double bottomY) {
        this.bottomY = bottomY;
    }

    /** Getter for accessing entity's current y coordinate
     *
     * @return - double representing entity's current y coordinate
     */
    public double getyCoord() {
        return yCoord;
    }

    /** Getter for accessing entity's current x coordinate
     *
     * @return - double representing entity's current x coordinate
     */
    public double getxCoord() {
        return xCoord;
    }

    /** Getter for accessing the current Image of the entity
     *
     * @return - current Image of the entity
     */
    public Image getCurrentImage() {
        return currentImage;
    }

    /** Getter for accessing the current Rectangle bounding box of the entity
     *
     * @return - current Rectangle bounding box of the entity
     */
    public Rectangle getBoundingBox() {
        return boundingBox;
    }

    /** Setter that takes an Image as argument and sets the currentImage of the entity to that given Image
     *
     * @param currentImage - Image that should become the currentImage of the entity
     */
    public void setCurrentImage(Image currentImage) {
        this.currentImage = currentImage;
    }

    /** Setter that takes a double representing a y coordinate and sets entity's current y coordinate to that
     *
      * @param yCoord - double representing a y coordinate
     */
    public void setyCoord(double yCoord) {
        this.yCoord = yCoord;
    }

    /** Setter that takes a double representing an x coordinate and sets entity's current y coordinate to that
     *
     * @param xCoord - double representing an x coordinate
     */
    public void setxCoord(double xCoord) {
        this.xCoord = xCoord;
    }

    /** Setter (kind of) which essentially updates the current bounding box of the entity
     * more of an update function, but as it resets the boundingBox I called it setBoundingBox()
     */
    public void setBoundingBox() {
        this.boundingBox = this.currentImage.getBoundingBoxAt(new Point(this.xCoord, this.yCoord));
    }

    /** Draws the entity to the screen at its current x and y coordinates
     */
    public void drawEntity(){
        currentImage.draw(this.xCoord, this.yCoord);
    }
}
