/** DonkeyKong extends Enemy and manages state and updates to state, such as health/movement from gravity, associated
 * with Donkey Kong
 */
public class DonkeyKong extends Enemy {
    private static final String DEFAULT_IMAGE = "res/donkey_kong.png";
    private static final int DEFAULT_HEALTH = 5;

    private int health;

    /** Constructor - creates DonkeyKong object and sets initial state using default values and given initial coordinates
     *
     * @param xCoord - double representing initial x coordinate
     * @param yCoord - double representing initial y coordinate
     */
    public DonkeyKong(double xCoord, double yCoord) {
        super(xCoord, yCoord, DEFAULT_IMAGE);

        this.health = DEFAULT_HEALTH;
    }

    /** getter for accessing current health of Donkey Kong
     *
     * @return - int representing current health
     */
    public int getHealth() {
        return health;
    }

    /** decrease health of Donkey Kong by 1
     */
    public void decreaseHealth() {
        this.health -= 1;
    }

    /** update state of Donkey Kong by drawing Donkey Kong to the page, then simulating gravity and checking
     * whether Donkey Kong is on any platforms at the moment using the given Platform[] array
     *
     * @param platforms - Platform[] array used to check whether Donkey Kong is currently on a platform or is falling
     */
    public void update(Platform[] platforms) {
        // draw donkeyKong to screen and simulate gravity on him
        this.drawEntity();
        this.simulateGravity();

        // place Donkey Kong ontop of whatever platform he intersects with
        for (Platform platform: platforms) {
            this.placeOnPlatform(platform);
        }
    }
}
