import bagel.util.Rectangle;

/** Interface that requires Classes implement a doesEntityIntersect method that takes a
 * Rectangle bounding box of another entity as an argument and returns a boolean
 * of whether given entity appropriately intersects with this object
 */
public interface Intersectable {
    boolean doesEntityIntersect(Rectangle entity);
}
