import java.util.HashSet;
import java.util.Set;

// String static utility methods

public class StringCode {

	/**
	 * Given a string, returns the length of the largest run.
	 * A a run is a series of adajcent chars that are the same.
	 * @param str
	 * @return max run length
	 */
	public static int maxRun(String str) {
        if(str.isEmpty()) return 0;

        int max = 0;
        int cnt = 1;
        char prev = str.charAt(0);
        for(int i = 1; i < str.length(); i++) {
            char ch = str.charAt(i);
            if(ch == prev) {
                cnt++;
            }else {

                if(cnt> max) max = cnt;
                cnt = 1;
                prev = ch;

            }
        }
        return Math.max(max,cnt);
	}

	
	/**
	 * Given a string, for each digit in the original string,
	 * replaces the digit with that many occurrences of the character
	 * following. So the string "a3tx2z" yields "attttxzzz".
	 * @param str
	 * @return blown up string
	 */
	public static String blowup(String str) {
        StringBuilder ans = new StringBuilder();

        for(int i = 0; i < str.length(); i++) {
            if(Character.isDigit(str.charAt(i))) {
                int cnt = str.charAt(i) - '0';
                if(i == str.length()-1) break;
                while(cnt>0){
                    cnt--;
                    ans.append(str.charAt(i + 1));
                }
            }else{
                ans.append(str.charAt(i));
            }
        }

        return ans.toString();
	}
	
	/**
	 * Given 2 strings, consider all the substrings within them
	 * of length len. Returns true if there are any such substrings
	 * which appear in both strings.
	 * Compute this in linear time using a HashSet. Len will be 1 or more.
	 */
	public static boolean stringIntersect(String a, String b, int len) {
        HashSet<String> subStrings = new HashSet<>();

        for(int i = 0; i <= a.length()-len; i++) {
            String cur = a.substring(i, i+len);
            subStrings.add(cur);
        }
        for(int i = 0; i <= b.length()-len; i++) {
            String cur = b.substring(i, i+len);
            if(subStrings.contains(cur)) {
                return true;
            }
        }

        return false;
	}
}
