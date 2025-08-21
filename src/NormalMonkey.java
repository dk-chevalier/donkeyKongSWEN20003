/** NormalMonkey extends Monkey class, only adding default file paths for Images to be used
 * and also an update() method for handling updates specific to NormalMonkeys
 */
public class NormalMonkey extends Monkey{
    private static final String DEFAULT_LEFT_IMAGE = "res/normal_monkey_left.png";
    private static final String DEFAULT_RIGHT_IMAGE = "res/normal_monkey_right.png";

    /** Constructor - uses given arguments as well as default values as initial state for the creation of a new
     * NormalMonkey...passes these all to superclass constructor in Monkey
     *
     * @param xCoord - double representing initial x coordinate of NormalMonkey
     * @param yCoord - double representing initial y coordinate of NormalMonkey
     * @param facing - String indicating which direction NormalMonkey is initially facing (e.g. "left" or "right)
     * @param distances - array of doubles indicating different distances NormalMonkey must move in each direction
     */
    public NormalMonkey(double xCoord, double yCoord, String facing, double[] distances) {
        super(xCoord, yCoord, DEFAULT_LEFT_IMAGE, DEFAULT_RIGHT_IMAGE, facing, distances);
    }

    /** handles necessary updates for NormalMonkey, such as drawing it to screen, simulating gravity, moving, and checking
     * whether it is on a platform
     *
     * @param platforms - Platform[] array of Platforms to iterate through and check whether NormalMonkey is on one
     */
    public void update(Platform[] platforms) {


        this.drawEntity();
        this.simulateGravity();
        this.makeNextMovement((int)Screen.getScreenWidth());

        // place normalMonkey's on platform
        for (Platform platform: platforms) {
            if (!this.getCurrentlyOnPlatform()) {
                this.placeOnPlatform(platform);
            }
        }

    }
}
