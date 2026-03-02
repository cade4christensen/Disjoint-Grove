package comprehensive;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;


public class DisjointGrovetest {

    private DisjointGrove<Integer> disjointGrove;

    @BeforeEach
    void setUp() {
        disjointGrove = new DisjointGrove<>();
    }

    @Test
    void testMakeSet() {
        disjointGrove.makeSet(1);
        assertEquals(1, disjointGrove.getRepresentative(1));
    }

    @Test
    void testGetRepresentative() {
        disjointGrove.makeSet(1);
        disjointGrove.makeSet(2);
        disjointGrove.union(1, 2);
        assertEquals(1, disjointGrove.getRepresentative(1));
        assertEquals(1, disjointGrove.getRepresentative(2));
    }

    @Test
    void testGetRepresentative2() {
        disjointGrove.makeSet(1);
        disjointGrove.makeSet(2);
        disjointGrove.makeSet(3);
        disjointGrove.union(1, 2);
        disjointGrove.union(2, 3);
        assertEquals(1, disjointGrove.getRepresentative(3));
    }

    @Test
    void testUnion() {
        disjointGrove.makeSet(1);
        disjointGrove.makeSet(2);
        disjointGrove.makeSet(3);
        disjointGrove.union(1, 2);
        disjointGrove.union(2, 3);
        assertEquals(1, disjointGrove.getRepresentative(1));
        assertEquals(1, disjointGrove.getRepresentative(2));
        assertEquals(1, disjointGrove.getRepresentative(3));
    }

    @Test
    void testGraft() {
        DisjointGrove.BinaryNode<Integer> bN1 = new DisjointGrove.BinaryNode<>(1);
        DisjointGrove.BinaryNode<Integer> bN2 = new DisjointGrove.BinaryNode<>(2);
        DisjointGrove.BinaryNode<Integer> bN3 = new DisjointGrove.BinaryNode<>(3);
        DisjointGrove.BinaryNode<Integer> bN4 = new DisjointGrove.BinaryNode<>(4);
        DisjointGrove.BinaryNode<Integer> bN5 = new DisjointGrove.BinaryNode<>(5);
        bN1.right = bN2;
        bN2.right = bN3;
        bN4.right = bN5;
        DisjointGrove.BinaryNode<Integer> root = disjointGrove.graft(bN1, bN4);
        assertEquals(1, root.data);
        assertEquals(2, root.right.data);
        assertEquals(3, root.right.right.data);
        assertEquals(4, root.right.right.right.data);
        assertEquals(5, root.right.right.right.right.data);
    }

    @Test
    void testUnionNull() {
        disjointGrove.makeSet(1);
        disjointGrove.union(1, null);
        assertNull(disjointGrove.getRepresentative(null));
    }

    @Test
    void testDuplicateUnion() {
        DisjointGrove<Integer> dg = new DisjointGrove<>();
        dg.makeSet(1);
        dg.makeSet(2);
        dg.makeSet(3);
        dg.union(1, 2);
        dg.union(2, 3);
        dg.union(2, 3); // duplicate union
        assertEquals(dg.getRepresentative(1), dg.getRepresentative(2));
        assertEquals(dg.getRepresentative(2), dg.getRepresentative(3));
        assertEquals(dg.getRepresentative(1), dg.getRepresentative(3));
    }
}


