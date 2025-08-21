import bagel.Font;

/** EndScreen extends Screen and handles state such as different messages that can be shown after game has ended,
 * and positions of them
 * Once game has ended, has functionality to handle which messages need to be shown.
 */
public class EndScreen extends Screen {
    private static final int DEFAULT_SCORE_DISTANCE_BELOW_TITLE = 60;

    private final String winMessage;
    private final String loseMessage;
    private final String scoreMessage;
    private final double scoreY;

    private int finalScore;

    private final Font score;

    /** Constructor - uses given arguments to set initial state and save various possible messages/positions
     *
     * @param screenWidth - double indicating width of the screen
     * @param font -  String indicating file path to the font to be used
     * @param titleFontSize - int indicating size of the font for the title
     * @param promptFontSize - int indicating size of font for prompt message
     * @param promptMessage - String of prompt message to be shown
     * @param titleY - double of y coordinate for the title
     * @param promptY - double of y coordinate for the prompt
     * @param winMessage - String of message if player wins
     * @param loseMessage - String of message if player loses
     * @param scoreMessage - String of message to be displayed with the final score
     */
    public EndScreen(double screenWidth, String font, int titleFontSize, int promptFontSize, String promptMessage,
                     double titleY, double promptY, String winMessage, String loseMessage,
                     String scoreMessage) {
        super(screenWidth, font, titleFontSize, promptFontSize, promptMessage, titleY, promptY);

        this.score = new Font(font, promptFontSize);

        this.winMessage = winMessage;
        this.loseMessage = loseMessage;
        this.scoreMessage = scoreMessage;
        this.scoreY = this.getTitleY() + DEFAULT_SCORE_DISTANCE_BELOW_TITLE;
    }

    /** getter to access the String of the message for if the player wins
     *
     * @return - String of the win message
     */
    public String getWinMessage() {
        return winMessage;
    }

    /** getter to access the String of the message for if the player loses
     *
     * @return - String of the lose message
     */
    public String getLoseMessage() {
        return loseMessage;
    }

    /** Setter to set what the final score of the player was
     *
     * @param finalScore - int indicating what the final score was
     */
    public void setFinalScore(int finalScore) {
        this.finalScore = finalScore;
    }

    /** draw game end screen according to final score and win/lose, with appropriate layout
     */
    public void drawScreen() {
        // calculate middle of screen
        double centreScreen = Screen.getScreenWidth() / 2;

        // find how many pixels to left of centre title must be in order to be centred, subtract that from centreScreen
        double titleX = centreScreen - this.getTitle().getWidth(this.getTitleMessage()) / 2;

        // draw title at calculated x coordinate and given y coordinate
        this.getTitle().drawString(this.getTitleMessage(), titleX, this.getTitleY());

        // calculate where on X axis prompt must be to be centred
        double promptX = centreScreen - this.getPrompt().getWidth(this.getPromptMessage()) / 2;

        // draw prompt with calculated x coordinate and given y coordinate
        this.getPrompt().drawString(this.getPromptMessage(), promptX, this.getPromptY());

        double scoreX = centreScreen - this.score.getWidth(this.scoreMessage + " " + this.finalScore) / 2;

        this.score.drawString(this.scoreMessage + " " + this.finalScore, scoreX, this.scoreY);
    }
}
