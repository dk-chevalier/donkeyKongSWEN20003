import bagel.Input;
import java.util.ArrayList;

/** LevelTwo extends for Level class, adding specific functionality and storage of state/entities
 * specific to LevelTwo, e.g. and ArrayList of Monkeys, etc.
 */
public class LevelTwo extends Level{

    private ArrayList<Monkey> monkeys;

    private ArrayList<Banana> bananas = new ArrayList<>();
    private ArrayList<Blaster> blasters;
    private ArrayList<Bullet> firedBullets = new ArrayList<>();

    /** Constructor - creates LevelTwo, using arguments passed in as initial entities that exist
     * at the beginning of the Level when it is run
     *
     * @param mario - Mario object used in LevelTwo
     * @param donkeyKong - DonkeyKong object used in LevelTwo
     * @param ladders - Ladders[] array of Ladder objects used in LevelTwo
     * @param platforms - Platform[] array of Platform objects used in LevelTwo
     * @param barrels - ArrayList of Barrel objects used in LevelTwo
     * @param hammers - ArrayList of Hammer objects used in LevelTwo
     * @param blasters - ArrayList of Blaster objects used in LevelTwo
     * @param monkeys - ArrayList of Monkey objects, i.e. IntelligentMonkeys and/or NormalMonkeys,
     *                used in LevelTwo
     */
    public LevelTwo(Mario mario,
                    DonkeyKong donkeyKong,
                    Ladder[] ladders,
                    Platform[] platforms,
                    ArrayList<Barrel> barrels,
                    ArrayList<Hammer> hammers,
                    ArrayList<Blaster> blasters,
                    ArrayList<Monkey> monkeys){

        super(mario, donkeyKong, ladders, platforms, barrels, hammers);
        this.blasters = blasters;

        this.monkeys = monkeys;
    }

    /** sets/resets necessary state for the beginning of the level
     * currently resets the currentFrame number in Scoreboard, thus resetting timer
     */
    @Override
    public void initialiseLevel() {
        Level.getScoreboard().resetCurrentFrame();
    }


    /** first calls the updateLevel() function from superclass Level, as same functionality applies in LevelTwo
     * then also performs updates specific to LevelTwo, such as handling interactions with Bananas, Monkeys,
     * and Bullets, as well as checking an extra win condition of if DonkeyKong's has reached 0
     *
     * @param input - Input object representing user input (e.g. from keyboard/mouse)
     */
    public void updateLevel(Input input){
        // call updateLevel from superclass Level, as all that functionality also applies in LevelTwo
        super.updateLevel(input);

        // handle interactions between Mario and Bananas, as well as update Bananas
        this.handleBananasInteraction();

        // draw Blaster's to screen
        for (int i = 0; i < blasters.size(); i++) {
            blasters.get(i).drawEntity();
        }

        // handle interactions between Bullets and Enemy objects, as well as updating Bullets
        this.handleFiredBulletsInteractions();

        // call extra update method from Mario to run updates specific to LevelTwo
        getMario().update(input, firedBullets, blasters);

        // handle interactions between Mario and Monkeys
        this.handleMarioMonkeysInteraction();

        // check for win condition of whether DonkeyKong's health has reached 0
        // if so, player has won
        if (this.getDonkeyKong().getHealth() <= 0) {
            Level.getScoreboard().setHasWon(true);
        }
    };

