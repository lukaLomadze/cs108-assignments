import java.util.*;

public class Appearances {
	
	/**
	 * Returns the number of elements that appear the same number
	 * of times in both collections. Static method. (see handout).
	 * @return number of same-appearance elements
	 */
	public static <T> int sameCount(Collection<T> a, Collection<T> b) {
		HashMap<T, Integer> mapA = getFreq(a);
		HashMap<T, Integer> mapB = getFreq(b);
		int count = 0;
		for (T t : mapA.keySet()) {
			if((int)mapA.getOrDefault(t, -2) == (int)mapB.getOrDefault(t,-1)) {
				count++;
			}
		};
		return count;
	}
	private static <T> HashMap<T, Integer> getFreq(Collection<T> a) {
		HashMap<T, Integer> map = new HashMap<>();
		for (T t : a) map.put(t, map.getOrDefault(t, 0) + 1);
		return map;
	}
	
}
