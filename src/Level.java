import bagel.*;

import java.util.ArrayList;

/** abstract class storing and handling much of state/entities that are common to all levels
 * e.g. Mario object, DonkeyKong object, Platform objects, Ladder objects, Barrel objects
 * Also has a static ArrayList containing all the levels to be played, and a static variable indicating
 * which level is currently being played/to be played
 *
 */
public abstract class Level {
    private static int levelNumber = 0;
    private static Scoreboard scoreboard;
    private Ladder[] ladders;
    private ArrayList<Barrel> barrels;
    private Platform[] platforms;
    private DonkeyKong donkeyKong;
    private Mario mario;
    private ArrayList<Hammer> hammers;

    private static ArrayList<Level> levels;

    /** Constructor - creates Level and sets the entities that will be present within that level according to
     * arguments passed in
     *
     * @param mario - Mario object that will be present in created level
     * @param donkeyKong - DonkeyKong object that will be present in created level
     * @param ladders - Ladder[] of Ladders that will be present in created level
     * @param platforms - Platform[] array of Platforms that will be present in created level
     * @param barrels - ArrayList of Barrels that will be present in created level
     * @param hammers - ArrayList of Hammers that will be present in created level
     */
    public Level(Mario mario, DonkeyKong donkeyKong, Ladder[] ladders, Platform[] platforms, ArrayList<Barrel> barrels, ArrayList<Hammer> hammers) {
        this.mario = mario;
        this.donkeyKong = donkeyKong;
        this.ladders = ladders;
        this.platforms = platforms;
        this.barrels = barrels;
        this.hammers = hammers;
    }

    /** Static setter to set the levels to be played to given ArrayList of Levels
     *
     * @param listOfLevels - ArrayList of Level objects that are the levels to be played
     */
    public static void setLevels(ArrayList<Level> listOfLevels) {
        levels = listOfLevels;
    }

    /** Static Getter for accessing the current level that is being/to be played
     *
     * @return - current Level being played/to be played
     */
    public static Level getCurrentLevel() {
        return levels.get(levelNumber);
    }

    /** Static setter that takes an int and sets which level should be played according to the given int
     *
     * @param levelNumber - int representing which level should be played
     */
    public static void setLevelNumber(int levelNumber) {
        Level.levelNumber = levelNumber;
    }

    /** Getter for accessing this Level's Mario object
     *
     * @return - this Level's Mario object
     */
    public Mario getMario() {
        return mario;
    }

    /** Setter for setting this Level's Mario object to the given Mario object
     *
     * @param mario - Mario object to set as this Level's Mario object
     */
    public void setMario(Mario mario) {
        this.mario = mario;
    }

    /** Getter for accessing this Level's ArrayList of Hammer objects
     *
     * @return - ArrayList of this Level's Hammer objects
     */
    public ArrayList<Hammer> getHammers() {
        return hammers;
    }

    /** Getter for accessing this Level's ArrayList of Barrel objects
     *
     * @return - ArrayList of this Level's Barrel objects
     */
    public ArrayList<Barrel> getBarrels() {
        return barrels;
    }

    /** Setter for setting this Level's ArrayList of Barrel objects to the given ArrayList of Barrel objects
     *
     * @param newBarrels - ArrayList of Barrel objects to set as this Level's ArrayList of Barrel objects
     */
    public void setBarrels(ArrayList<Barrel> newBarrels) {
        this.barrels = newBarrels;
    }

    /** Getter for accessing this Level's DonkeyKong object
     *
     * @return - this Level's DonkeyKong object
     */
    public DonkeyKong getDonkeyKong() {
        return donkeyKong;
    }

    /** Setter for setting this Level's DonkeyKong object to the given DonkeyKong object
     *
     * @param donkeyKong - DonkeyKong object to set as this Level's DonkeyKong object
     */
    public void setDonkeyKong(DonkeyKong donkeyKong) {
        this.donkeyKong = donkeyKong;
    }

    /** Getter for accessing this Level's Platform[] array of Platforms
     *
     * @return - Platform[] array of this Level's Platforms
     */
    public Platform[] getPlatforms() {
        return platforms;
    }

    /** Setter for setting this Level's Platform[] array to given array of Platforms
     *
     * @param platforms - Platform[] array of Platforms to set as this Level's Platforms
     */
    public void setPlatforms(Platform[] platforms) {
        this.platforms = platforms;
    }

    /** Getter for accessing this Level's Ladder[] array of Ladders
     *
     * @return - Ladder[] of this Level's Ladders
     */
    public Ladder[] getLadders() {
        return ladders;
    }

    /** Setter for setting this Level's Ladders to the Ladder[] array of Ladders given
     *
     * @param ladders - Ladder[] array of Ladders to set as this Level's Ladders
     */
    public void setLadders(Ladder[] ladders) {
        this.ladders = ladders;
    }