    /** handle interactions between Bullets and all entities that are effected by Bullets
     * Also updating Bullets as required
     */
    private void handleFiredBulletsInteractions(){

        // store size of bullets ArrayList that can then be changed as needed during the looop
        int firedBulletsLength = firedBullets.size();

        // Loop through ArrayList of firedBullets
        bulletLoop:
        for (int i = 0; i < firedBulletsLength; i++) {
            // draw Bullet to screen
            firedBullets.get(i).drawEntity();

            // loop through ArrayList of Monkeys to check if Bullet hit any Monkey, and if so
            // remove the Monkey and the Bullet from their respective lists
            int monkeysLength = monkeys.size();
            for (int j=0; j < monkeysLength; j++) {

                // check if Bullet hit Monkey
                if (monkeys.get(j).doesEntityIntersect(firedBullets.get(i).getBoundingBox())) {
                    // add required score to Scoreboard
                    Level.getScoreboard().addToScore(monkeys.get(j).getDestroyScore());

                    // Delete the Monkey
                    monkeys.remove(j);

                    // Delete the Bullet
                    firedBullets.remove(firedBullets.get(i));

                    // must decrement i (so when incremented at end of this iteration, we haven't skipped over
                    // a Bullet)
                    i--;

                    // decrement size of ArrayList of firedBullets
                    firedBulletsLength--;

                    // skip to next iteration of bulletLoop
                    continue bulletLoop;
                }
            }

            // check if Bullet hit DonkeyKong
            if (getDonkeyKong().doesEntityIntersect(firedBullets.get(i).getBoundingBox())) {

                // decrease DonkeyKong's health
                getDonkeyKong().decreaseHealth();

                // delete Bullet
                firedBullets.remove(firedBullets.get(i));

                // decrement i and length of firedBullets ArrayList for deleted Bullet
                i--;
                firedBulletsLength--;

                // skip to next iteration of bulletLoop
                continue;
            }

            // check whether Bullet should be removed based on whether it has reached its final
            // x coordinate
            // do this by checking which way bullet is facing and whether it's x coordinate is
            // <= or >= the finalXCoord (less than if it is facing left, or greater than if facing right)
            boolean mustRemove = ((firedBullets.get(i).getIsFacingLeft()) &&
                    (firedBullets.get(i).getxCoord() <= firedBullets.get(i).getFinalXCoord()))
                    || ((!firedBullets.get(i).getIsFacingLeft()) &&
                    (firedBullets.get(i).getxCoord() >= firedBullets.get(i).getFinalXCoord()));

            // if we need to remove the Bullet, remove Bullet and decrement i and firedBulletsLength to reflect this
            // otherwise move the Bullet as required
            if (mustRemove) {
                firedBullets.remove(firedBullets.get(i));
                i--;
                firedBulletsLength--;
            } else {
                firedBullets.get(i).makeNextMovement((int)Screen.getScreenWidth());
            }
        }
    }

    /** handle interactions between Monkeys and Mario, as well as updating Monkeys as required
     */
    private void handleMarioMonkeysInteraction() {

        // iterate through ArrayList of Monkeys
        for (int i=0; i < monkeys.size(); i++) {

            // if Monkey is an IntelligentMonkey, update it, passing in Platform[] array and Bananas ArrayList
            // otherwise Monkey is a NormalMonkey, and can call update with just Platform[] array
            if (monkeys.get(i) instanceof IntelligentMonkey monkey) {
                monkey.update(getPlatforms(), bananas);
            } else {
                NormalMonkey monkey = (NormalMonkey) monkeys.get(i);
                monkey.update(getPlatforms());
            }

            // Check if Mario has hit this Monkey
            if (this.getMario().hasMarioHitEnemy(monkeys.get(i))) {

                // if Mario has hammer, delete the Monkey and add the necessary score to scoreboard
                // otherwise player has lost
                if (this.getMario().getHasHammer()) {
                    Level.getScoreboard().addToScore(monkeys.get(i).getDestroyScore());
                    monkeys.remove(monkeys.get(i));
                    i--;
                } else {
                    Level.getScoreboard().setHasLost(true);
                }
            }
        }
    }

    /** handle interactions between Bananas and Mario, as well as updating Bananas as necessary
     */
    private void handleBananasInteraction() {

        // iterate through ArrayList of Bananas
        int bananasLength = bananas.size();
        for (int i = 0; i < bananasLength; i++) {
            // draw Banana to screen
            bananas.get(i).drawEntity();

            // if Mario has hit Banana, player has lost
            if(this.getMario().hasMarioHitObject(bananas.get(i))) {
                Level.getScoreboard().setHasLost(true);
            }

            // check whether Banana should be removed based on whether it has reached its final x coordinate
            // do this by checking which way Banana is facing and whether it's x coordinate is
            // <= or >= the finalXCoord (less than if it is facing left, or greater than if facing right)
            boolean mustRemove = ((bananas.get(i).getIsFacingLeft()) &&
                    (bananas.get(i).getxCoord() <= bananas.get(i).getFinalXCoord()))
                    || ((!bananas.get(i).getIsFacingLeft()) &&
                    (bananas.get(i).getxCoord() >= bananas.get(i).getFinalXCoord()));

            // if we mustRemove Banana, remove it and decrement i and bananasLength to reflect that
            // otherwise move the Banana as necessary
            if (mustRemove) {
                bananas.remove(bananas.get(i));
                i--;
                bananasLength--;
            } else {
                bananas.get(i).makeNextMovement((int)Screen.getScreenWidth());
            }
        }
    }
}
