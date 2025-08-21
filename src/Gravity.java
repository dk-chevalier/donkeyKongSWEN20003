/** Interface that states a given Class needs to implement a simulateGravity method
 * which simulates how gravity acts upon objects created from that class.
 * Must also implement a placeOnPlatform method that takes a Platform as argument
 * and places the entity onto that platform if it is appropriately intersecting with the platform.
 * Must also implement getCurrentlyOnPlatform method that returns a boolean of whether
 * entity is currently on a platform.
 */
public interface Gravity {
    void simulateGravity();
    void placeOnPlatform(Platform platform);
    boolean getCurrentlyOnPlatform();
}
