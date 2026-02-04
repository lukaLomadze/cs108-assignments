import java.util.HashSet;
import java.util.Set;

// CS108 HW1 -- String static methods

public class StringCode {

	/**
	 * Given a string, returns the length of the largest run.
	 * A a run is a series of adajcent chars that are the same.
	 * @param str
	 * @return max run length
	 */
	public static int maxRun(String str) {
		if(str ==null || str.isEmpty()) return 0;

		int max = 1;
		int currMax = 1;


		for (int i = 1; i < str.length(); i++) {
			if (str.charAt(i) == str.charAt(i - 1)) {
				currMax++;
			}else {
				max = Math.max(max, currMax);
				currMax = 1;
			}
		}
		max = Math.max(max, currMax);
		return max;
	}

	
	/**
	 * Given a string, for each digit in the original string,
	 * replaces the digit with that many occurrences of the character
	 * following. So the string "a3tx2z" yields "attttxzzz".
	 * @param str
	 * @return blown up string
	 */
	public static String blowup(String str)
	{
		StringBuilder ans = new StringBuilder();
		for (int i = 0; i < str.length(); i++){
			if( Character.isDigit(str.charAt(i))){
				int n = str.charAt(i)-'0';
				for(int j = 0; j < n; j++){
					ans.append(i == str.length() - 1 ? "" : str.charAt(i + 1));

				}

			}else{
				ans.append(str.charAt(i));
			}

		}


		return ans.toString();
	}
	
	/**
	 * throws IllegalArgumentException
	 * Given 2 strings, consider all the substrings within them
	 * of length len. Returns true if there are any such substrings
	 * which appear in both strings.
	 * Compute this in linear time using a HashSet. Len will be 1 or more.
	 */
	public static boolean stringIntersect(String a, String b, int len) {
		checkData(a,b,len);
		HashSet<String> hset = new HashSet<>();
		for(int i = 0; i <= a.length()-len; i++){
			hset.add(a.substring(i, i+len));
		}
		for(int i = 0; i <= b.length()-len; i++){
			if(hset.contains(b.substring(i, i+len)))return true;
		}
		return false;
	}
	private static void checkData(String a, String b, int len) {
		if(a == null || b == null || len < 0) throw  new IllegalArgumentException("illegal arguments");
	}
}