    /** Static Setter to set as the Scoreboard for all Levels
     *
     * @param givenScoreboard - Scoreboard object to set as the Scoreboard for the whole game/all Levels
     */
    public static void setScoreboard(Scoreboard givenScoreboard) {
        scoreboard = givenScoreboard;
    }

    /** Static Getter for accessing the Scoreboard of the game/all Levels
     *
     * @return - Scoreboard object for the game/all Levels
     */
    public static Scoreboard getScoreboard() {
        return scoreboard;
    }

    /** Static method to run the current Level from the static ArrayList of Level objects according to
     * static variable leveNumber which indicates what level to run.
     * Also updates necessary state in the Scoreboard and draws the Scoreboard to the screen
     *
     * @param input - Input object giving information about user input (e.g. from keyboard/mouse)
     */
    public static void runLevels(Input input){
        // if levelNumber is above index range of levels ArrayList, then player has won
        if (levelNumber >= levels.size()) {
            scoreboard.setHasWon(true);
            return;
        }

        // update current frame in the scoreboard, and then draw scoreboard to screen
        scoreboard.updateCurrentFrame();
        scoreboard.drawScoreboard(Level.getCurrentLevel().getMario(), Level.getCurrentLevel().getDonkeyKong());

        // run the level at index of levelNumber
        levels.get(levelNumber).updateLevel(input);
    }

    /** updates relevant state to indicate that player successfully completed level,
     * thus allowing player to move to next level/reach the game's EndScreen if this was the last level
     */
    public void beatLevel() {
        // increment levelNumber (i.e. move to next level)
        levelNumber += 1;

        // if levelNumber is still less than size of levels ArrayList, means there is another level to play
        // so should initialise that level (i.e. reset current frames in Scoreboard, but can also add extra things
        // to this initialiseLevel method if needed in future)
        if (levelNumber < levels.size()) {
            levels.get(levelNumber).initialiseLevel();
        }
    }

    /** function to be implemented in specific level classes where can set/reset state etc. that needs to be
     * set up at the start of the level (e.g. reset current frame in Scoreboard so timer is accurate for that level)
     */
    public abstract void initialiseLevel();

    /** takes Input object of user's input (e.g. from keyboard/mouse) and then updates the current level by
     * calling update functions in each entity in the level (e.g. mario.update()), which manage how
     * entities should be updated each frame.
     * Also handles interactions between Mario and Barrels, and Mario and DonkeyKong
     *
     * @param input - Input object representing user input (e.g. from keyboard/mouse)
     */
    public void updateLevel(Input input) {

        // update all platforms
        for (Platform platform: platforms) {
            platform.update();
        }

        // update all ladders
        for (Ladder ladder: ladders) {
            ladder.update(platforms);
        }

        // update barrels
        for (Barrel barrel: barrels) {
            barrel.update(platforms);
        }

        // update Mario
        mario.update(input, getPlatforms(), getLadders(), getHammers());

        // update DonkeyKong
        donkeyKong.update(platforms);

        // handle Mario's interactions with Barrels
        handleBarrelInteractions();

        // handle Mario's interactions with DonkeyKong
        handleMarioDonkeyKongInteractions();
    }

    /** handle interactions between Mario and Barrels in this level
     * e.g. if Mario has jumped over a barrel, or hit a barrel
     */
    private void handleBarrelInteractions() {

        // iterate through barrels
        for (int i = 0; i < barrels.size(); i++) {
            // check whether mario successfully jumped over a barrel and update scoreboard if so
            if (this.getMario().hasJumpedOverBarrel(barrels.get(i))) {
                Level.getScoreboard().addToScore(barrels.get(i).getJumpOverScore());
            }

            // check whether mario hit a barrel
            if (this.getMario().hasMarioHitObject(barrels.get(i))) {
                // if mario has hammer, update score and remove the barrel
                // otherwise game over/has lost
                if (this.getMario().getHasHammer()) {
                    Level.getScoreboard().addToScore(barrels.get(i).getSmashScore());
                    barrels.remove(barrels.get(i));
                    i--;
                } else {
                    Level.getScoreboard().setHasLost(true);
                }
            }
        }
    }

    /** handle Mario's interactions with DonkeyKong in this level
     */
    private void handleMarioDonkeyKongInteractions() {
        // check if mario intersects with Donkey Kong, if so, has either lost or won, depending on if he has hammer
        if (this.getMario().hasMarioHitEnemy(donkeyKong)) {
            if (this.getMario().getHasHammer()) {
                this.beatLevel();
            } else {
                Level.getScoreboard().setHasLost(true);
            }
        }
    }
}
