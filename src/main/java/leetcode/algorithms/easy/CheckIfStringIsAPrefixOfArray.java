package leetcode.algorithms.easy;

// 1961. Check If String Is a Prefix of Array
public class CheckIfStringIsAPrefixOfArray {

    public boolean isPrefixString(String s, String[] words) {
        int index = 0;
        for (String word : words) {
            if (index == s.length())
                break;

            for (int i = 0; i < word.length(); i++) {
                if (index < s.length() && s.charAt(index) == word.charAt(i)) {
                    index++;
                } else {
                    return false;
                }
            }
        }
        return index == s.length();
    }
}
