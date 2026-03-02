package comprehensive;

import java.util.HashMap;
import java.util.Map;

/**
 * This is a new ADT created by Cade Christensen called Disjoint Grove.
 * When I first learned of DisjointSetForest I assumed it would use
 * Binary trees and that the forest was a pun on that, however that is not
 * the case, so I created it myself.
 *
 * @param <E>
 * @author Cade Christensen
 * @version April 25h 2023 v5
 */
public class DisjointGrove<E extends Comparable<E>> implements DisjointSet<E> {
    private Map<E, BinaryNode<E>> binaryNodes;

    /**
     * Constructs a new DisjointGrove object with an empty HashTable.
     */
    public DisjointGrove() {
        binaryNodes = new HashMap<>();
    }

    /**
     * Makes a set containing a single element e. It must not be contained in any other sets.
     * Note: This can be assumed and does not need to be checked.
     *
     * @param e
     */
    @Override
    public void makeSet(E e) {
        binaryNodes.put(e, new BinaryNode<>(e));
    }

    /**
     * returns the representative of the set that e belongs to, which is the root of the tree.
     *
     * @param e
     * @return the representative of the set containing e
     */
    @Override
    public E getRepresentative(E e) {
        BinaryNode<E> node = binaryNodes.get(e);
        if (node == null)
            return null;
        BinaryNode<E> root = findRoot(node);
        BinaryNode<E> temp;
        while (node != root) {
            temp = node.parent;
            node.parent = root;
            node = temp;
        }
        return root.data;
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
        BinaryNode<E> bN1 = binaryNodes.get(e1);
        BinaryNode<E> bN2 = binaryNodes.get(e2);
        if (bN1 == null || bN2 == null)
            return;
        BinaryNode<E> root1 = findRoot(bN1);
        BinaryNode<E> root2 = findRoot(bN2);
        if (root1 != root2) {
            if (root1.data.compareTo(root2.data) < 0) {
                root1.right = graft(root1.right, root1);
                root1.right.parent = root1;
                root2.parent = root1;
            } else {
                root2.right = graft(root2.right, root1);
                root2.right.parent = root2;
                root1.parent = root2;
            }
        }
    }

    /**
     * Takes two binary trees with roots bN1 and bN2 and combines them into one Binary Tree
     * Combines them by selecting the root of the trees from comparable ordering of the data
     * This will create a Balanced Binary Search Tree with the contents of bN1 and bN2.
     * If bN1 or bN2 are null it will return the other.
     *
     * @param bN1 the root of the first binary tree to be grafted
     * @param bN2 the root of the second binary tree to be grafted
     * @return the root node of the grafted tree
     */
    public BinaryNode<E> graft(BinaryNode<E> bN1, BinaryNode<E> bN2) {
        if (bN1 == null)
            return bN2;
        if (bN2 == null)
            return bN1;
        if (bN1 == bN2)
            return bN1;
        if (bN1.data.compareTo(bN2.data) < 0) {
            bN1.right = graft(bN1.right, bN2);
            bN1.right.parent = bN1;
            return bN1;
        } else {
            bN2.right = graft(bN2.left, bN1);
            bN2.right.parent = bN2;
            return bN2;
        }
    }

    /**
     * Finds the root of the BinaryNode that contains the BinaryNode bN
     * Recursive method that traverses the
     *
     * @param bN the BinaryNode to find the root of
     * @return the root node of the binary tree containing bN
     */
    private BinaryNode<E> findRoot(BinaryNode<E> bN) {
        if (bN.parent != null && bN.parent != bN)
            return findRoot(bN.parent);
        return bN;
    }

    /**
     * Represents a generically-typed binary tree node. Each binary node contains
     * data, a reference to the left child, and a reference to the right child.
     *
     * @param <E>
     */
    public static class BinaryNode<E> {
        public E data;
        public BinaryNode<E> left;
        public BinaryNode<E> right;
        public BinaryNode<E> parent;

        /**
         * constructs a new BinaryNode with the given parameter
         *
         * @param d given data
         */
        public BinaryNode(E d) {
            data = d;
            left = null;
            right = null;
            parent = null;
        }

    }

}
