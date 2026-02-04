import junit.framework.TestCase;

import java.util.*;

public class AppearancesTest extends TestCase {
	// utility -- converts a string to a list with one
	// elem for each char.
	private List<String> stringToList(String s) {
		List<String> list = new ArrayList<String>();
		for (int i=0; i<s.length(); i++) {
			list.add(String.valueOf(s.charAt(i)));
			// note: String.valueOf() converts lots of things to string form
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
		List<String> listA = Arrays.asList("aba", "bc", "aba", "c", "cd");
		List<String> listB = Arrays.asList("bb", "aba", "aba", "c", "d");
		assertEquals(2, Appearances.sameCount(listA, listB));

	}
	public void testSameCount4() {
		List<String> listA = new ArrayList<>();
		List<String> listB = stringToList("aaabbcdddd");
		assertEquals(0, Appearances.sameCount(listA, listB));
		assertEquals(2,  Appearances.sameCount( stringToList("ttab4bc7098") , listB));
		assertEquals(3 , Appearances.sameCount( stringToList("bbhycd6ny7d83hnngdd576") , listB));
		assertEquals(0 ,  Appearances.sameCount(stringToList("146184795249464") , listB));
	}

	public void testSameCount5() {
		Set<Integer> set1 = new HashSet<>();
		Set<Integer> set2 = new HashSet<>();
		for(int i=0; i<10; i++) {
			set1.add(i);
			set2.add(i);
		}
		assertEquals(10, Appearances.sameCount(set1, set2));


	}

}
