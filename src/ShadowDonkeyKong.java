import bagel.*;

import java.util.ArrayList;
import java.util.Properties;

/**
 * The main class for the Shadow Donkey Kong game.
 * This class extends {@code AbstractGame} and is responsible for managing game initialization,
 * updates, rendering, and handling user input.
 *
 * It sets up the game world, initializes characters, platforms, ladders, and other game objects,
 * and runs the game loop to ensure smooth gameplay.
 */
public class ShadowDonkeyKong extends AbstractGame {
    private final Properties GAME_PROPS;
    private final Properties MESSAGE_PROPS;

    private final Image background;
    private final HomeScreen homeScreen;
    private final EndScreen endScreen;
    private Mario mario;
    private Mario mario2;
    private Scoreboard scoreboard;
    private DonkeyKong donkeyKong;
    private DonkeyKong donkeyKong2;

    private Platform[] platforms;
    private Platform[] platforms2;
    private  Ladder[] ladders;
    private  Ladder[] ladders2;
    private ArrayList<Barrel> barrels;
    private ArrayList<Barrel> barrels2;

    private ArrayList<Monkey> monkeys;

    private ArrayList<Blaster> blasters;
    private ArrayList<Hammer> hammers1;
    private ArrayList<Hammer> hammers2;

    private ArrayList<Level> levels = new ArrayList<>();

    /** Constructor to create the AbstractGame layer of the Donkey Kong game
     * initialises some attributes according to values found in the Properties objects passed in.
     *
     * @param gameProps - Properties object that can be used to read values from a .properties file
     * @param messageProps - Properties object that can be used to read values from a .properties file
     */
    public ShadowDonkeyKong(Properties gameProps, Properties messageProps) {
        super(Integer.parseInt(gameProps.getProperty("window.width")),
                Integer.parseInt(gameProps.getProperty("window.height")),
                messageProps.getProperty("home.title"));

        this.GAME_PROPS = gameProps;
        this.MESSAGE_PROPS = messageProps;

        // set the screen width and font that will be used throughout the game
        double screenWidth = Double.parseDouble(this.GAME_PROPS.getProperty("window.width"));
        String font = this.GAME_PROPS.getProperty("font");

        // set the background image used for all screens
        this.background = new Image(this.GAME_PROPS.getProperty("backgroundImage"));

        // create a HomeScreen object with values found in the given Properties objects
        this.homeScreen = new HomeScreen(screenWidth,
                font,
                Integer.parseInt(this.GAME_PROPS.getProperty("home.title.fontSize")),
                Integer.parseInt(this.GAME_PROPS.getProperty("home.prompt.fontSize")),
                this.MESSAGE_PROPS.getProperty("home.title"),
                this.MESSAGE_PROPS.getProperty("home.prompt"),
                Double.parseDouble(this.GAME_PROPS.getProperty("home.title.y")),
                Double.parseDouble(this.GAME_PROPS.getProperty("home.prompt.y"))
                );

        // create a EndScreen object with values found in the given Properties objects
        this.endScreen = new EndScreen(
                screenWidth,
                font,
                Integer.parseInt(this.GAME_PROPS.getProperty("gameEnd.status.fontSize")),
                Integer.parseInt(this.GAME_PROPS.getProperty("gameEnd.scores.fontSize")),
                this.MESSAGE_PROPS.getProperty("gameEnd.continue"),
                Double.parseDouble(this.GAME_PROPS.getProperty("gameEnd.status.y")),
                Double.parseDouble(this.GAME_PROPS.getProperty("window.height")) - 100,
                this.MESSAGE_PROPS.getProperty("gameEnd.won"),
                this.MESSAGE_PROPS.getProperty("gameEnd.lost"),
                this.MESSAGE_PROPS.getProperty("gameEnd.score")
        );
    }

