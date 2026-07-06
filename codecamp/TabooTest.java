// TabooTest.java
// Taboo class tests -- nothing provided.

import java.util.*;

import junit.framework.TestCase;

public class TabooTest extends TestCase {

    public void test1(){
        List<String> rules = Arrays.asList("a", "b", "c");
        Taboo<String> taboo = new Taboo<>(rules);

        Set<String> a = taboo.noFollow("a");
        assertTrue( a.contains("b"));
        assertFalse(a.contains("c"));
        Set<String> c = taboo.noFollow("c");
        assertTrue( c.isEmpty());
    }
    public void test2(){
        List<String> rules = Arrays.asList("a", "b", "a", "c", "a", "a", "b", "x");
        Taboo<String> taboo = new Taboo<>(rules);

        Set<String> a = taboo.noFollow("a");
        assertTrue(a.contains("a"));
        assertTrue(a.contains("b"));
        assertTrue(a.contains("c"));
        assertTrue(taboo.noFollow("x").isEmpty());
        assertTrue(taboo.noFollow("z").isEmpty());

        Taboo<String> taboo1 = new Taboo<>(Arrays.asList("a", "b", "a", "c"));
        List<String> b = new ArrayList<>(Arrays.asList("a", "b", "c", "d"));

        taboo.reduce(b);
        assertEquals(Arrays.asList("a", "d"), b);
    }
    public void test3(){
        List<String> rules = Arrays.asList("a", "b", null, "b", "c");
        Taboo<String> taboo = new Taboo<>(rules);

        List<String> list =new ArrayList<>(Arrays.asList("a", null, "b", "c"));
        taboo.reduce(list);
        assertEquals(Arrays.asList("a", null, "b"), list);


        List<Integer> rules1 = Arrays.asList(1, 1, 1, 2, 1, 3, null, 3, 4);
        Taboo<Integer> taboo1 = new Taboo<>(rules1);
        List<Integer> list1 = new ArrayList<>(Arrays.asList(1, 1, 2, 1, 3, null, 3, 4));
        taboo1.reduce(list1);
        assertEquals(Arrays.asList(1, null, 3), list1);
    }

}
