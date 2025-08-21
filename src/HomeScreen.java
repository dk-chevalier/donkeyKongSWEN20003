/** HomeScreen extends Screen class, and handles storing of messages, positions of messages, etc.
 * as well as implementing a method to draw the HomeScreen with appropriate messages in appropriate places
 */
public class HomeScreen extends Screen {

    /** Constructor - sets required state for the home screen according to given arguments,
     * such as messages to be displayed, position of messages, the font to be used, etc.
     * does so via passing most of these to the superclass constructor in Screen
     *
     * @param screenWidth - double representing width of screen
     * @param font - String to file path of the font to be used for text
     * @param titleFontSize - int representing size of the font for the title
     * @param promptFontSize - int representing size of the font for the prompt message
     * @param titleMessage - String of the title message
     * @param promptMessage - String of the prompt message
     * @param titleY - double representing y coordinate of the title
     * @param promptY - double representing the y coordinate of the prompt message
     */
    public HomeScreen(double screenWidth, String font, int titleFontSize, int promptFontSize, String titleMessage,
                      String promptMessage, double titleY, double promptY) {
        super(screenWidth, font, titleFontSize, promptFontSize, promptMessage, titleY, promptY);
        this.setOpen(true);
        this.setTitleMessage(titleMessage);
    }

    /** draw the home screen with appropriate layout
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
    }

}
