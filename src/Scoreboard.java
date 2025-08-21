import bagel.Font;

/** Scoreboard class manages state such as current score, current frame,
 * time remaining, and booleans of whether player has lost or won yet.
 * It also stores the coordinates of where such information is to be shown
 * on screen when required.
 */
public class Scoreboard {
    private int score;
    private final int MAX_FRAMES;
    private int currentFrame;
    private int timeRemaining;

    private final double gameplayScoreX;
    private final double gameplayScoreY;

    private final double donkeyHealthX;
    private final double donkeyHealthY;

    private final Font scoreText;
    private final Font timeRemainingText;
    private final Font donkeyHealthText;
    private final Font bulletText;

    // game state values
    private boolean hasLost;
    private boolean hasWon;

    /** Constructor - uses given arguments to store where different elements of the scoreboard will be displayed
     * during gameplay, and how it will look, e.g. font and size of font
     *
     * @param gameplayScoreX - x coordinate of the score display during gameplay
     * @param gameplayScoreY - y coordinate of the score display during gameplay
     * @param donkeyHealthX - x coordinate of DonkeyKong's remaining health display during gameplay
     * @param donkeyHealthY - y coordinate of DonkeyKong's remaining health display during gameplay
     * @param maxFrames - int indicating the maximum number of frames to be played
     * @param font - String of a path to the font to be used for text
     * @param fontSize - int indicating size of the font to be used for text
     */
    public Scoreboard(double gameplayScoreX,
                      double gameplayScoreY,
                      double donkeyHealthX,
                      double donkeyHealthY,
                      int maxFrames,
                      String font,
                      int fontSize) {

        this.gameplayScoreX = gameplayScoreX;
        this.gameplayScoreY = gameplayScoreY;
        this.donkeyHealthX = donkeyHealthX;
        this.donkeyHealthY = donkeyHealthY;
        this.MAX_FRAMES = maxFrames;

        this.scoreText = new Font(font, fontSize);
        this.timeRemainingText = new Font(font, fontSize);
        this.donkeyHealthText = new Font(font, fontSize);
        this.bulletText = new Font(font, fontSize);

        this.score = 0;
        this.currentFrame = 0;
        this.hasLost = false;
        this.hasWon = false;
        this.updateTimeRemaining();
    }

    /** Getter for accessing the time that is remaining
     *
     * @return - int indicating how many seconds are remaining
     */
    public int getTimeRemaining() {
        return timeRemaining;
    }

    /** resets the currentFrame number back to 0 and then recalculates how much time is remaining
     */
    public void resetCurrentFrame() {
        this.currentFrame = 0;
        this.updateTimeRemaining();
    }

    /** Getter for accessing boolean of whether player has lost yet
     *
     * @return - boolean indicating whether player has lost yet
     */
    public boolean getHasLost() {
        return hasLost;
    }

    /** Getter for accessing boolean of whether player has won yet
     *
     * @return - boolean indicating whether player has won yet
     */
    public boolean getHasWon() {
        return hasWon;
    }

    /** Setter to set whether player has won
     *
     * @param hasWon - boolean indicating whether player has won
     */
    public void setHasWon(boolean hasWon) {
        this.hasWon = hasWon;
    }

    /** Setter to set whether player has lost
     *
     * @param hasLost - boolean indicating whether player has lost
     */
    public void setHasLost(boolean hasLost) {
        this.hasLost = hasLost;
    }

    /** adds given amount to current score
     *
     * @param amount - integer amount to add to current score
     */
    public void addToScore(int amount) {
        this.score += amount;
    }

    /** Sets instance current frame number to given current frame number, then calculates the
     * time remaining based on the current frame number
     *
     * @param currentFrame - integer of what frame number game is currently up to
     */
    public void setCurrentFrame(int currentFrame) {
        this.currentFrame = currentFrame;
        this.updateTimeRemaining();
    }

    /** updates the current frame number by incrementing it (i.e. to be called every frame)
     * then recalculates the time remaining according to this
     *
     */
    public void updateCurrentFrame() {
        this.currentFrame += 1;
        this.updateTimeRemaining();
    }

    /** updates the time remaining according to the current frame number compared to maximum number of frames
     */
    private void updateTimeRemaining() {
        this.timeRemaining = (this.MAX_FRAMES - this.currentFrame) / 60;
        if (this.timeRemaining <= 0) this.hasLost = true;
    }

    /** Getter for accessing final score after game is over
     * if Player lost, returns 0
     *
     * @return - int indicating the players final score
     */
    public int getFinalScore() {
        if (this.hasLost) return 0;
        return this.score + this.timeRemaining*3;
    }

    /** draws the scoreboard with the current score and the time remaining properly aligned
     */
    public void drawScoreboard(Mario mario, DonkeyKong donkeyKong) {
        this.scoreText.drawString("SCORE " + this.score, this.gameplayScoreX, this.gameplayScoreY);
        this.timeRemainingText.drawString("TIME LEFT " + this.timeRemaining,
                this.gameplayScoreX,
                this.gameplayScoreY + 30);

        this.donkeyHealthText.drawString("DONKEY HEALTH " + donkeyKong.getHealth(), this.donkeyHealthX, this.donkeyHealthY);
        this.bulletText.drawString("BULLET " + mario.getBulletsRemaining(), this.donkeyHealthX, this.donkeyHealthY + 30);
    }
}
