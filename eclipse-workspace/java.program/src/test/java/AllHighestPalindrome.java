import java.util.*;

public class AllHighestPalindrome {

	public static void main(String[] args) {
		String[] s = { "mom", "dad", "mom", "ravi", "paaap", "abcba", "paap" };
		String highestpalindrome = "";
		int count = 0;
		List<String> lst = new ArrayList<>();
		for (int i = 0; i < s.length; i++) {
			String s1 = s[i];
			String rev = "";
			for (int j = 0; j < s1.length(); j++) {
				rev = s1.charAt(j) + rev;
			}
			if (rev.equalsIgnoreCase(s1)) {
				if (highestpalindrome.length() < s1.length()) {

					highestpalindrome = s1;
					lst.clear();
					lst.add(s1);

				} else if (highestpalindrome.length() == s1.length()) {
					lst.add(s1);
				}

			}
		}

		System.out.print(lst.size());
		for (String str : lst) {
			System.out.print(str + " ");
		}

	}

}