    /** Render the relevant screen based on the keyboard input given by the user and the status of the gameplay.
     * once a relevant button is pressed to enter gameplay mode it instantiates the required game entities and
     * passes them to the relevant Levels through each levels constructors
     *
     * @param input The current mouse/keyboard input.
     */
    @Override
    protected void update(Input input) {
        // draw background
        background.drawFromTopLeft(0,0);

        ///////////////////////////////////// HOME SCREEN ///////////////////////////////////////////////////////////
        // check if home screen is open, if so, draw home screen elements and when ENTER is pressed close home screen
        if (this.homeScreen.getIsOpen()) {

            // draw homeScreen
            this.homeScreen.drawScreen();

            // if ENTER of 2 is pressed, create the required game entities and close homeScreen
            if(input.wasPressed(Keys.ENTER) || input.wasPressed(Keys.NUM_2)) {

                // create scoreboard object
                this.scoreboard = new Scoreboard(
                        Double.parseDouble(this.GAME_PROPS.getProperty("gamePlay.score.x")),
                        Double.parseDouble(this.GAME_PROPS.getProperty("gamePlay.score.y")),
                        Double.parseDouble(this.GAME_PROPS.getProperty("gamePlay.donkeyhealth.coords").split(",")[0]),
                        Double.parseDouble(this.GAME_PROPS.getProperty("gamePlay.donkeyhealth.coords").split(",")[1]),
                        Integer.parseInt(this.GAME_PROPS.getProperty("gamePlay.maxFrames")),
                        this.GAME_PROPS.getProperty("font"),
                        Integer.parseInt(this.GAME_PROPS.getProperty("gamePlay.score.fontSize"))
                );

                // store scoreboard as a static variable in Level class (as same scoreboard is accessed/required
                // throughout entire gameplay and ending
                Level.setScoreboard(scoreboard);

                // create mario object
                this.mario = new Mario(Double.parseDouble(this.GAME_PROPS.getProperty("mario.level1").split(",")[0]),
                        Double.parseDouble(this.GAME_PROPS.getProperty("mario.level1").split(",")[1])
                );

                // create mario2 object
                this.mario2 = new Mario(Double.parseDouble(this.GAME_PROPS.getProperty("mario.level2").split(",")[0]),
                        Double.parseDouble(this.GAME_PROPS.getProperty("mario.level2").split(",")[1])
                );

                // create array of Platform objects based on platform coordinates given in app.properties
                String[] platformCoords = this.GAME_PROPS.getProperty("platforms.level1").split(";");
                this.platforms = new Platform[platformCoords.length];
                for (int i=0; i< platforms.length; i++) {
                    double x = Double.parseDouble(platformCoords[i].split(",")[0]);
                    double y = Double.parseDouble(platformCoords[i].split(",")[1]);
                    this.platforms[i] = new Platform(x, y);
                }

                // PLATFORMS 2 create array of Platform objects based on platform coordinates given in app.properties
                platformCoords = this.GAME_PROPS.getProperty("platforms.level2").split(";");
                this.platforms2 = new Platform[platformCoords.length];
                for (int i=0; i< platforms2.length; i++) {
                    double x = Double.parseDouble(platformCoords[i].split(",")[0]);
                    double y = Double.parseDouble(platformCoords[i].split(",")[1]);
                    this.platforms2[i] = new Platform(x, y);
                }

                // create array of Ladder objects
                int ladderCount = Integer.parseInt(this.GAME_PROPS.getProperty("ladder.level1.count"));
                this.ladders = new Ladder[ladderCount];
                for(int i=0; i < ladderCount; i++) {
                    double x = Double.parseDouble(this.GAME_PROPS.getProperty("ladder.level1." + (i+1)).split(",")[0]);
                    double y = Double.parseDouble(this.GAME_PROPS.getProperty("ladder.level1." + (i+1)).split(",")[1]);

                    this.ladders[i] = new Ladder(x, y);
                }

                // LADDERS 2 create array of Ladder objects
                ladderCount = Integer.parseInt(this.GAME_PROPS.getProperty("ladder.level2.count"));
                this.ladders2 = new Ladder[ladderCount];
                for(int i=0; i < ladderCount; i++) {
                    double x = Double.parseDouble(this.GAME_PROPS.getProperty("ladder.level2." + (i+1)).split(",")[0]);
                    double y = Double.parseDouble(this.GAME_PROPS.getProperty("ladder.level2." + (i+1)).split(",")[1]);

                    this.ladders2[i] = new Ladder(x, y);
                }

                // create ArrayList of Barrel Objects
                int barrelCount = Integer.parseInt(this.GAME_PROPS.getProperty("barrel.level1.count"));
                this.barrels = new ArrayList<>();
                for (int i=0; i < barrelCount; i++) {
                    double x = Double.parseDouble(this.GAME_PROPS.getProperty("barrel.level1." + (i+1)).split(",")[0]);
                    double y = Double.parseDouble(this.GAME_PROPS.getProperty("barrel.level1." + (i+1)).split(",")[1]);

                    barrels.add(new Barrel(x, y));
                }

                // BARRELS 2 create ArrayList of Barrel Objects
                barrelCount = Integer.parseInt(this.GAME_PROPS.getProperty("barrel.level2.count"));
                this.barrels2 = new ArrayList<>();
                for (int i=0; i < barrelCount; i++) {
                    double x = Double.parseDouble(this.GAME_PROPS.getProperty("barrel.level2." + (i+1)).split(",")[0]);
                    double y = Double.parseDouble(this.GAME_PROPS.getProperty("barrel.level2." + (i+1)).split(",")[1]);

                    this.barrels2.add(new Barrel(x, y));
                }

                // Hammers Level 1 - create ArrayList of Hammer objects
                int hammerCount = Integer.parseInt(this.GAME_PROPS.getProperty("hammer.level1.count"));
                this.hammers1 = new ArrayList<>();
                for (int i=0; i < hammerCount; i++) {
                    double x = Double.parseDouble(this.GAME_PROPS.getProperty("hammer.level1." + (i + 1)).split(",")[0]);
                    double y = Double.parseDouble(this.GAME_PROPS.getProperty("hammer.level1." + (i + 1)).split(",")[1]);

                    this.hammers1.add(new Hammer(x, y));
                }

                // Hammers Level 2 - create ArrayList of Hammer objects
                hammerCount = Integer.parseInt(this.GAME_PROPS.getProperty("hammer.level2.count"));
                this.hammers2 = new ArrayList<>();
                for (int i=0; i < hammerCount; i++) {
                    double x = Double.parseDouble(this.GAME_PROPS.getProperty("hammer.level2." + (i + 1)).split(",")[0]);
                    double y = Double.parseDouble(this.GAME_PROPS.getProperty("hammer.level2." + (i + 1)).split(",")[1]);

                    this.hammers2.add(new Hammer(x, y));
                }

                // create donkey kong object
                this.donkeyKong = new DonkeyKong(
                        Double.parseDouble(this.GAME_PROPS.getProperty("donkey.level1").split(",")[0]),
                        Double.parseDouble(this.GAME_PROPS.getProperty("donkey.level1").split(",")[1])
                );

                // DONKEY KONG 2 create donkey kong object
                this.donkeyKong2 = new DonkeyKong(
                        Double.parseDouble(this.GAME_PROPS.getProperty("donkey.level2").split(",")[0]),
                        Double.parseDouble(this.GAME_PROPS.getProperty("donkey.level2").split(",")[1])
                );

                // create ArrayList in which to store both IntelligentMonkeys and NormalMonkeys
                this.monkeys = new ArrayList<>();

                // Normal Monkeys
                int normalMonkeyCount = Integer.parseInt(this.GAME_PROPS.getProperty("normalMonkey.level2.count"));
                for (int i=0; i < normalMonkeyCount; i++) {
                    String[] info = this.GAME_PROPS.getProperty("normalMonkey.level2." + (i + 1)).split(";");

                    double x = Double.parseDouble(info[0].split(",")[0]);
                    double y = Double.parseDouble(info[0].split(",")[1]);
                    String[] strDistances = info[2].split(",");
                    double[] distances = new double[strDistances.length];

                    for (int j=0; j < strDistances.length; j++) {
                        distances[j] = Double.parseDouble(strDistances[j]);
                    }

                    this.monkeys.add(new NormalMonkey(x, y, info[1], distances));
                }

                // Intelligent Monkeys
                int intelligentMonkeyCount = Integer.parseInt(this.GAME_PROPS.getProperty("intelligentMonkey.level2.count"));
                for (int i=0; i < intelligentMonkeyCount; i++) {
                    String[] info = this.GAME_PROPS.getProperty("intelligentMonkey.level2." + (i + 1)).split(";");

                    double x = Double.parseDouble(info[0].split(",")[0]);
                    double y = Double.parseDouble(info[0].split(",")[1]);
                    String[] strDistances = info[2].split(",");
                    double[] distances = new double[strDistances.length];

                    for (int j=0; j < strDistances.length; j++) {
                        distances[j] = Double.parseDouble(strDistances[j]);
                    }

                    this.monkeys.add(new IntelligentMonkey(x, y, info[1], distances));
                }

                // Blasters - create ArrayList of blasters
                int blasterCount = Integer.parseInt(this.GAME_PROPS.getProperty("blaster.level2.count"));
                this.blasters = new ArrayList<>();
                for (int i=0; i < blasterCount; i++) {
                    double x = Double.parseDouble(this.GAME_PROPS.getProperty("blaster.level2." + (i + 1)).split(",")[0]);
                    double y = Double.parseDouble(this.GAME_PROPS.getProperty("blaster.level2." + (i + 1)).split(",")[1]);

                    this.blasters.add(new Blaster(x, y));
                }



                // first clear the ArrayList of levels (so doesn't just add to a previous one if playing through multiple times)
                levels.clear();

                // add each level to the ArrayList, passing in the relevant game entities
                levels.add(new LevelOne(mario, donkeyKong, ladders, platforms, barrels, hammers1));
                levels.add(new LevelTwo(mario2, donkeyKong2, ladders2, platforms2, barrels2, hammers2, blasters, monkeys));

                // save these levels to a static ArrayList in Level class
                Level.setLevels(levels);

                // will begin at the first level (0 based index)
                int levelToEnter = 0;

                // go straight to level 2 if they pressed 2
                if (input.wasPressed(Keys.NUM_2)) {
                    levelToEnter++;
                    Level.getCurrentLevel().beatLevel();
                }

                // initialise the level that we are entering
                levels.get(levelToEnter).initialiseLevel();

                // close the homeScreen
                this.homeScreen.setIsOpen();
            }

            ///////////////////////////////////// GAME END SCREEN //////////////////////////////////////////////////
        } else if (this.scoreboard.getHasLost() || this.scoreboard.getHasWon()){
            // if player has won or lost, show game end screen with appropriate message/score

            // get appropriate message depending on whether player won/lost, then update end screen message
            String message = this.scoreboard.getHasLost() ? this.endScreen.getLoseMessage() : this.endScreen.getWinMessage();
            this.endScreen.setTitleMessage(message);

            // currently has it add time remaining to score (x3) even when player lost
            // this seems to be what requirements ask, but seems unintuitive for player to receive this bonus
            this.endScreen.setFinalScore(this.scoreboard.getFinalScore());
            this.endScreen.drawScreen();

            // if spacebar is pressed, reset hasLost, hasWon and currentFrame attribute and return to homeScreen
            if (input.wasPressed(Keys.SPACE)) {
                endScreen.setFinalScore(0);
                endScreen.setTitleMessage("");
                this.scoreboard.setCurrentFrame(0);
                this.scoreboard.setHasLost(false);
                this.scoreboard.setHasWon(false);
                this.homeScreen.setIsOpen();
                Level.setLevelNumber(0);
            }

            ///////////////////////////////////// GAMEPLAY SCREEN ///////////////////////////////////////////////////
        } else {
            // run the current level
            Level.runLevels(input);
        }

        // if at any point ESCAPE is pressed, exit the game entirely
        if (input.wasPressed(Keys.ESCAPE)) {
            Window.close();
        }
    }

    /**
     * The main entry point of the Shadow Donkey Kong game.
     *
     * This method loads the game properties and message files, initializes the game,
     * and starts the game loop.
     *
     * @param args Command-line arguments (not used in this game).
     */
    public static void main(String[] args) {
        Properties gameProps = IOUtils.readPropertiesFile("res/app.properties");
        Properties messageProps = IOUtils.readPropertiesFile("res/message.properties");
        ShadowDonkeyKong game = new ShadowDonkeyKong(gameProps, messageProps);
        game.run();
    }
}
