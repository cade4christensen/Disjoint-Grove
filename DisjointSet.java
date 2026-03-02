package comprehensive;

/**
 * This interface represents the disjoint set abstract data type,
 * defining the operations and running times expected of any data
 * structures used to implement a disjoint set.
 *
 * @author Cade Christensen
 * @version April 16th 2023 v1
 *
 * @param <E>
 */
public interface DisjointSet<E> {
    /**
     * Makes a set containing a single element e. It must not be contained in any other sets.
     * Note: This can be assumed and does not need to be checked.
     *
     * @param e
     */
    public void makeSet(E e);

    /**
     * returns the representative of the set that e belongs to.
     *
     * @param e
     * @return the representative of the set containing e
     */
    public E getRepresentative(E e);

    /**
     * merge the sets containing e1 and e2 into a new set.
     * If they're already in the same set, this does nothing.
     *
     * @param e1
     * @param e2
     */
    public void union(E e1, E e2);
}
