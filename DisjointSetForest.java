package comprehensive;

import java.util.HashMap;
import java.util.Map;

public class DisjointSetForest<E> implements DisjointSet<E> {

    private Map<E, Node<E>> nodes;

    public DisjointSetForest() {
        nodes = new HashMap();
    }

    /**
     * Makes a set containing a single element e. It must not be contained in any other sets.
     * Note: This can be assumed and does not need to be checked.
     *
     * @param e
     */
    @Override
    public void makeSet(E e) {
        nodes.put(e, new Node<>(e));
    }

    /**
     * returns the representative of the set that e belongs to.
     *
     * @param e
     * @return the representative of the set containing e
     */
    @Override
    public E getRepresentative(E e) {
        Node<E> n = nodes.get(e);
        if (n == null)
            return null;
        return findRoot(n).data;
    }

    /**
     * merge the sets containing e1 and e2 into a new set.
     * If they're already in the same set, this does nothing.
     *
     * @param e1
     * @param e2
     */
    @Override
    public void union(E e1, E e2) {
        Node<E> n1 = nodes.get(e1);
        Node<E> n2 = nodes.get(e2);
        if (n1 == null || n2 == null)
            return;
        Node<E> root1 = findRoot(n1);
        Node<E> root2 = findRoot(n2);
        if (root1 != root2) {
            if (root1.pos < root2.pos)
                root1.parent = root2;
            else if (root1.pos > root2.pos)
                root2.parent = root1;
            else {
                root2.parent = root1;
                root1.pos++;
            }
        }
    }

    /**
     * returns the root of the tree with the given node
     *
     * @param n given node
     * @return root
     */
    private Node<E> findRoot(Node<E> n) {
        if (n.parent != n)
            n.parent = findRoot(n.parent);
        return n.parent;
    }

    /**
     * this class represents each node that makes up a DisjointSetForest
     *
     * @param <E>
     */
    private static class Node<E> {
        private E data;
        private Node<E> parent;
        private int pos;

        /**
         * constructs a new node with data d
         *
         * @param d
         */
        public Node(E d) {
            this.data = d;
            parent = this;
            pos = 0;
        }
    }
}
