
/*
 HW1 Taboo problem class.
 Taboo encapsulates some rules about what objects
 may not follow other objects.
 (See handout).
*/

import java.util.*;

public class Taboo<T> {
	private HashMap<T, HashSet<T> > r;
	/**
	 * Constructs a new Taboo using the given rules (see handout.)
	 * @param rules rules for new Taboo
	 */
	public Taboo(List<T> rules) {
		r = new HashMap<>();
		for (int i = 0; i < rules.size()-1; i++) {
			T elem = rules.get(i);
			if(elem == null || rules.get(i+1) == null) continue;
			if(!r.containsKey(elem) ) {
				r.put(elem, new HashSet<>());
			}
			r.get(elem).add(rules.get(i+1));
		}
	}
	
	/**
	 * Returns the set of elements which should not follow
	 * the given element.
	 * @param elem
	 * @return elements which should not follow the given element
	 */
	public Set<T> noFollow(T elem) {
		if(r.containsKey(elem)) return r.get(elem);
		return Collections.emptySet();
	}
	
	/**
	 * Removes elements from the given list that
	 * violate the rules (see handout).
	 * @param list collection to reduce
	 */
	public void reduce(List<T> list) {
		Iterator<T> it = list.iterator();
		if (!it.hasNext()) return;
		T prev = it.next();
		while (it.hasNext()) {
			T curr = it.next();
			if (r.containsKey(prev) && r.get(prev).contains(curr)) {
				it.remove();
			} else {
				prev = curr;
			}
		}
	}

}
