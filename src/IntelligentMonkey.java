import java.util.ArrayList;

/** IntelligentMonkey extends Monkey class, and handles state and functionality specific to IntelligentMonkey's
 * particularly regarding the timing of the throwing of bananas, e.g. next time one should be thrown, amount of
 * time between throws, and the time the monkey was created
 */
public class IntelligentMonkey extends Monkey{
    private static final String DEFAULT_LEFT_IMAGE = "res/intelli_monkey_left.png";
    private static final String DEFAULT_RIGHT_IMAGE = "res/intelli_monkey_right.png";
    private static final int DEFAULT_TIME_BETWEEN_SHOTS = 5;

    private final int timeBetweenShots;
    private final int timeCreated;
    private int nextShotTime;

    /** Constructor - creates IntelligentMonkey using coordinates passed in, direction it is facing, and array of
     * doubles representing different distances as the initial state of the IntelligentMonkey, plus calculates
     * initial state of the time the IntelligentMonkey was created according to current time on the Scoreboard,
     * time between shots according to default value, and calculating next time a banana is thrown according to
     * that time between shots
     *
     * @param xCoord - double representing initial x coordinate of IntelligentMonkey
     * @param yCoord - double representing initial y coordinate of IntelligentMonkey
     * @param facing - String saying which way IntelligentMonkey is facing (e.g. "right" or "left")
     * @param distances - double[] array representing distances IntelligentMonkey should move before turning around
     */
    public IntelligentMonkey(double xCoord, double yCoord, String facing, double[] distances){
        super(xCoord, yCoord, DEFAULT_LEFT_IMAGE, DEFAULT_RIGHT_IMAGE, facing, distances);

        this.timeBetweenShots = DEFAULT_TIME_BETWEEN_SHOTS;

        // set timeCreated according to current time on Scoreboard
        this.timeCreated = Level.getScoreboard().getTimeRemaining();

        // calculate next time a banana should be thrown according to time created minus the time between shots
        this.nextShotTime = this.timeCreated - this.timeBetweenShots;
    }

    /** Getter for accessing next time a banana should be thrown/shot
     *
     * @return - int representing next time a banana should be thrown/shot
     */
    public int getNextShotTime() {
        return nextShotTime;
    }

    /** private method to calculate the next time that a banana should be thrown/shot
     * should be called whenever a banana is thrown
     */
    private void calcNextShot() {
        this.nextShotTime = Level.getScoreboard().getTimeRemaining() - this.timeBetweenShots;
    }

    /** method to shoot/throw a banana, also calculates when the next banana should be thrown/shot
     *
     * @return - Banana object of the banana that was thrown by the IntelligentMonkey
     */
    public Banana shoot() {
        this.calcNextShot();
        return new Banana(this.getxCoord(), this.getyCoord(), this.getIsFacingLeft());
    }

    /** method to handle basic update functionality of IntelligentMonkey, such as
     * drawing entity to the screen, simulating application of gravity on the monkey,
     * making the next movement of the monkey, throwing a Banana when necessary,
     * and placing the monkey on a platform when necessary
     *
     * @param platforms - Platform[] array to check whether IntelligentMonkey is/should be on any of them
     * @param bananas - ArrayList of Banana objects which can be added to when IntelligentMonkey throws/shoots
     *                a Banana
     */
    public void update(Platform[] platforms, ArrayList<Banana> bananas) {

        // draw IntelligentMonkey to screen
        this.drawEntity();

        // apply gravity
        this.simulateGravity();

        // make next movement of the monkey (i.e. move left/right)
        this.makeNextMovement((int)Screen.getScreenWidth());


        // Check current time according to Scoreboard, and whether monkey should throw/shoot a Banana
        // according to this time, if so, shoot a Banana
        if (Level.getScoreboard().getTimeRemaining() <= this.getNextShotTime()) {

            // shoot a banana by adding it to bananas ArrayList via .shoot() method
            bananas.add(bananas.size(), this.shoot());
        }


        // place normalMonkey's on platform
         for (Platform platform: platforms){
            if (!this.getCurrentlyOnPlatform()) {
                this.placeOnPlatform(platform);
            }
        }
    }

}
