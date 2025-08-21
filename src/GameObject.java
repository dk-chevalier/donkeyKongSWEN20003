import bagel.Image;

/** abstract class that extends GameEntity and implements Intersectable
 * doesn't add any direct functionality itself, but as it implements intersectable, that means that the
 * hasMarioHitObject in Mario, which takes a GameObject as an argument, can call the .doesEntityIntersect() method
 * of the passed in GameObject
 */
public abstract class GameObject extends GameEntity implements Intersectable{

    /** Constructor - passes the given coordinate values and Image up to the GameEntity constructor to set the initial
     * state of the GameObject
     *
     * @param xCoord - double representing initial x coordinate of the Game Object
     * @param yCoord - double representing initial y coordinate of the Game object
     * @param currentImage - initial Image of the Game Object
     */
    public GameObject(double xCoord, double yCoord, Image currentImage){
        super(xCoord, yCoord, currentImage);
    }
}
