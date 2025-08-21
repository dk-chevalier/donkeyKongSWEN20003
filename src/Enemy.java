import bagel.util.Rectangle;

/** abstract class for Enemies, which extend Character and implement Intersectable
 *  apart from normal Character functionality, Enemy mainly adds ability to check
 *  whether a given entity (normally Mario) intersects with the Enemy
 * also has a different default for gravity rate and max fall to Mario, so updates them accordingly
 */
public abstract class Enemy extends Character implements Intersectable{
    private static final double DEFAULT_GRAVITY = 0.4;
    // couldn't find maxFall Speed for Donkey Kong and Monkeys, so assumed Donkey Kong maxFallSpeed of Project 1
    private static final double DEFAULT_MAX_FALL = 5;

    /** Constructor - sets initial state of created enemy according to given arguments,
     * and to default values associated with Enemy
     *
     * @param xCoord - double representing initial x coordinate of enemy entity
     * @param yCoord - double representing initial y coordinate of enemy entity
     * @param currentImage - String of filepath to initial image of enemy
     */
    public Enemy(double xCoord, double yCoord, String currentImage) {
        super(xCoord, yCoord, currentImage, DEFAULT_MAX_FALL);

        // set gravity to default gravity value
        setGravity(DEFAULT_GRAVITY);

    }

    /** Check whether the given entity has hit Donkey Kong
     *
     * @param entity - bounding box of entity to check whether it has hit Donkey Kong (generally entity is Mario)
     * @return - boolean of whether entity has hit Donkey Kong
     */
    @Override
    public boolean doesEntityIntersect(Rectangle entity) {
        return  entity.intersects(this.getBoundingBox());
    }
}
