import java.util.*;

public class  Appearances {
	
	/**
	 * Returns the number of elements that appear the same number
	 * of times in both collections. Static method.
	 * @return number of same-appearance elements
	 */
	public static <T> int sameCount(Collection<T> a, Collection<T> b) {
        Map<T, Integer> a1 = new HashMap<>(); fillMap(a1, a);
        Map<T, Integer> b1 = new HashMap<>(); fillMap(b1, b);

        int cnt = 0;
        for(T curr : a1.keySet()){
            if(b1.containsKey(curr) && a1.get(curr).equals(b1.get(curr))) cnt++;
        }

        return cnt;
	}

    private static <T> void fillMap(Map<T, Integer> a, Collection <T> b) {
        for(T curr :  b){
            if(a.containsKey(curr)) a.put(curr, a.get(curr)+1);
            else a.put(curr, 1);
        }
    }
}
