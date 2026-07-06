import junit.framework.TestCase;

import java.util.*;

public class AppearancesTest extends TestCase {
	// utility -- converts a string to a list with one
	// elem for each char.
	private List<String> stringToList(String s) {
		List<String> list = new ArrayList<String>();
		for (int i=0; i<s.length(); i++) {
			list.add(String.valueOf(s.charAt(i)));
			// note: String.valueOf() converts lotj,s of things to string form
		}
		return list;
	}
	
	public void testSameCount1() {
		List<String> a = stringToList("abbccc");
		List<String> b = stringToList("cccbba");
		assertEquals(3, Appearances.sameCount(a, b));
	}
	
	public void testSameCount2() {
		// basic List<Integer> cases
		List<Integer> a = Arrays.asList(1, 2, 3, 1, 2, 3, 5);
		assertEquals(1, Appearances.sameCount(a, Arrays.asList(1, 9, 9, 1)));
		assertEquals(2, Appearances.sameCount(a, Arrays.asList(1, 3, 3, 1)));
		assertEquals(1, Appearances.sameCount(a, Arrays.asList(1, 3, 3, 1, 1)));
	}

    public void testSameCount3() {
        Collection<Integer> a = Arrays.asList(1, 1, 1, 2, 2, 3);
        Collection<Integer> b = Arrays.asList(1, 1, 1, 2, 4);
        assertEquals(1, Appearances.sameCount(a, b));

        Collection<Integer> x = Arrays.asList();
        assertEquals(0, Appearances.sameCount(a, x));

        Collection<String> y = Collections.nCopies(100, "bla");
        Collection<String> z = Collections.nCopies(100, "bla");
        assertEquals(1, Appearances.sameCount(y, z));
    }
    public void testSameCount4() {
        Collection<String> a = Arrays.asList("abc", "vashli", "msxali", "tylapi", "churchxela", "abc", "witelquda");
        Collection<String> b = Arrays.asList("abc", "vashli", "msxali", "bebo", "mgeli", "monadire", "abc");
        assertEquals(3, Appearances.sameCount(a, b));

        Collection<Double> x = Arrays.asList(0.1, 0.1, 0.2, 0.3, 0.3, 0.3);
        Collection<Double> y = Arrays.asList(0.1, 0.2, 0.2, 0.3, 0.3, 0.3);
        assertEquals(1, Appearances.sameCount(x, y));

    }

}
