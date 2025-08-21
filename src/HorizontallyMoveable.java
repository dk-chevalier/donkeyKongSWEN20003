/** Interface which enforces that a class must implement a moveLeft method that handles
 * ability for entity to move to the left, and moveRight method that takes an int representing
 * screenWidth and then handles ability for entity to move to the right (if hasn't reached edge
 * of the screen, i.e. screenWidth)
 */
public interface HorizontallyMoveable {
    void moveLeft();
    void moveRight(int screenWidth);
}
