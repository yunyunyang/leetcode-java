package leetcode.algorithms.easy;

// 3884. First Matching Character From Both Ends
public class FirstMatchingCharacterFromBothEnds {

    public int firstMatchingIndex(String s) {
        int res = -1;
        int n = s.length();
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == s.charAt(n - i - 1))
                return i;
        }
        return res;
    }
}
