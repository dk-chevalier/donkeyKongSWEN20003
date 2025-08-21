import bagel.Font;

/**
 * Abstract class providing basic attributes and functionalities that a menu/information screen in the game needs
 * has an abstract function `drawScreen()` to be implemented in subclasses with specifics for that class
 */
public abstract class Screen {
    private final Font title;
    private final Font prompt;
    private String titleMessage;
    private final String promptMessage;
    private static double screenWidth;

    private final double titleY;
    private final double promptY;

    private boolean isOpen;

    /** Constructor - uses given arguments to store some of the messages and coordinates of the messages that should
     * be shown on this Screen when needed
     *
     * @param screenWidth - double indicating the width of the screen to be stored as a static variable
     * @param font - String file path to font to be used for text
     * @param titleFontSize - int indicating size of font for the title
     * @param promptFontSize - int indicating the size of font for the prompt message
     * @param promptMessage - String of the prompt message
     * @param titleY - double indicating y coordinate of the title
     * @param promptY - double indicating the y coordinate of the prompt message
     */
    public Screen(double screenWidth, String font, int titleFontSize, int promptFontSize, String promptMessage,
                  double titleY, double promptY) {
        this.title = new Font(font, titleFontSize);
        this.prompt = new Font(font, promptFontSize);
        this.promptMessage = promptMessage;
        Screen.screenWidth = screenWidth;
        this.titleY = titleY;
        this.promptY = promptY;
    }

    /** Setter to set whether this Screen is open
     *
     * @param open - boolean indicating whether this screen is open
     */
    protected void setOpen(boolean open) {
        isOpen = open;
    }

    /** Static getter for accessing screen width
     *
     * @return - double indicating width of the screen
     */
    public static double getScreenWidth() {
        return screenWidth;
    }

    /** Getter for accessing the y coordinate of the title
     *
     * @return - double indicating y coordinate of the title
     */
    public double getTitleY() {
        return titleY;
    }

    /** Getter for accessing the y coordinate of the prompt message
     *
     * @return - double indicating y coordinate of the prompt message
     */
    public double getPromptY() {
        return promptY;
    }

    /** Getter for accessing the Title message as a String
     *
     * @return - String of the title message
     */
    public String getTitleMessage() {
        return this.titleMessage;
    }

    /** Setter for setting the title message to given String
     *
     * @param titleMessage - String that will be set as the title message for this Screen
     */
    public void setTitleMessage(String titleMessage) {
        this.titleMessage = titleMessage;
    }

    /** Getter for accessing the String of the prompt message for this Screen
     *
     * @return - String of the prompt message for this Screen
     */
    public String getPromptMessage() {
        return promptMessage;
    }

    /** Getter for accessing the Font of the title of this Screen
     *
     * @return - Font of the title for this Screen
     */
    public Font getTitle() {
        return title;
    }

    /** Getter for accessing the Font of the prompt of this Screen
     *
     * @return - Font of the prompt message of this Screen
     */
    public Font getPrompt() {
        return prompt;
    }

    /** abstract method to be implemented in subclasses, handling how specific Screens should be drawn
     */
    public abstract void drawScreen();

    /** Getter for accessing the isOpen variable, to check whether this Screen is currently open
     *
     * @return - boolean indicating whether this Screen is currently open
     */
    public boolean getIsOpen() {
        return this.isOpen;
    }

    /** flip isOpen variable (i.e. if was false, change to true, vice versa)
     */
    public void setIsOpen() {
        this.isOpen = !isOpen;
    }
}
