import java.util.ArrayList;

/** LevelOne extends Level, and only adds functionality for initialiseLevel method on top of the
 * functionality from superclass Level
 */
public class LevelOne extends Level{

    /** Constructor - Creates LevelOne object with given entities as the initial entities that exist
     * at the start of the level.
     * Does this by passing them all to Level constructor
     *
     * @param mario - Mario object for LevelOne
     * @param donkeyKong - DonkeyKong object for LevelOne
     * @param ladders - Ladder[] array of Ladder objects for LevelOne
     * @param platforms - Platform[] array of Platform objects for LevelOne
     * @param barrels - ArrayList of Barrel objects for LevelOne
     * @param hammers - ArrayList of Hammer objects for LevelOne
     */
    public LevelOne(Mario mario,
                    DonkeyKong donkeyKong,
                    Ladder[] ladders,
                    Platform[] platforms,
                    ArrayList<Barrel> barrels,
                    ArrayList<Hammer> hammers) {

        super(mario, donkeyKong, ladders, platforms, barrels, hammers);

    }

    /** handle requirements to appropriately set up the level before the level begins
     * here simply resets the current frame number in the Scoreboard
     */
    @Override
    public void initialiseLevel() {

        // reset the current frame number in the scoreboard
        Level.getScoreboard().resetCurrentFrame();
    }
}
