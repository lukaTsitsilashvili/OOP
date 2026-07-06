
/*
 Taboo problem class.
 Taboo encapsulates some rules about what objects
 may not follow other objects.
*/

import java.util.*;

public class Taboo<T> {
	private Map<T, HashSet<T>> rules;
	/**
	 * Constructs a new Taboo using the given rules
	 * @param rules rules for new Taboo
	 */
	public Taboo(List<T> rules) {
        this.rules = new HashMap<>();
        T prev = null;
        for(T curr : rules){
            if(prev != null && curr != null){
                if(this.rules.containsKey(prev)) this.rules.get(prev).add(curr);
                else {
                    this.rules.put(prev, new HashSet<>());
                    this.rules.get(prev).add(curr);
                }
            }
            prev= curr;
        }
	}
	
	/**
	 * Returns the set of elements which should not follow
	 * the given element.
	 * @param elem
	 * @return elements which should not follow the given element
	 */
	public Set<T> noFollow(T elem) {
		if(rules.containsKey(elem)) return Collections.unmodifiableSet(rules.get(elem));

        return Collections.emptySet();


	}
	
	/**
	 * Removes elements from the given list that
	 * violate the rules
	 * @param list collection to reduce
	 */
	public void reduce(List<T> list) {
        Iterator<T> iter = list.iterator();
        T prev = null;
        while(iter.hasNext()){
            T curr = iter.next();
            if (prev != null && curr != null &&
                    rules.containsKey(prev) && rules.get(prev).contains(curr)) {
                iter.remove();
            }else prev = curr;
        }
	}
}
