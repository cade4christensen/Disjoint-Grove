package comprehensive;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class DisjointSetForesttest {
    private DisjointSet<Integer> ds;

    @BeforeEach
    public void setUp() {
        ds = new DisjointSetForest<>();
    }

    @Test
    public void testMakeSetAndGetRepresentative() {
        ds.makeSet(1);
        assertEquals(1, ds.getRepresentative(1));
        ds.makeSet(2);
        assertEquals(2, ds.getRepresentative(2));
        ds.makeSet(3);
        assertEquals(3, ds.getRepresentative(3));
        ds.makeSet(4);
        assertEquals(4, ds.getRepresentative(4));
    }
    @Test
    void testUnionAndGetRepresentative() {
        DisjointSet<Integer> set = new DisjointSetForest<>();
        set.makeSet(1);
        set.makeSet(2);
        set.makeSet(3);
        set.union(1, 2);
        assertEquals(1, set.getRepresentative(1));
        assertEquals(1, set.getRepresentative(2));
        assertEquals(3, set.getRepresentative(3));
        set.union(2, 3);
        assertEquals(1, set.getRepresentative(1));
        assertEquals(1, set.getRepresentative(2));
        assertEquals(1, set.getRepresentative(3));
    }
    @Test
    public void testUnionSameSet() {
        ds.makeSet(1);
        ds.makeSet(2);
        ds.union(1, 2);
        int oldRep = ds.getRepresentative(2);
        ds.union(1, 2);
        int newRep = ds.getRepresentative(2);
        assertEquals(oldRep, newRep);
    }
    @Test
    public void testUnionDifferentSets() {
        ds.makeSet(1);
        ds.makeSet(2);
        ds.makeSet(3);
        ds.makeSet(4);
        ds.union(1, 2);
        ds.union(3, 4);
        ds.union(2, 3);
        assertEquals(ds.getRepresentative(1), ds.getRepresentative(4));
    }
    @Test
    public void testGetRepresentativeNonexistentElement() {
        ds.makeSet(1);
        assertNull(ds.getRepresentative(2));
    }
    @Test
    public void testMakeSetNull() {
        ds.makeSet(null);
        assertNull(ds.getRepresentative(null));
    }
    @Test
    public void testUnionNull() {
        ds.makeSet(1);
        ds.makeSet(2);
        ds.union(null, 2);
        assertEquals(2, ds.getRepresentative(2));
        ds.union(1, null);
        assertEquals(1, ds.getRepresentative(1));
        ds.union(null, null);
        assertEquals(1, ds.getRepresentative(1));
    }
}
